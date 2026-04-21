package com.ruoyi.cqcst.mapper;

import com.ruoyi.cqcst.domain.Task;

import java.util.List;

public interface TaskMapper {
    /**
     * 查询任务列表
     * @param task 任务信息
     * @return 任务列表
     */
    List<Task> selectTaskList(Task task);

    /**
     * 根据ID查询任务
     * @param taskId 任务ID
     * @return 任务信息
     */
    Task selectTaskByTaskId(Long taskId);

    /**
     * 新增任务
     * @param task 任务信息
     * @return 结果
     */
    int insertTask(Task task);

    /**
     * 修改任务
     * @param task 任务信息
     * @return 结果
     */
    int updateTask(Task task);

    /**
     * 删除任务
     * @param taskId 任务ID
     * @return 结果
     */
    int deleteTaskByTaskId(Long taskId);

    /**
     * 批量删除任务
     * @param taskIds 任务ID列表
     * @return 结果
     */
    int deleteTaskByTaskIds(List<Long> taskIds);

    /**
     * 查询即将超时的任务
     * @param days 提前天数
     * @return 任务列表
     */
    List<Task> selectUpcomingOverdueTasks(int days);

    /**
     * 查询已超时的任务
     * @return 任务列表
     */
    List<Task> selectOverdueTasks();
}