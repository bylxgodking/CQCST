package com.ruoyi.cqcst.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cqcst.domain.ArticleCategory;
import com.ruoyi.cqcst.service.IArticleCategoryService;
import com.ruoyi.common.utils.poi.ExcelUtil;

/**
 * 文章分类Controller
 *
 * @author ruoyi
 * @date 2026-03-03
 */
@RestController
@RequestMapping("/cms/category")
public class ArticleCategoryController extends BaseController {
    @Autowired
    private IArticleCategoryService articleCategoryService;

    /**
     * 查询文章分类列表
     */
    @PreAuthorize("@ss.hasPermi('cms:category:list')")
    @GetMapping("/list")
    public AjaxResult list(ArticleCategory category) {
        if (!getLoginUser().getUser().isAdmin()) {
            category.setUserId(getUserId());
        }
        List<ArticleCategory> list = articleCategoryService.selectList(category);
        return success(list);
    }

    /**
     * 导出文章分类列表
     */
    @PreAuthorize("@ss.hasPermi('cms:category:export')")
    @Log(title = "文章分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ArticleCategory cqcstArticleCategory) {
        List<ArticleCategory> list = articleCategoryService.selectList(cqcstArticleCategory);
        ExcelUtil<ArticleCategory> util = new ExcelUtil<ArticleCategory>(ArticleCategory.class);
        util.exportExcel(response, list, "文章分类数据");
    }

    /**
     * 获取文章分类详细信息
     */
    @PreAuthorize("@ss.hasPermi('cms:category:query')")
    @GetMapping(value = "/{categoryId}")
    public AjaxResult getInfo(@PathVariable("categoryId") Long categoryId) {
        return success(articleCategoryService.selectByCategoryId(categoryId));
    }

    /**
     * 新增文章分类
     */
    @PreAuthorize("@ss.hasPermi('cms:category:add')")
    @Log(title = "文章分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ArticleCategory cqcstArticleCategory) {
        cqcstArticleCategory.setCreateBy(getUsername());
        return toAjax(articleCategoryService.insert(cqcstArticleCategory));
    }

    /**
     * 修改文章分类
     */
    @PreAuthorize("@ss.hasPermi('cms:category:edit')")
    @Log(title = "文章分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ArticleCategory cqcstArticleCategory) {
        cqcstArticleCategory.setUpdateBy(getUsername());
        return toAjax(articleCategoryService.update(cqcstArticleCategory));
    }

    /*
     * 根据categoryId删除文章分类，如果存在子分类则不允许删除
     * @param categoryId
     * */
    @PreAuthorize("@ss.hasPermi('cms:category:remove')")
    @Log(title = "文章分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{categoryId}")
    public AjaxResult remove(@PathVariable Long categoryId) {
        if (articleCategoryService.hasChildByCategoryId(categoryId)) {
            return warn("存在下级分类,不允许删除");
        }
        return toAjax(articleCategoryService.deleteByCategoryId(categoryId));
    }
}
