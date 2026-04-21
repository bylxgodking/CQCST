package com.ruoyi.cqcst.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cqcst.mapper.ArticleMapper;
import com.ruoyi.cqcst.domain.Article;
import com.ruoyi.cqcst.service.IArticleService;

/**
 * 文章信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-05
 */
@Service
public class ArticleServiceImpl implements IArticleService
{
    @Autowired
    private ArticleMapper articleMapper;

    /**
     * 查询文章信息
     * 
     * @param articleId 文章信息主键
     * @return 文章信息
     */
    @Override
    public Article selectArticleByArticleId(Long articleId)
    {
        Map<String, Object> params = new HashMap<>();
        params.put("articleId", articleId);
        return articleMapper.selectArticleByArticleId(params);
    }

    /**
     * 查询文章信息列表
     * 
     * @param article 文章信息
     * @return 文章信息
     */
    @Override
    public List<Article> selectArticleList(Article article)
    {
        return articleMapper.selectArticleList(article);
    }

    /**
     * 新增文章信息
     * 
     * @param article 文章信息
     * @return 结果
     */
    @Override
    public int insertArticle(Article article)
    {
        article.setCreateTime(DateUtils.getNowDate());
        int result = articleMapper.insertArticle(article);
        if (result > 0) {
            // 处理部门权限
            if (article.getDeptIds() != null && article.getDeptIds().length > 0) {
                articleMapper.insertArticleDeptScope(article);
            }
            // 处理用户权限
            if (article.getUserIds() != null && article.getUserIds().length > 0) {
                articleMapper.insertArticleUserScope(article);
            }
        }
        return result;
    }

    /**
     * 修改文章信息
     * 
     * @param article 文章信息
     * @return 结果
     */
    @Override
    public int updateArticle(Article article)
    {
        article.setUpdateTime(DateUtils.getNowDate());
        int result = articleMapper.updateArticle(article);
        if (result > 0) {
            // 先删除原有权限
            articleMapper.deleteArticleScopeByArticleId(article.getArticleId());
            // 处理部门权限
            if (article.getDeptIds() != null && article.getDeptIds().length > 0) {
                articleMapper.insertArticleDeptScope(article);
            }
            // 处理用户权限
            if (article.getUserIds() != null && article.getUserIds().length > 0) {
                articleMapper.insertArticleUserScope(article);
            }
        }
        return result;
    }

    /**
     * 批量删除文章信息
     * 
     * @param articleIds 需要删除的文章信息主键
     * @return 结果
     */
    @Override
    public int deleteArticleByArticleIds(Long[] articleIds)
    {
        int result = articleMapper.deleteArticleByArticleIds(articleIds);
        if (result > 0) {
            // 删除权限
            for (Long articleId : articleIds) {
                articleMapper.deleteArticleScopeByArticleId(articleId);
            }
        }
        return result;
    }

    /**
     * 删除文章信息信息
     * 
     * @param articleId 文章信息主键
     * @return 结果
     */
    @Override
    public int deleteArticleByArticleId(Long articleId)
    {
        int result = articleMapper.deleteArticleByArticleId(articleId);
        if (result > 0) {
            // 删除权限
            articleMapper.deleteArticleScopeByArticleId(articleId);
        }
        return result;
    }

    /**
     * 查询用户可查看的文章列表
     * 
     * @param article 文章信息
     * @return 文章信息集合
     */
    @Override
    public List<Article> selectArticleListByUser(Article article)
    {
        return articleMapper.selectArticleListByUser(article);
    }

    /**
     * 根据用户权限查询文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 文章信息
     */
    @Override
    public Article selectArticleByUser(Long articleId, Long userId)
    {
        Map<String, Object> params = new HashMap<>();
        params.put("articleId", articleId);
        params.put("userId", userId);
        return articleMapper.selectArticleByArticleId(params);
    }

    /**
     * 查询文章详情（包含权限信息）
     * 
     * @param articleId 文章ID
     * @return 文章信息
     */
    @Override
    public Article selectArticleWithScope(Long articleId)
    {
        Article article = selectArticleByArticleId(articleId);
        if (article != null) {
            List<Long> deptIds = articleMapper.selectArticleDeptIds(articleId);
            List<Long> userIds = articleMapper.selectArticleUserIds(articleId);
            if (deptIds != null) {
                article.setDeptIds(deptIds.stream().map(String::valueOf).toArray(String[]::new));
            }
            if (userIds != null) {
                article.setUserIds(userIds.stream().map(String::valueOf).toArray(String[]::new));
            }
        }
        return article;
    }
}
