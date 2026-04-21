package com.ruoyi.cqcst.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 文章信息对象 cms_article
 * 
 * @author ruoyi
 * @date 2026-03-05
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Article extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 文章ID */
    @Excel(name = "文章ID")
    private Long articleId;

    /** 文章标题 */
    @Excel(name = "文章标题")
    private String title;

    /** 文章内容 */
    private String content;

    /** 文章摘要 */
    private String summary;

    /** 所属分类ID（关联cms_article_category表） */
    private Long categoryId;

    /** 分类名称（冗余字段，优化查询） */
    @Excel(name = "分类名称", readConverterExp = "冗=余字段，优化查询")
    private String categoryName;

    /** 封面图片URL */
    @Excel(name = "封面图片URL")
    private String coverImg;

    /** 文章作者 */
    @Excel(name = "文章作者")
    private String author;

    /** 文章来源 */
    @Excel(name = "文章来源")
    private String source;

    /** 状态（0-草稿 1-发布 2-下架） */
    @Excel(name = "状态")
    private String status;

    /** 浏览量 */
    @Excel(name = "浏览量")
    private Long viewCount;

    private Long userId;

    private String[] deptIds;
    private String[] userIds;

    private Integer deptCount;
    private Integer userCount;

    private String deptNames;
    private String userNames;
}
