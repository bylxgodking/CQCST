package com.ruoyi.cqcst.controller;

import java.util.List;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.ZhuanzhuTemplate;
import com.ruoyi.cqcst.service.impl.ZhuanzhuServiceImpl;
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
import com.ruoyi.cqcst.domain.Zhuanzhu;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 专著Controller
 *
 * @author ruoyi
 * @date 2026-03-08
 */
@RestController
@RequestMapping("/cqcst/zhuanzhu")
public class ZhuanzhuController extends BaseController {
    @Autowired
    private ZhuanzhuServiceImpl zhuanzhuService;

    /**
     * 查询专著列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanzhu:list')")
    @GetMapping("/list")
    public TableDataInfo list(Zhuanzhu zhuanzhu) {
        startPage();
        List<Zhuanzhu> list = zhuanzhuService.selectZhuanzhuList(zhuanzhu);
        return getDataTable(list);
    }

    /**
     * 导出专著列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanzhu:export')")
    @Log(title = "专著", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Zhuanzhu zhuanzhu) {
        List<Zhuanzhu> list = zhuanzhuService.selectZhuanzhuList(zhuanzhu);
        list.forEach(item -> {
            item.setBelongList(JSON.parseArray(item.getBelongs(), InfoBelong.class));
        });
        ExcelUtil<Zhuanzhu> util = new ExcelUtil<Zhuanzhu>(Zhuanzhu.class);
        util.exportExcel(response, list, "专著数据");
    }

    /**
     * 获取专著详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanzhu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(zhuanzhuService.selectZhuanzhuById(id));
    }

    /**
     * 新增专著
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanzhu:add')")
    @Log(title = "专著", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Zhuanzhu zhuanzhu) {
        return toAjax(zhuanzhuService.insertEntity(zhuanzhu));
    }

    /**
     * 修改专著
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanzhu:edit')")
    @Log(title = "专著", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Zhuanzhu zhuanzhu) {
        return toAjax(zhuanzhuService.updateEntity(zhuanzhu));
    }

    /**
     * 删除专著
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanzhu:remove')")
    @Log(title = "专著", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(zhuanzhuService.deleteZhuanzhuByIds(ids));
    }

    /**
     * 审核专著
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanzhu:check')")
    @Log(title = "专著", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{id}/{checkFlag}")
    public AjaxResult check(@PathVariable Long id, @PathVariable Integer checkFlag) {
        return toAjax(zhuanzhuService.checkZhuanzhuById(id, checkFlag));
    }

    /**
     * 批量审核专著
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanzhu:check')")
    @Log(title = "专著", businessType = BusinessType.UPDATE)
    @PutMapping("/check/{checkFlag}")
    public AjaxResult checkBatch(@PathVariable Integer checkFlag, @RequestBody Long[] ids) {
        return toAjax(zhuanzhuService.checkZhuanzhuByIds(ids, checkFlag));
    }

    /**
     * 导入专利
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanzhu:import')")
    @Log(title = "专利", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<ZhuanzhuTemplate> util = new ExcelUtil<>(ZhuanzhuTemplate.class);
        List<ZhuanzhuTemplate> zhuanzhuList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        var failureList = zhuanzhuService.importFormExcel(zhuanzhuList, operName, Zhuanzhu.class);

        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载专利模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:zhuanzhu:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<ZhuanzhuTemplate> util = new ExcelUtil<>(ZhuanzhuTemplate.class);
        util.importTemplateExcel(response, "专利数据");
    }
}
