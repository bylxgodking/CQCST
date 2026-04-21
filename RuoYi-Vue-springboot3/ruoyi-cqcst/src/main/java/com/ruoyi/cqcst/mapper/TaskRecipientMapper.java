package com.ruoyi.cqcst.mapper;

import com.ruoyi.cqcst.domain.TaskRecipient;

import java.util.List;

public interface TaskRecipientMapper {
    /**
     * 根据任务ID查询接收对象
     * @param taskId 任务ID
     * @return 接收对象列表
     */
    List<TaskRecipient> selectTaskRecipientsByTaskId(Long taskId);

    /**
     * 新增任务接收对象
     * @param recipient 接收对象信息
     * @return 结果
     */
    int insertTaskRecipient(TaskRecipient recipient);

    /**
     * 批量新增任务接收对象
     * @param recipients 接收对象列表
     * @return 结果
     */
    int batchInsertTaskRecipients(List<TaskRecipient> recipients);

    /**
     * 删除任务接收对象
     * @param taskId 任务ID
     * @return 结果
     */
    int deleteTaskRecipientsByTaskId(Long taskId);
}
