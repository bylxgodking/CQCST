package com.ruoyi.cqcst.domain;

import java.util.List;

public class TaskSubmitRequest {
    private TaskSubmission submission;
    private List<TaskAttachment> attachments;

    public TaskSubmission getSubmission() {
        return submission;
    }

    public void setSubmission(TaskSubmission submission) {
        this.submission = submission;
    }

    public List<TaskAttachment> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<TaskAttachment> attachments) {
        this.attachments = attachments;
    }
}
