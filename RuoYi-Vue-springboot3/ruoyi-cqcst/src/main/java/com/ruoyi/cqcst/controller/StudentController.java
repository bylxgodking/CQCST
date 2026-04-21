package com.ruoyi.cqcst.controller;

import com.ruoyi.common.utils.SecurityUtils;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Student;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cqcst.domain.StudentDetail;
import com.ruoyi.cqcst.service.IStudentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 学生Controller
 *
 * @author ruoyi
 * @date 2026-03-16
 */
@RestController
@RequestMapping("/cqcst/student")
public class StudentController extends BaseController {
    @Autowired
    private IStudentService studentService;

    /**
     * 查询学生列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:student:list')")
    @GetMapping("/list")
    public TableDataInfo list(StudentDetail student) {
        startPage();
        List<StudentDetail> list = studentService.selectStudentList(student);
        return getDataTable(list);
    }

    /**
     * 导出学生列表
     */
    @PreAuthorize("@ss.hasPermi('cqcst:student:export')")
    @Log(title = "学生", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StudentDetail student) {
        List<StudentDetail> list = studentService.selectStudentList(student);
        ExcelUtil<StudentDetail> util = new ExcelUtil<StudentDetail>(StudentDetail.class);
        util.exportExcel(response, list, "学生数据");
    }

    /**
     * 获取学生详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:student:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(studentService.selectStudentById(id));
    }

    @PreAuthorize("@ss.hasPermi('cqcst:student:query')")
    @GetMapping(value = "/getInfoByUserId/{userId}")
    public AjaxResult getInfoByUserId(@PathVariable("userId") Long userId) {
        return success(studentService.selectStudentByUserId(userId));
    }

    /**
     * 获取教师信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('cqcst:student:query')")
    @GetMapping(value = "/getInfoByNameOrUsername/{username}")
    public AjaxResult getInfoByNameOrUsername(@PathVariable String username) {
        return success(studentService.selectStudentByNameOrUsername(username));
    }

    /**
     * 新增学生
     */
    @PreAuthorize("@ss.hasPermi('cqcst:student:add')")
    @Log(title = "学生", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Student student) {
        return toAjax(studentService.insertStudent(student));
    }

    /**
     * 修改学生
     */
    @PreAuthorize("@ss.hasPermi('cqcst:student:edit')")
    @Log(title = "学生", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Student student) {
        return toAjax(studentService.updateStudent(student));
    }

    /**
     * 删除学生
     */
    @PreAuthorize("@ss.hasPermi('cqcst:student:remove')")
    @Log(title = "学生", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(studentService.deleteStudentByIds(ids));
    }


    /**
     * 导入学生
     */
    @PreAuthorize("@ss.hasPermi('cqcst:student:import')")
    @Log(title = "学生", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<StudentDetail> util = new ExcelUtil<>(StudentDetail.class);
        List<StudentDetail> studentList = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        List<StudentDetail> failureList = studentService.importStudent(studentList, operName);
        if (failureList.isEmpty())
            return AjaxResult.success("导入成功");
        else
            return util.exportExcel(failureList, "失败数据");
    }

    /**
     * 下载学生模板
     */
    @PreAuthorize("@ss.hasPermi('cqcst:student:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<StudentDetail> util = new ExcelUtil<>(StudentDetail.class);
        util.importTemplateExcel(response, "学生数据");
    }

    /**
     * 按系部统计饼图数据
     */
    @GetMapping("/chart/department")
    public AjaxResult countByDepartment(StudentDetail studentDetail) {
        List<Map<String, Object>> data = studentService.countByDepartment(studentDetail);
        return AjaxResult.success(data);
    }

    /**
     * 按专业统计饼图数据
     */
    @GetMapping("/chart/major")
    public AjaxResult countByMajor(StudentDetail studentDetail) {
        List<Map<String, Object>> data = studentService.countByMajor(studentDetail);
        return AjaxResult.success(data);
    }

    /**
     * 按年级统计（饼图+柱状图共用）
     */
    @GetMapping("/chart/grade")
    public AjaxResult countByGrade(StudentDetail studentDetail) {
        List<Map<String, Object>> data = studentService.countByGrade(studentDetail);
        return AjaxResult.success(data);
    }
}
