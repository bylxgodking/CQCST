package com.ruoyi.cqcst.domain;

import com.ruoyi.common.core.domain.BaseEntity;

public class TaskWarning extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long warningId;
    private Long taskId;
    private String warningType;
    private java.util.Date warningTime;
    private String status;

    // 预警类型常量
    public static final String TYPE_UPCOMING = "UPCOMING";
    public static final String TYPE_OVERDUE = "OVERDUE";

    // 预警状态常量
    public static final String STATUS_UNREAD = "UNREAD";
    public static final String STATUS_READ = "READ";

    public Long getWarningId() {
        return warningId;
    }

    public void setWarningId(Long warningId) {
        this.warningId = warningId;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getWarningType() {
        return warningType;
    }

    public void setWarningType(String warningType) {
        this.warningType = warningType;
    }

    public java.util.Date getWarningTime() {
        return warningTime;
    }

    public void setWarningTime(java.util.Date warningTime) {
        this.warningTime = warningTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
