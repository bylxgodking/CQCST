package com.ruoyi.cqcst.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.cqcst.domain.*;
import com.ruoyi.cqcst.domain.Student;
import com.ruoyi.cqcst.domain.StudentDetail;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cqcst.mapper.StudentMapper;
import com.ruoyi.cqcst.service.IStudentService;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.exception.ServiceException;


/**
 * 学生Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-16
 */
@Service
public class StudentServiceImpl implements IStudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private SysDeptMapper sysDeptMapper;


    @Autowired
    private ISysUserService userService;

    /**
     * 查询学生
     *
     * @param id 学生主键
     * @return 学生
     */
    @Override
    public Student selectStudentById(Long id) {
        return studentMapper.selectStudentById(id);
    }

    @Override
    public Student selectStudentByUserId(Long userId) {
        return studentMapper.selectStudentByUserId(userId);
    }

    @Override
    public List<UserVo> selectStudentByNameOrUsername(String nameOrUsername) {
        return studentMapper.selectStudentByNameOrUsername(nameOrUsername);
    }

    /**
     * 查询学生列表
     *
     * @param student 学生
     * @return 学生
     */
    @Override
    @DataScope(deptAlias = "sys_dept")
    public List<StudentDetail> selectStudentList(StudentDetail student) {
        return studentMapper.selectStudentList(student);
    }

    /**
     * 新增学生
     *
     * @param student 学生
     * @return 结果
     */
    @Override
    public int insertStudent(Student student) {
        student.setCreateTime(DateUtils.getNowDate());
        return studentMapper.insertStudent(student);
    }

    /**
     * 修改学生
     *
     * @param student 学生
     * @return 结果
     */
    @Override
    public int updateStudent(Student student) {
        student.setUpdateTime(DateUtils.getNowDate());
        return studentMapper.updateStudent(student);
    }

    /**
     * 批量删除学生
     *
     * @param ids 需要删除的学生主键
     * @return 结果
     */
    @Override
    public int deleteStudentByIds(Long[] ids) {
        return studentMapper.deleteStudentByIds(ids);
    }

    /**
     * 删除学生信息
     *
     * @param id 学生主键
     * @return 结果
     */
    @Override
    public int deleteStudentById(Long id) {
        return studentMapper.deleteStudentById(id);
    }

    /**
     * 导入实现
     */
    @Override
    public List<StudentDetail> importStudent(List<StudentDetail> studentList, String operName) {
        if (StringUtils.isNull(studentList) || studentList.isEmpty()) {
            throw new ServiceException("导入教师信息数据不能为空！");
        }
        List<SysDept> sysDepts = sysDeptMapper.selectDeptList(new SysDept());
        HashSet<String> usernames = userService.getUserNames();
        List<StudentDetail> failureList = new ArrayList<>();


        for (StudentDetail studentDetail : studentList) {
            try {
                // 校验系部
                SysDept dept = sysDepts.stream()
                        .filter(d -> d.getDeptName().trim().equals(studentDetail.getDeptName().trim()))
                        .findFirst().orElse(null);
                if (dept == null) {
                    studentDetail.setNote("系部信息不存在");
                    failureList.add(studentDetail);
                    continue;
                }

                if (!usernames.contains(studentDetail.getUserName())) {
                    SysUser user = new SysUser();
                    user.setPassword(SecurityUtils.encryptPassword("admin123"));
                    user.setUserName(studentDetail.getUserName());
                    user.setNickName(studentDetail.getNickName());
                    user.setPhonenumber(studentDetail.getPhonenumber());
                    user.setSex(studentDetail.getSex());
                    user.setDeptId(dept.getDeptId());
                    user.setStatus("0");
                    user.setCreateBy(operName);
                    user.setCreateTime(DateUtils.getNowDate());
                    user.setDelFlag("0");
                    user.setFlag("学生");
                    userService.insertUser(user);
                    userService.insertUserAuth(user.getUserId(), new Long[]{101L});

                    Student student = new Student();
                    BeanUtils.copyProperties(studentDetail, student);
                    student.setUserId(user.getUserId());
                    this.insertStudent(student);
                } else {
                    studentDetail.setNote("重复导入");
                    failureList.add(studentDetail);
                }
            } catch (Exception e) {
                studentDetail.setNote(e.getMessage());
                failureList.add(studentDetail);
            }
        }
        return failureList;
    }


    @Override
    public List<Map<String, Object>> countByDepartment(StudentDetail studentDetail) {
        return studentMapper.countByDepartment(studentDetail);
    }

    @Override
    public List<Map<String, Object>> countByMajor(StudentDetail studentDetail) {
        return studentMapper.countByMajor(studentDetail);
    }

    @Override
    public List<Map<String, Object>> countByGrade(StudentDetail studentDetail) {
        return studentMapper.countByGrade(studentDetail);
    }
}
