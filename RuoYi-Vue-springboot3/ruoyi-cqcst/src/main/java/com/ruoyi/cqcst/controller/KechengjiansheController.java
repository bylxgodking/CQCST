package com.ruoyi.cqcst.controller;

import java.util.List;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.KechengjiansheTemplate;
import com.ruoyi.cqcst.domain.Kechengjianshe;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cqcst.service.IKechengjiansheService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 课程建设Controller
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
@RestController
@RequestMapping("/cqcst/kechengjianshe")
public class KechengjiansheController extends BaseController
{
    @Autowired
    private IKechengjiansheService kechengjiansheService;

    /**
     * 查询课程建设列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:kechengjianshe:list')")
    @GetMapping("/list")
    public TableDataInfo list(Kechengjianshe kechengjianshe)
    {
        startPage();
        List<Kechengjianshe> list = kechengjiansheService.selectKechengjiansheList(kechengjianshe);
        return getDataTable(list);
    }

    /**
     * 导出课程建设列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:kechengjianshe:export')")
    @Log(title = "课程建设", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Kechengjianshe kechengjianshe)
    {
        List<Kechengjianshe> list = kechengjiansheService.selectKechengjiansheList(kechengjianshe);
        list.forEach(item -> {
            item.setBelongList(JSON.parseArray(item.getBelongs(), InfoBelong.class));
        });
        ExcelUtil<Kechengjianshe> util = new ExcelUtil<Kechengjianshe>(Kechengjianshe.class);
        util.exportExcel(response, list, "课程建设数据");
    }

    /**
     * 获取课程建设详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:kechengjianshe:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(kechengjiansheService.selectKechengjiansheById(id));
    }

    /**
     * 新增课程建设
     */
    @PreAuthorize("@ss.hasPermi('cqcst:kechengjianshe:add')")
    @Log(title = "课程建设", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Kechengjianshe kechengjianshe)
    {
        return toAjax(kechengjiansheService.insertEntity(kechengjianshe));
    }

    /**
     * 修改课程建设
     */
    @PreAuthorize("@ss.hasPermi('cqcst:kechengjianshe:edit')")
    @Log(title = "课程建设", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Kechengjianshe kechengjianshe)
    {
        return toAjax(kechengjiansheService.updateEntity(kechengjianshe));
    }

    /**
     * 删除课程建设
     */
    @PreAuthorize("@ss.hasPermi('cqcst:kechengjianshe:remove')")
    @Log(title = "课程建设", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(kechengjiansheService.deleteKechengjiansheByIds(ids));
    }

    /**
     * 审核课程建设
     */
    @PreAuthorize("@ss.hasPermi('cqcst:kechengjianshe:check')")
    @Log(title = "课程建设", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{id}/{checkFlag}")
    public AjaxResult check(@PathVariable Long id, @PathVariable Integer checkFlag) {
        return toAjax(kechengjiansheService.checkKechengjiansheById(id, checkFlag));
    }

    /**
     * 批量审核课程建设
     */
    @PreAuthorize("@ss.hasPermi('cqcst:kechengjianshe:check')")
    @Log(title = "课程建设", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{checkFlag}")
    public AjaxResult checkBatch(@PathVariable Integer checkFlag, @RequestBody Long[] ids) {
        return toAjax(kechengjiansheService.checkKechengjiansheByIds(ids, checkFlag));
    }

    /**
     * 导入课程建设
     */
    @PreAuthorize("@ss.hasPermi('cqcst:kechengjianshe:import')")
    @Log(title = "课程建设", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<KechengjiansheTemplate> util = new ExcelUtil<>(KechengjiansheTemplate.class);
        List<KechengjiansheTemplate> kechengjiansheList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        var failureList = kechengjiansheService.importFormExcel(kechengjiansheList, operName, Kechengjianshe.class);

        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载课程建设模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:kechengjianshe:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<KechengjiansheTemplate> util = new ExcelUtil<>(KechengjiansheTemplate.class);
        util.importTemplateExcel(response, "课程建设数据");
    }

    @GetMapping("/chart/jibie")
    @InfoBelongScope(tableName = "kechengjianshe")
    public AjaxResult countByJibie(Kechengjianshe kechengjianshe) {
        return AjaxResult.success(kechengjiansheService.countByJibie(kechengjianshe));
    }

    @GetMapping("/chart/leixing")
    @InfoBelongScope(tableName = "kechengjianshe")
    public AjaxResult countByLeixing(Kechengjianshe kechengjianshe) {
        return AjaxResult.success(kechengjiansheService.countByLeixing(kechengjianshe));
    }

    @GetMapping("/chart/zhuangtai")
    @InfoBelongScope(tableName = "kechengjianshe")
    public AjaxResult countByZhuangtai(Kechengjianshe kechengjianshe) {
        return AjaxResult.success(kechengjiansheService.countByZhuangtai(kechengjianshe));
    }

    @GetMapping("/chart/year")
    @InfoBelongScope(tableName = "kechengjianshe")
    public AjaxResult countByYear(Kechengjianshe kechengjianshe) {
        return AjaxResult.success(kechengjiansheService.countByYear(kechengjianshe));
    }
}
