package com.ruoyi.cqcst.controller;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.Peixun;
import com.ruoyi.cqcst.domain.PeixunTemplate;
import com.ruoyi.cqcst.service.IPeixunService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 培训情况Controller
 *
 * @author ruoyi
 * @date 2026-03-14
 */
@RestController
@RequestMapping("/cqcst/peixun")
public class PeixunController extends BaseController {
    @Autowired
    private IPeixunService peixunService;

    /**
     * 查询培训情况列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:peixun:list')")
    @GetMapping("/list")
    public TableDataInfo list(Peixun peixun) {
        startPage();
        List<Peixun> list = peixunService.selectPeixunList(peixun);
        return getDataTable(list);
    }

    /**
     * 导出培训情况列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:peixun:export')")
    @Log(title = "培训情况", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Peixun peixun) {
        List<Peixun> list = peixunService.selectPeixunList(peixun);
        list.forEach(item -> {
            item.setBelongList(JSON.parseArray(item.getBelongs(), InfoBelong.class));
        });
        ExcelUtil<Peixun> util = new ExcelUtil<Peixun>(Peixun.class);
        util.exportExcel(response, list, "培训情况数据");
    }

    /**
     * 获取培训情况详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:peixun:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(peixunService.selectPeixunById(id));
    }

    /**
     * 新增培训情况
     */
    @PreAuthorize("@ss.hasPermi('cqcst:peixun:add')")
    @Log(title = "培训情况", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Peixun peixun) {
        return toAjax(peixunService.insertEntity(peixun));
    }

    /**
     * 修改培训情况
     */
    @PreAuthorize("@ss.hasPermi('cqcst:peixun:edit')")
    @Log(title = "培训情况", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Peixun peixun) {
        return toAjax(peixunService.updateEntity(peixun));
    }

    /**
     * 删除培训情况
     */
    @PreAuthorize("@ss.hasPermi('cqcst:peixun:remove')")
    @Log(title = "培训情况", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(peixunService.deletePeixunByIds(ids));
    }

    /**
     * 审核培训情况
     */
    @PreAuthorize("@ss.hasPermi('cqcst:peixun:check')")
    @Log(title = "培训情况", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{id}/{checkFlag}")
    public AjaxResult check(@PathVariable Long id, @PathVariable Integer checkFlag) {
        return toAjax(peixunService.checkPeixunById(id, checkFlag));
    }

    /**
     * 批量审核培训情况
     */
    @PreAuthorize("@ss.hasPermi('cqcst:peixun:check')")
    @Log(title = "培训情况", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{checkFlag}")
    public AjaxResult checkBatch(@PathVariable Integer checkFlag, @RequestBody Long[] ids) {
        return toAjax(peixunService.checkPeixunByIds(ids, checkFlag));
    }

    /**
     * 导入培训
     */
    @PreAuthorize("@ss.hasPermi('cqcst:peixun:import')")
    @Log(title = "培训", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<PeixunTemplate> util = new ExcelUtil<>(PeixunTemplate.class);
        List<PeixunTemplate> peixunList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        var failureList = peixunService.importFormExcel(peixunList, operName, Peixun.class);

        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载培训模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:peixun:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<PeixunTemplate> util = new ExcelUtil<>(PeixunTemplate.class);
        util.importTemplateExcel(response, "培训数据");
    }
}
