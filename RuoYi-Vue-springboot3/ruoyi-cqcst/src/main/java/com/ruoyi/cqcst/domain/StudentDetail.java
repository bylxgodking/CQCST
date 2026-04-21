package com.ruoyi.cqcst.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.StringUtils;
import lombok.*;


/**
 * 学生对象 student
 *
 * @author ruoyi
 * @date 2026-03-16
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDetail extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Long userId;
    private Long deptId;

    @Setter(AccessLevel.NONE)
//    @Excel(name = "部门全称", type = Excel.Type.EXPORT)
    private String deptNames;
    public void setDeptNames(String deptNames) {
        this.deptNames = deptNames;
        if (StringUtils.isNotEmpty(deptNames)) {
            String[] datas = deptNames.split(",");
            if (datas.length > 1)
                this.collegeName = datas[1];
        }
    }

    @Excel(name = "学院", type = Excel.Type.EXPORT)
    private String collegeName;

    @Excel(name = "专业")
    private String deptName;

    @Excel(name = "班级")
    private String clazz;

    @Excel(name = "用户名")
    private String userName;

    @Excel(name = "姓名")
    private String nickName;

    @Excel(name = "身份证号")
    private String idCard;

    @Excel(name = "QQ")
    private String qq;

    @Excel(name = "手机号码")
    private String phonenumber;

    @Excel(name = "性别", readConverterExp = "0=男,1=女,2=未知")
    private String sex;

    @Excel(name = "备注")
    private String note;
}
