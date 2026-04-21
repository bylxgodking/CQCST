package com.ruoyi.cqcst.controller;

import java.util.List;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.JiaocaiTemplate;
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
import com.ruoyi.cqcst.domain.Jiaocai;
import com.ruoyi.cqcst.service.IJiaocaiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 教材Controller
 *
 * @author ruoyi
 * @date 2026-03-09
 */
@RestController
@RequestMapping("/cqcst/jiaocai")
public class JiaocaiController extends BaseController {
    @Autowired
    private IJiaocaiService jiaocaiService;

    /**
     * 查询教材列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaocai:list')")
    @GetMapping("/list")
    public TableDataInfo list(Jiaocai jiaocai) {
        startPage();
        List<Jiaocai> list = jiaocaiService.selectJiaocaiList(jiaocai);
        return getDataTable(list);
    }

    /**
     * 导出教材列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaocai:export')")
    @Log(title = "教材", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Jiaocai jiaocai) {
        List<Jiaocai> list = jiaocaiService.selectJiaocaiList(jiaocai);
        list.forEach(item -> {
            item.setBelongList(JSON.parseArray(item.getBelongs(), InfoBelong.class));
        });
        ExcelUtil<Jiaocai> util = new ExcelUtil<Jiaocai>(Jiaocai.class);
        util.exportExcel(response, list, "教材数据");
    }

    /**
     * 获取教材详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaocai:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(jiaocaiService.selectJiaocaiById(id));
    }

    /**
     * 新增教材
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaocai:add')")
    @Log(title = "教材", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Jiaocai jiaocai) {
        return toAjax(jiaocaiService.insertEntity(jiaocai));
    }

    /**
     * 修改教材
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaocai:edit')")
    @Log(title = "教材", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Jiaocai jiaocai) {
        return toAjax(jiaocaiService.updateEntity(jiaocai));
    }

    /**
     * 删除教材
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaocai:remove')")
    @Log(title = "教材", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(jiaocaiService.deleteJiaocaiByIds(ids));
    }

    /**
     * 审核教材
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaocai:check')")
    @Log(title = "教材", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{id}/{checkFlag}")
    public AjaxResult check(@PathVariable Long id, @PathVariable Integer checkFlag) {
        return toAjax(jiaocaiService.checkJiaocaiById(id, checkFlag));
    }

    /**
     * 批量审核教材
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaocai:check')")
    @Log(title = "教材", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{checkFlag}")
    public AjaxResult checkBatch(@PathVariable Integer checkFlag, @RequestBody Long[] ids) {
        return toAjax(jiaocaiService.checkJiaocaiByIds(ids, checkFlag));
    }

    /**
     * 导入教材
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaocai:import')")
    @Log(title = "教材", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<JiaocaiTemplate> util = new ExcelUtil<>(JiaocaiTemplate.class);
        List<JiaocaiTemplate> jiaocaiList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        var failureList = jiaocaiService.importFormExcel(jiaocaiList, operName, Jiaocai.class);

        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载教材模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:jiaocai:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<JiaocaiTemplate> util = new ExcelUtil<>(JiaocaiTemplate.class);
        util.importTemplateExcel(response, "教材数据");
    }
}
