package com.ruoyi.cqcst.mapper;

import com.ruoyi.cqcst.domain.TaskStatusHistory;

import java.util.List;

public interface TaskStatusHistoryMapper {
    /**
     * 根据任务ID查询状态历史
     * @param taskId 任务ID
     * @return 状态历史列表
     */
    List<TaskStatusHistory> selectTaskStatusHistoryByTaskId(Long taskId);

    /**
     * 新增状态历史
     * @param history 状态历史信息
     * @return 结果
     */
    int insertTaskStatusHistory(TaskStatusHistory history);
}
