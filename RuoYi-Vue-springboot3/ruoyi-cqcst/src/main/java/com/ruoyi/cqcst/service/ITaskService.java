package com.ruoyi.cqcst.service;

import com.ruoyi.cqcst.domain.*;

import java.util.List;

public interface ITaskService {
    /**
     * 查询任务列表
     * @param task 任务信息
     * @return 任务列表
     */
    List<Task> selectTaskList(Task task);

    /**
     * 根据ID查询任务
     * @param taskId 任务ID
     * @return 任务信息
     */
    Task selectTaskByTaskId(Long taskId);

    /**
     * 新增任务
     * @param task 任务信息
     * @param recipients 接收对象列表
     * @param formConfig 表单配置
     * @return 结果
     */
    int insertTask(Task task, List<TaskRecipient> recipients, TaskFormConfig formConfig);

    /**
     * 修改任务
     * @param task 任务信息
     * @param recipients 接收对象列表
     * @param formConfig 表单配置
     * @return 结果
     */
    int updateTask(Task task, List<TaskRecipient> recipients, TaskFormConfig formConfig);

    /**
     * 删除任务
     * @param taskId 任务ID
     * @return 结果
     */
    int deleteTaskByTaskId(Long taskId);

    /**
     * 批量删除任务
     * @param taskIds 任务ID列表
     * @return 结果
     */
    int deleteTaskByTaskIds(List<Long> taskIds);

    /**
     * 更新任务状态
     * @param taskId 任务ID
     * @param newStatus 新状态
     * @param operatorId 操作人ID
     * @param remark 备注
     * @return 结果
     */
    int updateTaskStatus(Long taskId, String newStatus, Long operatorId, String remark);

    /**
     * 查询任务接收对象
     * @param taskId 任务ID
     * @return 接收对象列表
     */
    List<TaskRecipient> selectTaskRecipientsByTaskId(Long taskId);

    /**
     * 查询任务状态历史
     * @param taskId 任务ID
     * @return 状态历史列表
     */
    List<TaskStatusHistory> selectTaskStatusHistoryByTaskId(Long taskId);

    /**
     * 查询任务表单配置
     * @param taskId 任务ID
     * @return 表单配置
     */
    TaskFormConfig selectTaskFormConfigByTaskId(Long taskId);

    /**
     * 提交任务
     * @param submission 提交信息
     * @param attachments 附件列表
     * @return 结果
     */
    int submitTask(TaskSubmission submission, List<TaskAttachment> attachments);

    /**
     * 查询任务提交
     * @param taskId 任务ID
     * @param userId 用户ID
     * @return 提交信息
     */
    TaskSubmission selectTaskSubmissionByTaskIdAndUserId(Long taskId, Long userId);

    /**
     * 查询任务附件
     * @param submissionId 提交ID
     * @return 附件列表
     */
    List<TaskAttachment> selectTaskAttachmentsBySubmissionId(Long submissionId);

    /**
     * 处理任务超时
     */
    void handleTaskOverdue();

    /**
     * 处理任务预警
     */
    void handleTaskWarning();
}