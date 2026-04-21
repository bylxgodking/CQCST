package com.ruoyi.cqcst.domain;

import com.ruoyi.common.annotation.Excel;
import lombok.Data;


@Data
public class InfoBelong {
    private String tablename;

    private Long userId;

    private Long infoId;

    @Excel(name = "位次", width = 10)
    private Integer sort;

    // 部门ID
    private Long deptId;

    @Excel(name = "学院", width = 25)
    private String college;

    @Excel(name = "部门/系部", width = 20)
    private String department;

    @Excel(name = "专业", width = 25)
    private String major;

    @Excel(name = "班级", width = 25)
    private String clazz;

    @Excel(name = "姓名", width = 15)
    private String name;

    @Excel(name = "学号/工号", width = 15)
    private String username;
}
