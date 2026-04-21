package com.ruoyi.cqcst.controller;

import java.util.List;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.XuekejingsaiTemplate;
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
import com.ruoyi.cqcst.domain.Xuekejingsai;
import com.ruoyi.cqcst.service.IXuekejingsaiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 学科竞赛Controller
 * 
 * @author ruoyi
 * @date 2026-03-12
 */
@RestController
@RequestMapping("/cqcst/xuekejingsai")
public class XuekejingsaiController extends BaseController
{
    @Autowired
    private IXuekejingsaiService xuekejingsaiService;

    /**
     * 查询学科竞赛列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:xuekejingsai:list')")
    @GetMapping("/list")
    public TableDataInfo list(Xuekejingsai xuekejingsai)
    {
        startPage();
        List<Xuekejingsai> list = xuekejingsaiService.selectXuekejingsaiList(xuekejingsai);
        return getDataTable(list);
    }

    /**
     * 导出学科竞赛列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:xuekejingsai:export')")
    @Log(title = "学科竞赛", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Xuekejingsai xuekejingsai)
    {
        List<Xuekejingsai> list = xuekejingsaiService.selectXuekejingsaiList(xuekejingsai);
        list.forEach(item -> {
            item.setBelongListStu(JSON.parseArray(item.getBelongsStu(), InfoBelong.class));
            item.setBelongListTech(JSON.parseArray(item.getBelongsTech(), InfoBelong.class));
        });
        ExcelUtil<Xuekejingsai> util = new ExcelUtil<Xuekejingsai>(Xuekejingsai.class);
        util.exportExcel(response, list, "学科竞赛数据");
    }

    /**
     * 获取学科竞赛详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:xuekejingsai:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(xuekejingsaiService.selectXuekejingsaiById(id));
    }

    /**
     * 新增学科竞赛
     */
    @PreAuthorize("@ss.hasPermi('cqcst:xuekejingsai:add')")
    @Log(title = "学科竞赛", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Xuekejingsai xuekejingsai)
    {
        return toAjax(xuekejingsaiService.insertEntity(xuekejingsai));
    }

    /**
     * 修改学科竞赛
     */
    @PreAuthorize("@ss.hasPermi('cqcst:xuekejingsai:edit')")
    @Log(title = "学科竞赛", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Xuekejingsai xuekejingsai)
    {
        return toAjax(xuekejingsaiService.updateEntity(xuekejingsai));
    }

    /**
     * 删除学科竞赛
     */
    @PreAuthorize("@ss.hasPermi('cqcst:xuekejingsai:remove')")
    @Log(title = "学科竞赛", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(xuekejingsaiService.deleteXuekejingsaiByIds(ids));
    }

    /**
     * 审核学科竞赛
     */
    @PreAuthorize("@ss.hasPermi('cqcst:xuekejingsai:check')")
    @Log(title = "学科竞赛", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{id}/{checkFlag}")
    public AjaxResult check(@PathVariable Long id, @PathVariable Integer checkFlag) {
        return toAjax(xuekejingsaiService.checkXuekejingsaiById(id, checkFlag));
    }

    /**
     * 批量审核学科竞赛
     */
    @PreAuthorize("@ss.hasPermi('cqcst:xuekejingsai:check')")
    @Log(title = "学科竞赛", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{checkFlag}")
    public AjaxResult checkBatch(@PathVariable Integer checkFlag, @RequestBody Long[] ids) {
        return toAjax(xuekejingsaiService.checkXuekejingsaiByIds(ids, checkFlag));
    }

    /**
     * 导入学科竞赛
     */
    @PreAuthorize("@ss.hasPermi('cqcst:xuekejingsai:import')")
    @Log(title = "学科竞赛", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<XuekejingsaiTemplate> util = new ExcelUtil<>(XuekejingsaiTemplate.class);
        List<XuekejingsaiTemplate> xuekejingsaiList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        var failureList = xuekejingsaiService.importFormExcel(xuekejingsaiList, updateSupport, operName);

        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载学科竞赛模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:xuekejingsai:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<XuekejingsaiTemplate> util = new ExcelUtil<>(XuekejingsaiTemplate.class);
        util.importTemplateExcel(response, "学科竞赛数据");
    }
}
