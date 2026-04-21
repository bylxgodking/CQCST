package com.ruoyi.cqcst.task;

import com.ruoyi.cqcst.service.ITaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TaskScheduledTask {

    @Autowired
    private ITaskService taskService;

    /**
     * 每天凌晨执行任务状态检查
     */
    @Scheduled(cron = "0 0 0 * * ?")
    public void checkTaskStatus() {
        // 处理任务超时
        taskService.handleTaskOverdue();
        // 处理任务预警
        taskService.handleTaskWarning();
    }

    /**
     * 每小时执行一次任务状态检查
     */
    @Scheduled(cron = "0 0 * * * ?")
    public void checkTaskStatusHourly() {
        // 处理任务超时
        taskService.handleTaskOverdue();
    }
}
