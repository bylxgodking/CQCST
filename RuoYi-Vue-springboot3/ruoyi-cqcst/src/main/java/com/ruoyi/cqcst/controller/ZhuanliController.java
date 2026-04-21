package com.ruoyi.cqcst.controller;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.utils.SecurityUtils;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.ZhuanliTemplate;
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
import com.ruoyi.cqcst.domain.Zhuanli;
import com.ruoyi.cqcst.service.IZhuanliService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 专利Controller
 *
 * @author ruoyi
 * @date 2026-03-15
 */
@RestController
@RequestMapping("/cqcst/zhuanli")
public class ZhuanliController extends BaseController {
    @Autowired
    private IZhuanliService zhuanliService;

    /**
     * 查询专利列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:list')")
    @GetMapping("/list")
    public TableDataInfo list(Zhuanli zhuanli) {
        startPage();
        List<Zhuanli> list = zhuanliService.selectZhuanliList(zhuanli);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:mylist')")
    @GetMapping("/mylist")
    public TableDataInfo mylist(Zhuanli zhuanli) {
        String username = SecurityUtils.getUsername();
        zhuanli.getParams().put("username", username);
        startPage();
        List<Zhuanli> list = zhuanliService.selectZhuanliList(zhuanli);
        return getDataTable(list);
    }

    /**
     * 导出专利列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:export')")
    @Log(title = "专利", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Zhuanli zhuanli) {
        List<Zhuanli> list = zhuanliService.selectZhuanliList(zhuanli);
        list.forEach(item -> {
            item.setBelongList(JSON.parseArray(item.getBelongs(), InfoBelong.class));
        });
        ExcelUtil<Zhuanli> util = new ExcelUtil<Zhuanli>(Zhuanli.class);
        util.exportExcel(response, list, "专利数据");
    }

    /**
     * 获取专利详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(zhuanliService.selectZhuanliById(id));
    }

    /**
     * 新增专利
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:add')")
    @Log(title = "专利", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Zhuanli zhuanli) {
        return toAjax(zhuanliService.insertEntity(zhuanli));
    }

    /**
     * 修改专利
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:edit')")
    @Log(title = "专利", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Zhuanli zhuanli) {
        return toAjax(zhuanliService.updateEntity(zhuanli));
    }

    /**
     * 删除专利
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:remove')")
    @Log(title = "专利", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(zhuanliService.deleteZhuanliByIds(ids));
    }

    /**
     * 审核专利
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:check')")
    @Log(title = "专利", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{id}/{checkFlag}")
    public AjaxResult check(@PathVariable Long id, @PathVariable Integer checkFlag) {
        return toAjax(zhuanliService.checkZhuanliById(id, checkFlag));
    }

    /**
     * 批量审核专利
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:check')")
    @Log(title = "专利", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{checkFlag}")
    public AjaxResult checkBatch(@PathVariable Integer checkFlag, @RequestBody Long[] ids) {
        return toAjax(zhuanliService.checkZhuanliByIds(ids, checkFlag));
    }


    /**
     * 导入专利
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:import')")
    @Log(title = "专利", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<ZhuanliTemplate> util = new ExcelUtil<>(ZhuanliTemplate.class);
        List<ZhuanliTemplate> zhuanliList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        var failureList = zhuanliService.importFormExcel(zhuanliList, operName,Zhuanli.class);

        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载专利模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanli:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<ZhuanliTemplate> util = new ExcelUtil<>(ZhuanliTemplate.class);
        util.importTemplateExcel(response, "专利数据");
    }

    /**
     * 按学院汇总
     */
    @PostMapping("/countByCollege")
    public AjaxResult countByCollege(@RequestBody Zhuanli zhuanli) {
        List<Map<String, Object>> map = zhuanliService.countByCollege(zhuanli);
        return AjaxResult.success(map);
    }

    /**
     * 按系部汇总
     */
    @PostMapping("/countByDept")
    public AjaxResult countByDept(@RequestBody Zhuanli zhuanli) {
        List<Map<String, Object>> map = zhuanliService.countByDept(zhuanli);
        return AjaxResult.success(map);
    }

    /**
     * 按类型汇总
     */
    @PostMapping("/countByType")
    public AjaxResult countByType(@RequestBody Zhuanli zhuanli) {
        List<Map<String, Object>> map = zhuanliService.countByType(zhuanli);
        return AjaxResult.success(map);
    }

    /**
     * 按年份汇总
     */
    @PostMapping("/countByYear")
    public AjaxResult countByYear(@RequestBody Zhuanli zhuanli) {
        List<Map<String, Object>> map = zhuanliService.countByYear(zhuanli);
        return AjaxResult.success(map);
    }
}
