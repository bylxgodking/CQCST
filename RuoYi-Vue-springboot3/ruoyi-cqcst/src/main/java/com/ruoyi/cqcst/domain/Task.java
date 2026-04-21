package com.ruoyi.cqcst.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.util.Date;

public class Task extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long taskId;
    private String taskName;
    private String taskDesc;
    private Date startTime;
    private Date endTime;
    private String status;
    private Integer needForm;
    private Integer needFile;
    private String fileTypes;
    private Integer fileSizeLimit;
    private Integer warningDays;
    private Long creatorId;

    // 状态常量
    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_IN_PROGRESS = "IN_PROGRESS";
    public static final String STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_OVERDUE = "OVERDUE";
    public static final String STATUS_CANCELLED = "CANCELLED";

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskDesc() {
        return taskDesc;
    }

    public void setTaskDesc(String taskDesc) {
        this.taskDesc = taskDesc;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getNeedForm() {
        return needForm;
    }

    public void setNeedForm(Integer needForm) {
        this.needForm = needForm;
    }

    public Integer getNeedFile() {
        return needFile;
    }

    public void setNeedFile(Integer needFile) {
        this.needFile = needFile;
    }

    public String getFileTypes() {
        return fileTypes;
    }

    public void setFileTypes(String fileTypes) {
        this.fileTypes = fileTypes;
    }

    public Integer getFileSizeLimit() {
        return fileSizeLimit;
    }

    public void setFileSizeLimit(Integer fileSizeLimit) {
        this.fileSizeLimit = fileSizeLimit;
    }

    public Integer getWarningDays() {
        return warningDays;
    }

    public void setWarningDays(Integer warningDays) {
        this.warningDays = warningDays;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }
}
