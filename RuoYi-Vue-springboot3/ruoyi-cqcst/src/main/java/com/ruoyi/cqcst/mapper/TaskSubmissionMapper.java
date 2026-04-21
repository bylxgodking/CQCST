package com.ruoyi.cqcst.mapper;

import com.ruoyi.cqcst.domain.TaskSubmission;

import java.util.List;

public interface TaskSubmissionMapper {
    /**
     * 查询任务提交列表
     * @param submission 提交信息
     * @return 提交列表
     */
    List<TaskSubmission> selectTaskSubmissionList(TaskSubmission submission);

    /**
     * 根据ID查询提交
     * @param submissionId 提交ID
     * @return 提交信息
     */
    TaskSubmission selectTaskSubmissionBySubmissionId(Long submissionId);

    /**
     * 根据任务ID和用户ID查询提交
     * @param taskId 任务ID
     * @param userId 用户ID
     * @return 提交信息
     */
    TaskSubmission selectTaskSubmissionByTaskIdAndUserId(Long taskId, Long userId);

    /**
     * 新增任务提交
     * @param submission 提交信息
     * @return 结果
     */
    int insertTaskSubmission(TaskSubmission submission);

    /**
     * 修改任务提交
     * @param submission 提交信息
     * @return 结果
     */
    int updateTaskSubmission(TaskSubmission submission);

    /**
     * 删除任务提交
     * @param submissionId 提交ID
     * @return 结果
     */
    int deleteTaskSubmissionBySubmissionId(Long submissionId);

    /**
     * 批量删除任务提交
     * @param submissionIds 提交ID列表
     * @return 结果
     */
    int deleteTaskSubmissionBySubmissionIds(Long[] submissionIds);
}
