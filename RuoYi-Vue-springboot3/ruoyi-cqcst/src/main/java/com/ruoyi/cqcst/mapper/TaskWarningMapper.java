package com.ruoyi.cqcst.mapper;

import com.ruoyi.cqcst.domain.TaskWarning;

import java.util.List;

public interface TaskWarningMapper {
    /**
     * 查询任务预警列表
     * @param warning 预警信息
     * @return 预警列表
     */
    List<TaskWarning> selectTaskWarningList(TaskWarning warning);

    /**
     * 新增任务预警
     * @param warning 预警信息
     * @return 结果
     */
    int insertTaskWarning(TaskWarning warning);

    /**
     * 批量新增任务预警
     * @param warnings 预警列表
     * @return 结果
     */
    int batchInsertTaskWarnings(List<TaskWarning> warnings);

    /**
     * 更新预警状态
     * @param warning 预警信息
     * @return 结果
     */
    int updateTaskWarningStatus(TaskWarning warning);

    /**
     * 删除任务预警
     * @param taskId 任务ID
     * @return 结果
     */
    int deleteTaskWarningsByTaskId(Long taskId);
}
