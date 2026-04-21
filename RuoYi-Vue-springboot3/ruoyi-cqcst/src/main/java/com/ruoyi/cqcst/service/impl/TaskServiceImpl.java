package com.ruoyi.cqcst.service.impl;

import com.ruoyi.cqcst.domain.*;
import com.ruoyi.cqcst.mapper.*;
import com.ruoyi.cqcst.service.ITaskService;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class TaskServiceImpl implements ITaskService {

    @Autowired
    private TaskMapper taskMapper;

    @Autowired
    private TaskRecipientMapper taskRecipientMapper;

    @Autowired
    private TaskStatusHistoryMapper taskStatusHistoryMapper;

    @Autowired
    private TaskFormConfigMapper taskFormConfigMapper;

    @Autowired
    private TaskSubmissionMapper taskSubmissionMapper;

    @Autowired
    private TaskAttachmentMapper taskAttachmentMapper;

    @Autowired
    private TaskWarningMapper taskWarningMapper;

    @Override
    public List<Task> selectTaskList(Task task) {
        return taskMapper.selectTaskList(task);
    }

    @Override
    public Task selectTaskByTaskId(Long taskId) {
        return taskMapper.selectTaskByTaskId(taskId);
    }

    @Transactional
    @Override
    public int insertTask(Task task, List<TaskRecipient> recipients, TaskFormConfig formConfig) {
        task.setStatus(Task.STATUS_PENDING);
        task.setCreateTime(DateUtils.getNowDate());
        task.setUpdateTime(DateUtils.getNowDate());

        int result = taskMapper.insertTask(task);

        if (recipients != null && !recipients.isEmpty()) {
            for (TaskRecipient recipient : recipients) {
                recipient.setTaskId(task.getTaskId());
                recipient.setCreateTime(DateUtils.getNowDate());
            }
            taskRecipientMapper.batchInsertTaskRecipients(recipients);
        }

        if (formConfig != null) {
            formConfig.setTaskId(task.getTaskId());
            formConfig.setCreateTime(DateUtils.getNowDate());
            formConfig.setUpdateTime(DateUtils.getNowDate());
            taskFormConfigMapper.insertTaskFormConfig(formConfig);
        }

        TaskStatusHistory history = new TaskStatusHistory();
        history.setTaskId(task.getTaskId());
        history.setOldStatus(null);
        history.setNewStatus(Task.STATUS_PENDING);
        history.setOperatorId(task.getCreatorId());
        history.setOperateTime(DateUtils.getNowDate());
        history.setRemark("任务创建");
        taskStatusHistoryMapper.insertTaskStatusHistory(history);

        return result;
    }

    @Transactional
    @Override
    public int updateTask(Task task, List<TaskRecipient> recipients, TaskFormConfig formConfig) {
        task.setUpdateTime(DateUtils.getNowDate());

        int result = taskMapper.updateTask(task);

        taskRecipientMapper.deleteTaskRecipientsByTaskId(task.getTaskId());
        if (recipients != null && !recipients.isEmpty()) {
            for (TaskRecipient recipient : recipients) {
                recipient.setTaskId(task.getTaskId());
                recipient.setCreateTime(DateUtils.getNowDate());
            }
            taskRecipientMapper.batchInsertTaskRecipients(recipients);
        }

        if (formConfig != null) {
            TaskFormConfig existingConfig = taskFormConfigMapper.selectTaskFormConfigByTaskId(task.getTaskId());
            formConfig.setTaskId(task.getTaskId());
            formConfig.setUpdateTime(DateUtils.getNowDate());
            if (existingConfig != null) {
                taskFormConfigMapper.updateTaskFormConfig(formConfig);
            } else {
                formConfig.setCreateTime(DateUtils.getNowDate());
                taskFormConfigMapper.insertTaskFormConfig(formConfig);
            }
        }

        return result;
    }

    @Transactional
    @Override
    public int deleteTaskByTaskId(Long taskId) {
        taskRecipientMapper.deleteTaskRecipientsByTaskId(taskId);
        taskFormConfigMapper.deleteTaskFormConfigByTaskId(taskId);
        taskWarningMapper.deleteTaskWarningsByTaskId(taskId);
        return taskMapper.deleteTaskByTaskId(taskId);
    }

    @Override
    public int deleteTaskByTaskIds(List<Long> taskIds) {
        for (Long taskId : taskIds) {
            deleteTaskByTaskId(taskId);
        }
        return taskIds.size();
    }

    @Transactional
    @Override
    public int updateTaskStatus(Long taskId, String newStatus, Long operatorId, String remark) {
        Task task = taskMapper.selectTaskByTaskId(taskId);
        if (task == null) {
            return 0;
        }

        String oldStatus = task.getStatus();
        if (oldStatus.equals(newStatus)) {
            return 0;
        }

        task.setStatus(newStatus);
        task.setUpdateTime(DateUtils.getNowDate());
        int result = taskMapper.updateTask(task);

        TaskStatusHistory history = new TaskStatusHistory();
        history.setTaskId(taskId);
        history.setOldStatus(oldStatus);
        history.setNewStatus(newStatus);
        history.setOperatorId(operatorId);
        history.setOperateTime(DateUtils.getNowDate());
        history.setRemark(remark);
        taskStatusHistoryMapper.insertTaskStatusHistory(history);

        return result;
    }

    @Override
    public List<TaskRecipient> selectTaskRecipientsByTaskId(Long taskId) {
        return taskRecipientMapper.selectTaskRecipientsByTaskId(taskId);
    }

    @Override
    public List<TaskStatusHistory> selectTaskStatusHistoryByTaskId(Long taskId) {
        return taskStatusHistoryMapper.selectTaskStatusHistoryByTaskId(taskId);
    }

    @Override
    public TaskFormConfig selectTaskFormConfigByTaskId(Long taskId) {
        return taskFormConfigMapper.selectTaskFormConfigByTaskId(taskId);
    }

    @Transactional
    @Override
    public int submitTask(TaskSubmission submission, List<TaskAttachment> attachments) {
        submission.setSubmitTime(DateUtils.getNowDate());
        submission.setStatus(TaskSubmission.STATUS_SUBMITTED);

        int result = taskSubmissionMapper.insertTaskSubmission(submission);

        if (attachments != null && !attachments.isEmpty()) {
            for (TaskAttachment attachment : attachments) {
                attachment.setSubmissionId(submission.getSubmissionId());
                attachment.setCreateTime(DateUtils.getNowDate());
            }
            taskAttachmentMapper.batchInsertTaskAttachments(attachments);
        }

        Task task = taskMapper.selectTaskByTaskId(submission.getTaskId());
        if (task != null && Task.STATUS_IN_PROGRESS.equals(task.getStatus())) {
            updateTaskStatus(submission.getTaskId(), Task.STATUS_COMPLETED, submission.getUserId(), "任务提交完成");
        }

        return result;
    }

    @Override
    public TaskSubmission selectTaskSubmissionByTaskIdAndUserId(Long taskId, Long userId) {
        return taskSubmissionMapper.selectTaskSubmissionByTaskIdAndUserId(taskId, userId);
    }

    @Override
    public List<TaskAttachment> selectTaskAttachmentsBySubmissionId(Long submissionId) {
        return taskAttachmentMapper.selectTaskAttachmentsBySubmissionId(submissionId);
    }

    @Override
    public void handleTaskOverdue() {
        List<Task> overdueTasks = taskMapper.selectOverdueTasks();
        for (Task task : overdueTasks) {
            updateTaskStatus(task.getTaskId(), Task.STATUS_OVERDUE, 0L, "系统自动标记为已逾期");

            TaskWarning warning = new TaskWarning();
            warning.setTaskId(task.getTaskId());
            warning.setWarningType(TaskWarning.TYPE_OVERDUE);
            warning.setWarningTime(DateUtils.getNowDate());
            warning.setStatus(TaskWarning.STATUS_UNREAD);
            taskWarningMapper.insertTaskWarning(warning);
        }
    }

    @Override
    public void handleTaskWarning() {
        List<Task> upcomingTasks = taskMapper.selectUpcomingOverdueTasks(1);
        for (Task task : upcomingTasks) {
            TaskWarning warning = new TaskWarning();
            warning.setTaskId(task.getTaskId());
            warning.setWarningType(TaskWarning.TYPE_UPCOMING);
            warning.setWarningTime(DateUtils.getNowDate());
            warning.setStatus(TaskWarning.STATUS_UNREAD);
            taskWarningMapper.insertTaskWarning(warning);
        }
    }
}