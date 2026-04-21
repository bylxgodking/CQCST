package com.ruoyi.cqcst.controller;

import com.ruoyi.common.utils.SecurityUtils;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Teacher;
import com.ruoyi.cqcst.domain.TeacherDetail;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cqcst.service.ITeacherService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 教师信息Controller
 *
 * @author ruoyi
 * @date 2026-03-16
 */
@RestController
@RequestMapping("/cqcst/teacher")
public class TeacherController extends BaseController {
    @Autowired
    private ITeacherService teacherService;

    /**
     * 查询教师信息列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:teacher:list')")
    @GetMapping("/list")
    public TableDataInfo list(TeacherDetail teacherDetail) {
        startPage();
        List<TeacherDetail> list = teacherService.selectTeacherList(teacherDetail);
        return getDataTable(list);
    }

    /**
     * 导出教师信息列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:teacher:export')")
    @Log(title = "教师信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TeacherDetail teacherDetail) {
        List<TeacherDetail> list = teacherService.selectTeacherList(teacherDetail);
        ExcelUtil<TeacherDetail> util = new ExcelUtil<TeacherDetail>(TeacherDetail.class);
        util.exportExcel(response, list, "教师信息数据");
    }

    /**
     * 获取教师信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:teacher:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(teacherService.selectTeacherById(id));
    }

    @PreAuthorize("@ss.hasPermi('cqcst:teacher:query')")
    @GetMapping(value = "/getInfoByUserId/{userId}")
    public AjaxResult getInfoByUserId(@PathVariable("userId") Long userId) {
        return success(teacherService.selectTeacherByUserId(userId));
    }

    /**
     * 获取教师信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:teacher:query')")
    @GetMapping(value = "/getInfoByNameOrUsername/{username}")
    public AjaxResult getInfoByNameOrUsername(@PathVariable String username) {
        return success(teacherService.selectTeacherByNameOrUsername(username));
    }

    /**
     * 新增教师信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:teacher:add')")
    @Log(title = "教师信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Teacher teacher) {
        return toAjax(teacherService.insertTeacher(teacher));
    }

    /**
     * 修改教师信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:teacher:edit')")
    @Log(title = "教师信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Teacher teacher) {
        return toAjax(teacherService.updateTeacher(teacher));
    }

    /**
     * 删除教师信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:teacher:remove')")
    @Log(title = "教师信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(teacherService.deleteTeacherByIds(ids));
    }


    /**
     * 导入教师信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:teacher:import')")
    @Log(title = "教师信息", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, HttpServletResponse response) throws Exception {
        ExcelUtil<TeacherDetail> util = new ExcelUtil<>(TeacherDetail.class);
        List<TeacherDetail> teacherDetailList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        List<TeacherDetail> failureList = teacherService.importTeacher(teacherDetailList, operName);
//        teacherService.syncTeacherToSysUser();
        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载教师信息模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:teacher:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<TeacherDetail> util = new ExcelUtil<>(TeacherDetail.class);
        util.importTemplateExcel(response, "教师信息数据");
    }


    /**
     * 按职称统计饼图数据
     */
    @GetMapping("/chart/title")
    public AjaxResult countByTitle(TeacherDetail teacherDetail) {
//        if(deptId == null)
//            deptId = getDeptId();
        List<Map<String, Object>> data = teacherService.countByTitle(teacherDetail);
        return AjaxResult.success(data);
    }

    /**
     * 按学历统计饼图数据
     */
    @GetMapping("/chart/degree")
    public AjaxResult countByDegree(TeacherDetail teacherDetail) {
        List<Map<String, Object>> data = teacherService.countByDegree(teacherDetail);
        return AjaxResult.success(data);
    }

    /**
     * 按双师型统计饼图数据
     */
    @GetMapping("/chart/engineer")
    public AjaxResult countByIsEngineer(TeacherDetail teacherDetail) {
        List<Map<String, Object>> data = teacherService.countByIsEngineer(teacherDetail);
        return AjaxResult.success(data);
    }

    @GetMapping("/chart/entryYear")
    public AjaxResult countByEntryYear(TeacherDetail teacherDetail) {
        List<Map<String, Object>> data = teacherService.countByEntryYear(teacherDetail);
        return AjaxResult.success(data);
    }
}
