package com.ruoyi.cqcst.controller;

import java.util.List;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.JiaogaiTemplate;
import com.ruoyi.cqcst.domain.Jiaogai;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.cqcst.service.IJiaogaiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 教改项目Controller
 *
 * @author ruoyi
 * @date 2026-03-09
 */
@RestController
@RequestMapping("/cqcst/jiaogai")
public class JiaogaiController extends BaseController {
    @Autowired
    private IJiaogaiService jiaogaiService;

    /**
     * 查询教改项目列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaogai:list')")
    @GetMapping("/list")
    public TableDataInfo list(Jiaogai jiaogai) {
        startPage();
        List<Jiaogai> list = jiaogaiService.selectJiaogaiList(jiaogai);
        return getDataTable(list);
    }

    /**
     * 导出教改项目列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaogai:export')")
    @Log(title = "教改项目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Jiaogai jiaogai) {
        List<Jiaogai> list = jiaogaiService.selectJiaogaiList(jiaogai);
        list.forEach(item -> {
            item.setBelongList(JSON.parseArray(item.getBelongs(), InfoBelong.class));
        });
        ExcelUtil<Jiaogai> util = new ExcelUtil<Jiaogai>(Jiaogai.class);
        util.exportExcel(response, list, "教改项目数据");
    }

    /**
     * 获取教改项目详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaogai:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(jiaogaiService.selectJiaogaiById(id));
    }

    /**
     * 新增教改项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaogai:add')")
    @Log(title = "教改项目", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Jiaogai jiaogai) {
        return toAjax(jiaogaiService.insertEntity(jiaogai));
    }

    /**
     * 修改教改项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaogai:edit')")
    @Log(title = "教改项目", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Jiaogai jiaogai) {
        return toAjax(jiaogaiService.updateEntity(jiaogai));
    }

    /**
     * 删除教改项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaogai:remove')")
    @Log(title = "教改项目", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(jiaogaiService.deleteJiaogaiByIds(ids));
    }

    /**
     * 审核教改项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaogai:check')")
    @Log(title = "教改项目", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{id}/{checkFlag}")
    public AjaxResult check(@PathVariable Long id, @PathVariable Integer checkFlag) {
        return toAjax(jiaogaiService.checkJiaogaiById(id, checkFlag));
    }

    /**
     * 批量审核教改项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaogai:check')")
    @Log(title = "教改项目", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{checkFlag}")
    public AjaxResult checkBatch(@PathVariable Integer checkFlag, @RequestBody Long[] ids) {
        return toAjax(jiaogaiService.checkJiaogaiByIds(ids, checkFlag));
    }

    /**
     * 导入教改项目
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaogai:import')")
    @Log(title = "教改项目", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<JiaogaiTemplate> util = new ExcelUtil<>(JiaogaiTemplate.class);
        List<JiaogaiTemplate> jiaogaiList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        var failureList = jiaogaiService.importFormExcel(jiaogaiList, operName, Jiaogai.class);
        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载教改项目模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaogai:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<JiaogaiTemplate> util = new ExcelUtil<>(JiaogaiTemplate.class);
        util.importTemplateExcel(response, "教改项目数据");
    }

    // 级别饼图
    @GetMapping("/chart/jibie")
    @InfoBelongScope(tableName = "jiaogai")
    public AjaxResult countByJibie(Jiaogai jiaogai) {
        return AjaxResult.success(jiaogaiService.countByJibie(jiaogai));
    }

    // 状态饼图
    @GetMapping("/chart/zhuangtai")
    @InfoBelongScope(tableName = "jiaogai")
    public AjaxResult countByZhuangtai(Jiaogai jiaogai) {
        return AjaxResult.success(jiaogaiService.countByZhuangtai(jiaogai));
    }

    // 系部饼图
    @GetMapping("/chart/dept")
    @InfoBelongScope(tableName = "jiaogai")
    public AjaxResult countByDepartment(Jiaogai jiaogai) {
        return AjaxResult.success(jiaogaiService.countByDepartment(jiaogai));
    }

    // 立项时间柱状图
    @GetMapping("/chart/lixiangTime")
    @InfoBelongScope(tableName = "jiaogai")
    public AjaxResult countByLixiangTime(Jiaogai jiaogai) {
        return AjaxResult.success(jiaogaiService.countByLixiangTime(jiaogai));
    }
}
