package com.ruoyi.cqcst.mapper;

import java.util.List;
import com.ruoyi.cqcst.domain.ArticleCategory;

/**
 * 文章分类Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-03
 */
public interface ArticleCategoryMapper
{
    /**
     * 查询文章分类
     * 
     * @param categoryId 文章分类主键
     * @return 文章分类
     */
    public ArticleCategory selectByCategoryId(Long categoryId);

    /**
     * 是否存在子节点
     *
     * @param categoryId 分类ID
     * @return 结果
     */
    public int hasChildById(Long categoryId);

    public List<ArticleCategory> selectChildrenById(Long categoryId);

    /**
     * 查询文章分类列表
     * 
     * @param articleCategory 文章分类
     * @return 文章分类集合
     */
    public List<ArticleCategory> selectList(ArticleCategory articleCategory);

    /**
     * 新增文章分类
     * 
     * @param articleCategory 文章分类
     * @return 结果
     */
    public int insert(ArticleCategory articleCategory);

    /**
     * 修改文章分类
     * 
     * @param articleCategory 文章分类
     * @return 结果
     */
    public int update(ArticleCategory articleCategory);

    /**
     * 删除文章分类
     * 
     * @param categoryId 文章分类主键
     * @return 结果
     */
    public int deleteByCategoryId(Long categoryId);
}
