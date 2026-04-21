package com.ruoyi.cqcst.controller;

import com.ruoyi.cqcst.domain.*;
import com.ruoyi.cqcst.service.ITaskService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/cqcst/task")
public class TaskController extends BaseController {

    @Autowired
    private ITaskService taskService;

    @PreAuthorize("@ss.hasPermi('cqcst:task:list')")
    @GetMapping("/list")
    public TableDataInfo list(Task task) {
        startPage();
        List<Task> list = taskService.selectTaskList(task);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('cqcst:task:export')")
    @PostMapping("/export")
    public void export(HttpServletResponse response, Task task) {
        List<Task> list = taskService.selectTaskList(task);
        ExcelUtil<Task> util = new ExcelUtil<Task>(Task.class);
        util.exportExcel(response, list, "任务数据");
    }

    @PreAuthorize("@ss.hasPermi('cqcst:task:query')")
    @GetMapping(value = "/{taskId}")
    public AjaxResult getInfo(@PathVariable("taskId") Long taskId) {
        Task task = taskService.selectTaskByTaskId(taskId);
        List<TaskRecipient> recipients = taskService.selectTaskRecipientsByTaskId(taskId);
        TaskFormConfig formConfig = taskService.selectTaskFormConfigByTaskId(taskId);
        AjaxResult result = AjaxResult.success();
        result.put("task", task);
        result.put("recipients", recipients);
        result.put("formConfig", formConfig);
        return result;
    }

    @PreAuthorize("@ss.hasPermi('cqcst:task:add')")
    @PostMapping
    public AjaxResult add(@RequestBody TaskRequest request) {
        Task task = request.getTask();
        task.setCreatorId(SecurityUtils.getUserId());
        return toAjax(taskService.insertTask(task, request.getRecipients(), request.getFormConfig()));
    }

    @PreAuthorize("@ss.hasPermi('cqcst:task:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody TaskRequest request) {
        return toAjax(taskService.updateTask(request.getTask(), request.getRecipients(), request.getFormConfig()));
    }

    @PreAuthorize("@ss.hasPermi('cqcst:task:remove')")
    @DeleteMapping("/{taskIds}")
    public AjaxResult remove(@PathVariable List<Long> taskIds) {
        return toAjax(taskService.deleteTaskByTaskIds(taskIds));
    }

    @PreAuthorize("@ss.hasPermi('cqcst:task:edit')")
    @PutMapping("/status")
    public AjaxResult updateStatus(@RequestBody TaskStatusRequest request) {
        return toAjax(taskService.updateTaskStatus(
                request.getTaskId(),
                request.getStatus(),
                SecurityUtils.getUserId(),
                request.getRemark()
        ));
    }

    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody TaskSubmitRequest request) {
        TaskSubmission submission = request.getSubmission();
        submission.setUserId(SecurityUtils.getUserId());
        return toAjax(taskService.submitTask(submission, request.getAttachments()));
    }

    @GetMapping("/submission")
    public AjaxResult getSubmission(@RequestParam Long taskId) {
        TaskSubmission submission = taskService.selectTaskSubmissionByTaskIdAndUserId(taskId, SecurityUtils.getUserId());
        if (submission != null) {
            List<TaskAttachment> attachments = taskService.selectTaskAttachmentsBySubmissionId(submission.getSubmissionId());
            AjaxResult result = AjaxResult.success();
            result.put("submission", submission);
            result.put("attachments", attachments);
            return result;
        }
        return AjaxResult.success();
    }

    @GetMapping("/history/{taskId}")
    public AjaxResult getStatusHistory(@PathVariable Long taskId) {
        List<TaskStatusHistory> historyList = taskService.selectTaskStatusHistoryByTaskId(taskId);
        return AjaxResult.success(historyList);
    }
}