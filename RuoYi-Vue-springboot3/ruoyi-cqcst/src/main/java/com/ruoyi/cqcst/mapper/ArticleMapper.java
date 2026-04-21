package com.ruoyi.cqcst.mapper;

import java.util.List;
import com.ruoyi.cqcst.domain.Article;

/**
 * 文章信息Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-05
 */
public interface ArticleMapper
{
    /**
     * 查询文章信息
     * 
     * @param params 参数Map，包含articleId和userId
     * @return 文章信息
     */
    public Article selectArticleByArticleId(java.util.Map<String, Object> params);

    /**
     * 查询文章信息列表
     * 
     * @param article 文章信息
     * @return 文章信息集合
     */
    public List<Article> selectArticleList(Article article);

    /**
     * 新增文章信息
     * 
     * @param article 文章信息
     * @return 结果
     */
    public int insertArticle(Article article);

    /**
     * 修改文章信息
     * 
     * @param article 文章信息
     * @return 结果
     */
    public int updateArticle(Article article);

    /**
     * 删除文章信息
     * 
     * @param articleId 文章信息主键
     * @return 结果
     */
    public int deleteArticleByArticleId(Long articleId);

    /**
     * 批量删除文章信息
     * 
     * @param articleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteArticleByArticleIds(Long[] articleIds);
    
    /**
     * 插入文章部门权限
     * 
     * @param article 文章信息
     * @return 结果
     */
    public int insertArticleDeptScope(Article article);
    
    /**
     * 插入文章用户权限
     * 
     * @param article 文章信息
     * @return 结果
     */
    public int insertArticleUserScope(Article article);
    
    /**
     * 删除文章权限
     * 
     * @param articleId 文章ID
     * @return 结果
     */
    public int deleteArticleScopeByArticleId(Long articleId);
    
    /**
     * 查询用户可查看的文章列表
     * 
     * @param article 文章信息
     * @return 文章信息集合
     */
    public List<Article> selectArticleListByUser(Article article);
    
    /**
     * 查询文章部门权限
     * 
     * @param articleId 文章ID
     * @return 部门ID列表
     */
    public List<Long> selectArticleDeptIds(Long articleId);
    
    /**
     * 查询文章用户权限
     * 
     * @param articleId 文章ID
     * @return 用户ID列表
     */
    public List<Long> selectArticleUserIds(Long articleId);
}
