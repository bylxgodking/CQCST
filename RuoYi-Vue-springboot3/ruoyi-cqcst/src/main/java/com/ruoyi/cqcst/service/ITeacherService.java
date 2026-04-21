package com.ruoyi.cqcst.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Teacher;
import com.ruoyi.cqcst.domain.TeacherDetail;
import com.ruoyi.cqcst.domain.UserVo;

/**
 * 教师信息Service接口
 *
 * @author ruoyi
 * @date 2026-03-16
 */
public interface ITeacherService {
    public Teacher selectTeacherById(Long id);
    public Teacher selectTeacherByUserId(Long userId);

    /*
     * 根据name或usernae查询
     * */
    public List<UserVo> selectTeacherByNameOrUsername(String nameOrUsername );

    /**
     * 查询学生列表
     *
     * @param teacher 学生
     * @return 学生集合
     */
    public List<TeacherDetail> selectTeacherList(TeacherDetail teacher);

    /**
     * 新增学生
     *
     * @param teacher 学生
     * @return 结果
     */
    public int insertTeacher(Teacher teacher);

    /**
     * 修改学生
     *
     * @param teacher 学生
     * @return 结果
     */
    public int updateTeacher(Teacher teacher);

    /**
     * 批量删除学生
     *
     * @param ids 需要删除的学生主键集合
     * @return 结果
     */
    public int deleteTeacherByIds(Long[] ids);

    /**
     * 删除学生信息
     *
     * @param id 学生主键
     * @return 结果
     */
    public int deleteTeacherById(Long id);


    /**
     * 导入学生信息数据
     *
     * @param teacherList     数据列表
     * @param operName        操作用户
     * @return 导入失败的数据
     */
    public List<TeacherDetail> importTeacher(List<TeacherDetail> teacherList, String operName);

    // 职称统计
    List<Map<String, Object>> countByTitle(TeacherDetail teacher);
    // 学历统计
    List<Map<String, Object>> countByDegree(TeacherDetail teacher);
    // 双师型统计
    List<Map<String, Object>> countByIsEngineer(TeacherDetail teacher);
    // 入职年限
    List<Map<String, Object>> countByEntryYear(TeacherDetail teacher);
}
