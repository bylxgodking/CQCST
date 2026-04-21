package com.ruoyi.cqcst.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Student;
import com.ruoyi.cqcst.domain.StudentDetail;
import com.ruoyi.cqcst.domain.UserVo;

/**
 * 学生Service接口
 * 
 * @author ruoyi
 * @date 2026-03-16
 */
public interface IStudentService 
{
    public Student selectStudentById(Long id);
    public Student selectStudentByUserId(Long userId);

    /*
     * 根据name或usernae查询
     * */
    public List<UserVo> selectStudentByNameOrUsername(String nameOrUsername );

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
     * 批量删除学生
     * 
     * @param ids 需要删除的学生主键集合
     * @return 结果
     */
    public int deleteStudentByIds(Long[] ids);

    /**
     * 删除学生信息
     * 
     * @param id 学生主键
     * @return 结果
     */
    public int deleteStudentById(Long id);


    /**
     * 导入学生信息数据
     *
     * @param studentList     数据列表
      * @param operName        操作用户
     * @return 导入失败的数据
     */
    public List<StudentDetail> importStudent(List<StudentDetail> studentList, String operName);

    // 按系部统计
    List<Map<String, Object>> countByDepartment(StudentDetail studentDetail);
    // 按专业统计
    List<Map<String, Object>> countByMajor(StudentDetail studentDetail);
    // 按年级统计
    List<Map<String, Object>> countByGrade(StudentDetail studentDetail);
}
