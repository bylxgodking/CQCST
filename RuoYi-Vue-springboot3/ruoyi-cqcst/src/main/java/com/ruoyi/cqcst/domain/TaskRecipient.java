package com.ruoyi.cqcst.domain;

import com.ruoyi.common.core.domain.BaseEntity;

public class TaskRecipient extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long recipientId;
    private Long taskId;
    private String recipientType;
    private Long recipientIdValue;

    // 接收对象类型常量
    public static final String TYPE_DEPT = "DEPT";
    public static final String TYPE_USER = "USER";

    public Long getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(Long recipientId) {
        this.recipientId = recipientId;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getRecipientType() {
        return recipientType;
    }

    public void setRecipientType(String recipientType) {
        this.recipientType = recipientType;
    }

    public Long getRecipientIdValue() {
        return recipientIdValue;
    }

    public void setRecipientIdValue(Long recipientIdValue) {
        this.recipientIdValue = recipientIdValue;
    }
}
