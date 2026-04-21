package com.ruoyi.cqcst.mapper;

import com.ruoyi.cqcst.domain.TaskAttachment;

import java.util.List;

public interface TaskAttachmentMapper {
    /**
     * 根据提交ID查询附件
     * @param submissionId 提交ID
     * @return 附件列表
     */
    List<TaskAttachment> selectTaskAttachmentsBySubmissionId(Long submissionId);

    /**
     * 新增任务附件
     * @param attachment 附件信息
     * @return 结果
     */
    int insertTaskAttachment(TaskAttachment attachment);

    /**
     * 批量新增任务附件
     * @param attachments 附件列表
     * @return 结果
     */
    int batchInsertTaskAttachments(List<TaskAttachment> attachments);

    /**
     * 删除任务附件
     * @param submissionId 提交ID
     * @return 结果
     */
    int deleteTaskAttachmentsBySubmissionId(Long submissionId);
}
