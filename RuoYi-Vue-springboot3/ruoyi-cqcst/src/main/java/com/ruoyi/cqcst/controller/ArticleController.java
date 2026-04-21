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
import com.ruoyi.cqcst.domain.Article;
import com.ruoyi.cqcst.service.IArticleService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 文章信息Controller
 *
 * @author ruoyi
 * @date 2026-03-05
 */
@RestController
@RequestMapping("/cms/article")
public class ArticleController extends BaseController {
    @Autowired
    private IArticleService cmsIArticleService;

    /**
     * 查询文章信息列表
     */
    @PreAuthorize("@ss.hasPermi('cms:article:list')")
    @GetMapping("/list")
    public TableDataInfo list(Article article) {
        if (!getLoginUser().getUser().isAdmin()) {
            article.setUserId(getUserId());
        }
        startPage();
        List<Article> list = cmsIArticleService.selectArticleList(article);
        return getDataTable(list);
    }
    
    /**
     * 查询用户可查看的文章列表
     */
    @GetMapping("/user/list")
    public TableDataInfo userList(Article article) {
        article.setUserId(getUserId());
        startPage();
        List<Article> list = cmsIArticleService.selectArticleListByUser(article);
        return getDataTable(list);
    }

    /**
     * 导出文章信息列表
     */
    @PreAuthorize("@ss.hasPermi('cms:article:export')")
    @Log(title = "文章信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Article article) {
        List<Article> list = cmsIArticleService.selectArticleList(article);
        ExcelUtil<Article> util = new ExcelUtil<Article>(Article.class);
        util.exportExcel(response, list, "文章信息数据");
    }

    /**
     * 获取文章信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('cms:article:query')")
    @GetMapping(value = "/{articleId}")
    public AjaxResult getInfo(@PathVariable("articleId") Long articleId) {
        return success(cmsIArticleService.selectArticleWithScope(articleId));
    }
    
    /**
     * 获取用户可查看的文章详情
     */
    @GetMapping(value = "/user/{articleId}")
    public AjaxResult getUserInfo(@PathVariable("articleId") Long articleId) {
        Article article = cmsIArticleService.selectArticleByUser(articleId, getUserId());
        if (article == null) {
            return error("无权限查看该文章");
        }
        return success(article);
    }

    /**
     * 新增文章信息
     */
    @PreAuthorize("@ss.hasPermi('cms:article:add')")
    @Log(title = "文章信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Article article) {
        return toAjax(cmsIArticleService.insertArticle(article));
    }

    /**
     * 修改文章信息
     */
    @PreAuthorize("@ss.hasPermi('cms:article:edit')")
    @Log(title = "文章信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Article article) {
        return toAjax(cmsIArticleService.updateArticle(article));
    }

    /**
     * 删除文章信息
     */
    @PreAuthorize("@ss.hasPermi('cms:article:remove')")
    @Log(title = "文章信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{articleIds}")
    public AjaxResult remove(@PathVariable Long[] articleIds) {
        return toAjax(cmsIArticleService.deleteArticleByArticleIds(articleIds));
    }
}
