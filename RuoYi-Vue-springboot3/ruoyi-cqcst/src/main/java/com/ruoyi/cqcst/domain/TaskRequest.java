package com.ruoyi.cqcst.domain;

import java.util.List;

public class TaskRequest {
    private Task task;
    private List<TaskRecipient> recipients;
    private TaskFormConfig formConfig;

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public List<TaskRecipient> getRecipients() {
        return recipients;
    }

    public void setRecipients(List<TaskRecipient> recipients) {
        this.recipients = recipients;
    }

    public TaskFormConfig getFormConfig() {
        return formConfig;
    }

    public void setFormConfig(TaskFormConfig formConfig) {
        this.formConfig = formConfig;
    }
}
