package com.ruoyi.cqcst.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 教师信息对象 teacher
 *
 * @author ruoyi
 * @date 2026-03-16
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeacherDetail extends BaseEntity {
    private static final long serialVersionUID = 1L;


    private Long id;
    private Long userId;
    private Long deptId;

    @Excel(name = "部门名称")
    private String deptName;

    @Excel(name = "部门全称", type = Excel.Type.EXPORT)
    private String deptNames;

    @Excel(name = "用户名")
    private String userName;

    @Excel(name = "姓名")
    private String nickName;

    @Excel(name = "手机号码")
    private String phonenumber;

    @Excel(name = "性别")
    private String sex;

    @Excel(name = "头像")
    private String avatar;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "生日", width = 30, dateFormat = "yyyy-MM-dd")
    private Date birthday;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入职时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date entrytime;

    @Excel(name = "最高学历")
    private String degree;

    @Excel(name = "职称")
    private String title;

    @Excel(name = "工程师")
    private Integer isEngineer;

    @Excel(name = "备注", type = Excel.Type.EXPORT)
    private String note;
}
