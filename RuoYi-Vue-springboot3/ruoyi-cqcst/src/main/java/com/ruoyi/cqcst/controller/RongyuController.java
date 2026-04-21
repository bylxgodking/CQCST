package com.ruoyi.cqcst.controller;

import java.util.List;
import java.util.Map;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.RongyuTemplate;
import com.ruoyi.cqcst.mapper.RongyuMapper;
import com.ruoyi.cqcst.service.impl.RongyuServiceImpl;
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
import com.ruoyi.cqcst.domain.Rongyu;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 师生荣誉Controller
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
@RestController
@RequestMapping("/cqcst/rongyu")
public class RongyuController extends BaseController
{
    @Autowired
    private RongyuServiceImpl rongyuService;

    @Autowired
    private RongyuMapper rongyuMapper;

    /**
     * 查询师生荣誉列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:rongyu:list')")
    @InfoBelongScope(tableName = "rongyu")
    @GetMapping("/list")
    public TableDataInfo list(Rongyu rongyu)
    {
        startPage();
        List<Rongyu> list = rongyuService.selectRongyuList(rongyu);
        return getDataTable(list);
    }

    /**
     * 导出师生荣誉列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:rongyu:export')")
    @Log(title = "师生荣誉", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Rongyu rongyu)
    {
        List<Rongyu> list = rongyuService.selectRongyuList(rongyu);
        list.forEach(item -> {
            item.setBelongList(JSON.parseArray(item.getBelongs(), InfoBelong.class));
        });
        ExcelUtil<Rongyu> util = new ExcelUtil<Rongyu>(Rongyu.class);
        util.exportExcel(response, list, "师生荣誉数据");
    }

    /**
     * 获取师生荣誉详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:rongyu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(rongyuService.selectRongyuById(id));
    }

    /**
     * 新增师生荣誉
     */
    @PreAuthorize("@ss.hasPermi('cqcst:rongyu:add')")
    @Log(title = "师生荣誉", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Rongyu rongyu)
    {
        return toAjax(rongyuService.insertEntity(rongyu));
    }

    /**
     * 修改师生荣誉
     */
    @PreAuthorize("@ss.hasPermi('cqcst:rongyu:edit')")
    @Log(title = "师生荣誉", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Rongyu rongyu)
    {
        return toAjax(rongyuService.updateEntity(rongyu));
    }

    /**
     * 删除师生荣誉
     */
    @PreAuthorize("@ss.hasPermi('cqcst:rongyu:remove')")
    @Log(title = "师生荣誉", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(rongyuService.deleteRongyuByIds(ids));
    }

    /**
     * 审核师生荣誉
     */
    @PreAuthorize("@ss.hasPermi('cqcst:rongyu:check')")
    @Log(title = "师生荣誉", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{id}/{checkFlag}")
    public AjaxResult check(@PathVariable Long id, @PathVariable Integer checkFlag) {
        return toAjax(rongyuService.checkRongyuById(id, checkFlag));
    }

    /**
     * 批量审核师生荣誉
     */
    @PreAuthorize("@ss.hasPermi('cqcst:rongyu:check')")
    @Log(title = "师生荣誉", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{checkFlag}")
    public AjaxResult checkBatch(@PathVariable Integer checkFlag, @RequestBody Long[] ids) {
        return toAjax(rongyuService.checkRongyuByIds(ids, checkFlag));
    }

    /**
     * 导入专利
     */
    @PreAuthorize("@ss.hasPermi('cqcst:rongyu:import')")
    @Log(title = "师生荣誉", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<RongyuTemplate> util = new ExcelUtil<>(RongyuTemplate.class);
        List<RongyuTemplate> rongyuList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        var failureList = rongyuService.importFormExcel(rongyuList,  operName,Rongyu.class);

        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载专利模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:rongyu:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<RongyuTemplate> util = new ExcelUtil<>(RongyuTemplate.class);
        util.importTemplateExcel(response, "师生荣誉数据");
    }


    /**
     * 按荣誉类型统计
     */
    @GetMapping("/chart/leixing")
    @InfoBelongScope(tableName = "rongyu")
    public AjaxResult countByLeixing(Rongyu rongyu) {
        List<Map<String, Object>> list = rongyuMapper.countByLeixing(rongyu);
        return AjaxResult.success(list);
    }

    /**
     * 按荣誉级别统计
     */
    @GetMapping("/chart/jibie")
    @InfoBelongScope(tableName = "rongyu")
    public AjaxResult countByJibie(Rongyu rongyu) {
        List<Map<String, Object>> list = rongyuMapper.countByJibie(rongyu);
        return AjaxResult.success(list);
    }

    /**
     * 按归属系部统计
     */
    @GetMapping("/chart/department")
    @InfoBelongScope(tableName = "rongyu")
    public AjaxResult countByDepartment(Rongyu rongyu) {
        List<Map<String, Object>> list = rongyuMapper.countByDepartment(rongyu);
        return AjaxResult.success(list);
    }

    /**
     * 按获得月份统计
     */
    @GetMapping("/chart/year")
    @InfoBelongScope(tableName = "rongyu")
    public AjaxResult countByMonth(Rongyu rongyu) {
        List<Map<String, Object>> list = rongyuMapper.countByYear(rongyu);
        return AjaxResult.success(list);
    }
}
