package com.ruoyi.cqcst.service.impl;

import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cqcst.mapper.ArticleCategoryMapper;
import com.ruoyi.cqcst.domain.ArticleCategory;
import com.ruoyi.cqcst.service.IArticleCategoryService;

/**
 * 文章分类Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-03
 */
@Service
public class ArticleCategoryServiceImpl implements IArticleCategoryService {
    @Autowired
    private ArticleCategoryMapper articleCategoryMapper;

    /**
     * 查询文章分类
     *
     * @param categoryId 文章分类主键
     * @return 文章分类
     */
    @Override
    public ArticleCategory selectByCategoryId(Long categoryId) {
        return articleCategoryMapper.selectByCategoryId(categoryId);
    }

    /**
     * 查询文章分类列表
     *
     * @param articleCategory 文章分类
     * @return 文章分类
     */
    @Override
    public List<ArticleCategory> selectList(ArticleCategory articleCategory) {
        return articleCategoryMapper.selectList(articleCategory);
    }

    @Override
    public boolean hasChildByCategoryId(Long categoryId) {
        return articleCategoryMapper.hasChildById(categoryId) > 0;
    }


    /**
     * 新增文章分类
     *
     * @param articleCategory 文章分类
     * @return 结果
     */
    @Override
    public int insert(ArticleCategory articleCategory) {
        var info = articleCategoryMapper.selectByCategoryId(articleCategory.getParentId());

        if (info == null)
            articleCategory.setAncestors("0");
        else
            articleCategory.setAncestors(info.getAncestors() + "," + articleCategory.getParentId());
        articleCategory.setCreateTime(DateUtils.getNowDate());
        return articleCategoryMapper.insert(articleCategory);
    }

    /**
     * 修改文章分类
     *
     * @param articleCategory 文章分类
     * @return 结果
     */
    @Override
    public int update(ArticleCategory articleCategory) {
        ArticleCategory newParent = articleCategoryMapper.selectByCategoryId(articleCategory.getParentId());
        String newAncestors = newParent == null ? "0" : newParent.getAncestors() + "," + newParent.getCategoryId();

        articleCategory.setAncestors(newAncestors);

        // 同步更新所有子节点的ancestors（修复前缀替换逻辑）
        String oldAncestors = articleCategoryMapper.selectByCategoryId(articleCategory.getCategoryId()).getAncestors();
        List<ArticleCategory> children = articleCategoryMapper.selectChildrenById(articleCategory.getCategoryId());
        for (ArticleCategory child : children) {
            String newChildAncestors = child.getAncestors().replaceFirst(oldAncestors, newAncestors);
            child.setAncestors(newChildAncestors);
            child.setUpdateTime(DateUtils.getNowDate()); // 同步更新子节点修改时间
            articleCategoryMapper.update(child);
        }
        articleCategory.setUpdateTime(DateUtils.getNowDate());
        return articleCategoryMapper.update(articleCategory);
    }

    /**
     * 删除文章分类信息
     *
     * @param categoryId 文章分类主键
     * @return 结果
     */
    @Override
    public int deleteByCategoryId(Long categoryId) {
        return articleCategoryMapper.deleteByCategoryId(categoryId);
    }
}
