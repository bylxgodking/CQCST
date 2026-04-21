package com.ruoyi.cqcst.controller;

import java.util.List;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.Keyan;
import com.ruoyi.cqcst.domain.KeyanTemplate;
import com.ruoyi.system.service.ISysDeptService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cqcst.service.IKeyanService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 科研项目Controller
 *
 * @author ruoyi
 * @date 2026-03-09
 */
@RestController
@RequestMapping("/cqcst/keyan")
public class KeyanController extends BaseController {
    @Autowired
    private IKeyanService keyanService;

    @Autowired
    ISysDeptService sysDeptService;

    /**
     * 查询科研项目列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:keyan:list')")
    @GetMapping("/list")
    public TableDataInfo list(Keyan keyan) {
        startPage();
        List<Keyan> list = keyanService.selectKeyanList(keyan);
        return getDataTable(list);
    }

    /**
     * 导出科研项目列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:keyan:export')")
    @Log(title = "科研项目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Keyan keyan) {
        List<Keyan> list = keyanService.selectKeyanList(keyan);
        list.forEach(item -> {
            item.setBelongList(JSON.parseArray(item.getBelongs(), InfoBelong.class));
        });
        ExcelUtil<Keyan> util = new ExcelUtil<Keyan>(Keyan.class);
        util.exportExcel(response, list, "科研项目数据");
    }

    /**
     * 获取科研项目详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:keyan:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(keyanService.selectKeyanById(id));
    }

    /**
     * 新增科研项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:keyan:add')")
    @Log(title = "科研项目", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Keyan keyan) {
        return toAjax(keyanService.insertEntity(keyan));
    }

    /**
     * 修改科研项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:keyan:edit')")
    @Log(title = "科研项目", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Keyan keyan) {
        return toAjax(keyanService.updateEntity(keyan));
    }

    /**
     * 删除科研项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:keyan:remove')")
    @Log(title = "科研项目", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(keyanService.deleteKeyanByIds(ids));
    }

    /**
     * 审核科研项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:keyan:check')")
    @Log(title = "科研项目", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{id}/{checkFlag}")
    public AjaxResult check(@PathVariable Long id, @PathVariable Integer checkFlag) {
        return toAjax(keyanService.checkKeyanById(id, checkFlag));
    }

    /**
     * 批量审核科研项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:keyan:check')")
    @Log(title = "科研项目", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{checkFlag}")
    public AjaxResult checkBatch(@PathVariable Integer checkFlag, @RequestBody Long[] ids) {
        return toAjax(keyanService.checkKeyanByIds(ids, checkFlag));
    }

    /**
     * 导入科研
     */
    @PreAuthorize("@ss.hasPermi('cqcst:keyan:import')")
    @Log(title = "科研", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<KeyanTemplate> util = new ExcelUtil<>(KeyanTemplate.class);
        List<KeyanTemplate> keyanList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        var failureList = keyanService.importFormExcel(keyanList, operName, Keyan.class);

        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载科研模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:keyan:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<KeyanTemplate> util = new ExcelUtil<>(KeyanTemplate.class);
        util.importTemplateExcel(response, "科研数据");
    }

    @GetMapping("/chart/level")
    @InfoBelongScope(tableName = "keyan")
    public AjaxResult level(Keyan keyan) {
        return AjaxResult.success(keyanService.countByLevel(keyan));
    }

    @GetMapping("/chart/status")
    @InfoBelongScope(tableName = "keyan")
    public AjaxResult status(Keyan keyan) {
        return AjaxResult.success(keyanService.countByStatus(keyan));
    }

    @GetMapping("/chart/dept")
    @InfoBelongScope(tableName = "keyan")
    public AjaxResult dept(Keyan keyan) {
        return AjaxResult.success(keyanService.countByDepartment(keyan));
    }

    @GetMapping("/chart/year")
    @InfoBelongScope(tableName = "keyan")
    public AjaxResult year(Keyan keyan) {
        return AjaxResult.success(keyanService.countByYear(keyan));
    }
}
