package com.ruoyi.cqcst.service.impl;

import java.util.*;

import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.cqcst.domain.Teacher;
import com.ruoyi.cqcst.domain.UserVo;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cqcst.mapper.TeacherMapper;
import com.ruoyi.cqcst.domain.TeacherDetail;
import com.ruoyi.cqcst.service.ITeacherService;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.exception.ServiceException;

/**
 * 教师信息Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-16
 */
@Service
public class TeacherServiceImpl implements ITeacherService {
    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    private SysDeptMapper sysDeptMapper;

    @Autowired
    private ISysUserService userService;

    /**
     * 查询教师信息
     *
     * @param id 教师信息主键
     * @return 教师信息
     */
    @Override
    public Teacher selectTeacherById(Long id) {
        return teacherMapper.selectTeacherById(id);
    }

    @Override
    public Teacher selectTeacherByUserId(Long userId) {
        return teacherMapper.selectTeacherByUserId(userId);
    }

    @Override
    public List<UserVo> selectTeacherByNameOrUsername(String nameOrUsername) {
        return teacherMapper.selectTeacherByNameOrUsername(nameOrUsername);
    }

    /**
     * 查询教师信息列表
     *
     * @param teacherDetail 教师信息
     * @return 教师信息
     */
    @Override
    @DataScope(deptAlias = "sys_dept")
    public List<TeacherDetail> selectTeacherList(TeacherDetail teacherDetail) {
        return teacherMapper.selectTeacherList(teacherDetail);
    }

    /**
     * 新增教师信息
     *
     * @param teacher 教师信息
     * @return 结果
     */
    @Override
    public int insertTeacher(Teacher teacher) {
        teacher.setCreateTime(DateUtils.getNowDate());
        return teacherMapper.insertTeacher(teacher);
    }

    /**
     * 修改教师信息
     *
     * @param teacher 教师信息
     * @return 结果
     */
    @Override
    public int updateTeacher(Teacher teacher) {
        teacher.setUpdateTime(DateUtils.getNowDate());
        return teacherMapper.updateTeacher(teacher);
    }

    /**
     * 批量删除教师信息
     *
     * @param ids 需要删除的教师信息主键
     * @return 结果
     */
    @Override
    public int deleteTeacherByIds(Long[] ids) {
        return teacherMapper.deleteTeacherByIds(ids);
    }

    /**
     * 删除教师信息信息
     *
     * @param id 教师信息主键
     * @return 结果
     */
    @Override
    public int deleteTeacherById(Long id) {
        return teacherMapper.deleteTeacherById(id);
    }

    /**
     * 导入实现
     */
    @Override
    public List<TeacherDetail> importTeacher(List<TeacherDetail> teacherDetailList, String operName) {
        if (StringUtils.isNull(teacherDetailList) || teacherDetailList.size() == 0) {
            throw new ServiceException("导入教师信息数据不能为空！");
        }
        List<SysDept> sysDepts = sysDeptMapper.selectDeptList(new SysDept());
        HashSet<String> usernames = userService.getUserNames();
        List<TeacherDetail> failureList = new ArrayList<>();


        for (TeacherDetail teacherDetail : teacherDetailList) {
            try {
                // 校验系部
                SysDept dept = sysDepts.stream()
                        .filter(d -> d.getDeptName().trim().equals(teacherDetail.getDeptName().trim()))
                        .findFirst().orElse(null);
                if (dept == null) {
                    teacherDetail.setNote("系部信息不存在");
                    failureList.add(teacherDetail);
                    continue;
                }

                if (!usernames.contains(teacherDetail.getUserName())) {
                    SysUser user = new SysUser();
                    user.setPassword(SecurityUtils.encryptPassword("admin123"));
                    user.setUserName(teacherDetail.getUserName());
                    user.setNickName(teacherDetail.getNickName());
                    user.setPhonenumber(teacherDetail.getPhonenumber());
                    user.setSex(teacherDetail.getSex());
                    user.setDeptId(dept.getDeptId());
                    user.setStatus("0");
                    user.setCreateBy(operName);
                    user.setCreateTime(DateUtils.getNowDate());
                    user.setDelFlag("0");
                    user.setFlag("教师");
                    userService.insertUser(user);
                    userService.insertUserAuth(user.getUserId(), new Long[]{100L});

                    Teacher teacher = new Teacher();
                    BeanUtils.copyProperties(teacherDetail, teacher);
                    teacher.setUserId(user.getUserId());
                    this.insertTeacher(teacher);
                } else {
                    teacherDetail.setNote("重复导入");
                    failureList.add(teacherDetail);
                }
            } catch (Exception e) {
                teacherDetail.setNote(e.getMessage());
                failureList.add(teacherDetail);
            }
        }
        return failureList;
    }


    @Override
     public List<Map<String, Object>> countByTitle(TeacherDetail teacher) {
        return teacherMapper.countByTitle(teacher);
    }

    @Override
    public List<Map<String, Object>> countByDegree(TeacherDetail teacher) {
        return teacherMapper.countByDegree(teacher);
    }

    @Override
    public List<Map<String, Object>> countByIsEngineer(TeacherDetail teacher) {
        return teacherMapper.countByIsEngineer(teacher);
    }

    @Override
    public List<Map<String, Object>> countByEntryYear(TeacherDetail teacher) {
        return teacherMapper.countByEntryYear(teacher);
    }
}
