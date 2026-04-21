package com.ruoyi.cqcst.domain;

import com.ruoyi.common.core.domain.BaseEntity;

public class TaskFormConfig extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long configId;
    private Long taskId;
    private String formConfig;

    public Long getConfigId() {
        return configId;
    }

    public void setConfigId(Long configId) {
        this.configId = configId;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getFormConfig() {
        return formConfig;
    }

    public void setFormConfig(String formConfig) {
        this.formConfig = formConfig;
    }
}
