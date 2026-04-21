package com.ruoyi.cqcst.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.cqcst.domain.Student;
import com.ruoyi.cqcst.domain.StudentDetail;
import com.ruoyi.cqcst.domain.UserVo;


/**
 * 学生Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-16
 */
public interface StudentMapper 
{
    /**
     * 查询学生
     * 
     * @param id 学生主键
     * @return 学生
     */
    public Student selectStudentById(Long id);
    public Student selectStudentByUserId(Long userId);

    public List<UserVo> selectStudentByNameOrUsername(String nameOrUsername);

    /**
     * 查询学生列表
     * 
     * @param student 学生
     * @return 学生集合
     */
    public List<StudentDetail> selectStudentList(StudentDetail student);

    /**
     * 新增学生
     * 
     * @param student 学生
     * @return 结果
     */
    public int insertStudent(Student student);

    /**
     * 修改学生
     * 
     * @param student 学生
     * @return 结果
     */
    public int updateStudent(Student student);

    /**
     * 删除学生
     * 
     * @param id 学生主键
     * @return 结果
     */
    public int deleteStudentById(Long id);

    /**
     * 批量删除学生
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteStudentByIds(Long[] ids);

    // 按系部分组统计（支持学院/系部/专业筛选）
    @DataScope(deptAlias = "sys_dept")
    List<Map<String, Object>> countByDepartment(StudentDetail studentDetail);

    // 按专业分组统计（支持学院/系部/专业筛选）
    @DataScope(deptAlias = "sys_dept")
    List<Map<String, Object>> countByMajor(StudentDetail studentDetail);

    // 按年级分组统计（班级前两位，饼图/柱状图共用）
    @DataScope(deptAlias = "sys_dept")
    List<Map<String, Object>> countByGrade(StudentDetail studentDetail);
}
