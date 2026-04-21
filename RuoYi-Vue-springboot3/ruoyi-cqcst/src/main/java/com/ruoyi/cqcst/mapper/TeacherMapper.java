package com.ruoyi.cqcst.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.cqcst.domain.Teacher;
import com.ruoyi.cqcst.domain.TeacherDetail;
import com.ruoyi.cqcst.domain.UserVo;


/**
 * 教师信息Mapper接口
 *
 * @author ruoyi
 * @date 2026-03-16
 */
public interface TeacherMapper {
    /**
     * 查询教师
     *
     * @param id 教师主键
     * @return 教师
     */
    public Teacher selectTeacherById(Long id);

    /**
     * 根据用户id查询教师信息
     *
     * @param userId
     * @return
     */
    public Teacher selectTeacherByUserId(Long userId);

    /**
     * 根据姓名或用户名查询教师信息
     *
     * @param nameOrUsername
     * @return
     */
    public List<UserVo> selectTeacherByNameOrUsername(String nameOrUsername);

    /**
     * 查询教师列表
     *
     * @param teacher 教师
     * @return 教师集合
     */
    public List<TeacherDetail> selectTeacherList(TeacherDetail teacher);

    /**
     * 新增教师
     *
     * @param teacher 教师
     * @return 结果
     */
    public int insertTeacher(Teacher teacher);

    /**
     * 修改教师
     *
     * @param teacher 教师
     * @return 结果
     */
    public int updateTeacher(Teacher teacher);


    /**
     * 删除教师
     *
     * @param id 教师主键
     * @return 结果
     */
    public int deleteTeacherById(Long id);

    /**
     * 批量删除教师
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTeacherByIds(Long[] ids);

    // 按职称分组统计（支持college/department筛选）
    @DataScope(deptAlias = "sys_dept")
    List<Map<String, Object>> countByTitle(TeacherDetail teacher);

    // 按学历分组统计（支持college/department筛选）
    @DataScope(deptAlias = "sys_dept")
    List<Map<String, Object>> countByDegree(TeacherDetail teacher);

    // 按是否双师型分组统计（支持college/department筛选）
    @DataScope(deptAlias = "sys_dept")
    List<Map<String, Object>> countByIsEngineer(TeacherDetail teacher);

    // 按入职年限分组统计
    @DataScope(deptAlias = "sys_dept")
    List<Map<String, Object>> countByEntryYear(TeacherDetail teacher);
}
