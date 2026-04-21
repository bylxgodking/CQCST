package com.ruoyi.cqcst.mapper;

import com.ruoyi.cqcst.domain.TaskFormConfig;

public interface TaskFormConfigMapper {
    /**
     * 根据任务ID查询表单配置
     * @param taskId 任务ID
     * @return 表单配置
     */
    TaskFormConfig selectTaskFormConfigByTaskId(Long taskId);

    /**
     * 新增表单配置
     * @param config 表单配置信息
     * @return 结果
     */
    int insertTaskFormConfig(TaskFormConfig config);

    /**
     * 修改表单配置
     * @param config 表单配置信息
     * @return 结果
     */
    int updateTaskFormConfig(TaskFormConfig config);

    /**
     * 删除表单配置
     * @param taskId 任务ID
     * @return 结果
     */
    int deleteTaskFormConfigByTaskId(Long taskId);
}
