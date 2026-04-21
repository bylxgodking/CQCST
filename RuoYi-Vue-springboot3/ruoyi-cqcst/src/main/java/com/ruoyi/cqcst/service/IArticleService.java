package com.ruoyi.cqcst.service;

import java.util.List;
import com.ruoyi.cqcst.domain.Article;

/**
 * 文章信息Service接口
 * 
 * @author ruoyi
 * @date 2026-03-05
 */
public interface IArticleService
{
    /**
     * 查询文章信息
     * 
     * @param articleId 文章信息主键
     * @return 文章信息
     */
    public Article selectArticleByArticleId(Long articleId);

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
     * 批量删除文章信息
     * 
     * @param articleIds 需要删除的文章信息主键集合
     * @return 结果
     */
    public int deleteArticleByArticleIds(Long[] articleIds);

    /**
     * 删除文章信息信息
     * 
     * @param articleId 文章信息主键
     * @return 结果
     */
    public int deleteArticleByArticleId(Long articleId);
    
    /**
     * 查询用户可查看的文章列表
     * 
     * @param article 文章信息
     * @return 文章信息集合
     */
    public List<Article> selectArticleListByUser(Article article);
    
    /**
     * 根据用户权限查询文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 文章信息
     */
    public Article selectArticleByUser(Long articleId, Long userId);
    
    /**
     * 查询文章详情（包含权限信息）
     * 
     * @param articleId 文章ID
     * @return 文章信息
     */
    public Article selectArticleWithScope(Long articleId);
}
