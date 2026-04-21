package com.ruoyi.cqcst.domain;

import com.ruoyi.common.core.domain.BaseEntity;

public class TaskSubmission extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long submissionId;
    private Long taskId;
    private Long userId;
    private String formData;
    private java.util.Date submitTime;
    private String status;
    private String remark;

    // 提交状态常量
    public static final String STATUS_SUBMITTED = "SUBMITTED";
    public static final String STATUS_APPROVED = "APPROVED";
    public static final String STATUS_REJECTED = "REJECTED";

    public Long getSubmissionId() {
        return submissionId;
    }

    public void setSubmissionId(Long submissionId) {
        this.submissionId = submissionId;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFormData() {
        return formData;
    }

    public void setFormData(String formData) {
        this.formData = formData;
    }

    public java.util.Date getSubmitTime() {
        return submitTime;
    }

    public void setSubmitTime(java.util.Date submitTime) {
        this.submitTime = submitTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
