package com.ruoyi.cqcst.controller;

import java.util.List;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.LunwenTemplate;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cqcst.domain.Lunwen;
import com.ruoyi.cqcst.service.ILunwenService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 论文Controller
 *
 * @author ruoyi
 * @date 2026-03-11
 */
@RestController
@RequestMapping("/cqcst/lunwen")
public class LunwenController extends BaseController {
    @Autowired
    private ILunwenService lunwenService;

    /**
     * 查询论文列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:lunwen:list')")
    @InfoBelongScope(tableName = "lunwen")
    @GetMapping("/list")
    public TableDataInfo list(Lunwen lunwen) {
        startPage();
        List<Lunwen> list = lunwenService.selectLunwenList(lunwen);
        return getDataTable(list);
    }

    /**
     * 导出论文列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:lunwen:export')")
    @Log(title = "论文", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Lunwen lunwen) {
        List<Lunwen> list = lunwenService.selectLunwenList(lunwen);
        list.forEach(item -> {
            item.setBelongList(JSON.parseArray(item.getBelongs(), InfoBelong.class));
        });
        ExcelUtil<Lunwen> util = new ExcelUtil<Lunwen>(Lunwen.class);
        util.exportExcel(response, list, "论文数据");
    }

    /**
     * 获取论文详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:lunwen:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(lunwenService.selectLunwenById(id));
    }

    /**
     * 新增论文
     */
    @PreAuthorize("@ss.hasPermi('cqcst:lunwen:add')")
    @Log(title = "论文", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Lunwen lunwen) {
        return toAjax(lunwenService.insertEntity(lunwen));
    }

    /**
     * 修改论文
     */
    @PreAuthorize("@ss.hasPermi('cqcst:lunwen:edit')")
    @Log(title = "论文", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Lunwen lunwen) {
        return toAjax(lunwenService.updateEntity(lunwen));
    }

    /**
     * 删除论文
     */
    @PreAuthorize("@ss.hasPermi('cqcst:lunwen:remove')")
    @Log(title = "论文", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(lunwenService.deleteLunwenByIds(ids));
    }

    /**
     * 审核论文
     */
    @PreAuthorize("@ss.hasPermi('cqcst:lunwen:check')")
    @Log(title = "论文", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{id}/{checkFlag}")
    public AjaxResult check(@PathVariable Long id, @PathVariable Integer checkFlag) {
        return toAjax(lunwenService.checkLunwenById(id, checkFlag));
    }

    /**
     * 批量审核论文
     */
    @PreAuthorize("@ss.hasPermi('cqcst:lunwen:check')")
    @Log(title = "论文", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{checkFlag}")
    public AjaxResult checkBatch(@PathVariable Integer checkFlag, @RequestBody Long[] ids) {
        return toAjax(lunwenService.checkLunwenByIds(ids, checkFlag));
    }

    /**
     * 导入论文
     */
    @PreAuthorize("@ss.hasPermi('cqcst:lunwen:import')")
    @Log(title = "论文", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<LunwenTemplate> util = new ExcelUtil<>(LunwenTemplate.class);
        List<LunwenTemplate> lunwenList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        var failureList = lunwenService.importFormExcel(lunwenList, operName, Lunwen.class);

        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载论文模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:lunwen:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<LunwenTemplate> util = new ExcelUtil<>(LunwenTemplate.class);
        util.importTemplateExcel(response, "论文数据");
    }


    // 论文方向
    @GetMapping("/chart/fangxiang")
    @InfoBelongScope(tableName = "lunwen")
    public AjaxResult fangxiang(Lunwen lunwen) {
        return AjaxResult.success(lunwenService.countByFangxiang(lunwen));
    }

    // 论文等级
    @GetMapping("/chart/dengji")
    @InfoBelongScope(tableName = "lunwen")
    public AjaxResult dengji(Lunwen lunwen) {
        return AjaxResult.success(lunwenService.countByDengji(lunwen));
    }

    // 归属系部
    @GetMapping("/chart/department")
    @InfoBelongScope(tableName = "lunwen")
    public AjaxResult department(Lunwen lunwen) {
        return AjaxResult.success(lunwenService.countByDepartment(lunwen));
    }

    // 发表月份
    @GetMapping("/chart/month")
    @InfoBelongScope(tableName = "lunwen")
    public AjaxResult month(Lunwen lunwen) {
        return AjaxResult.success(lunwenService.countByMonth(lunwen));
    }

    // 个人成果统计
    @GetMapping("/chart/user")
    @InfoBelongScope(tableName = "lunwen")
    public AjaxResult user(Lunwen lunwen) {
        return AjaxResult.success(lunwenService.countByUser(lunwen));
    }
}
