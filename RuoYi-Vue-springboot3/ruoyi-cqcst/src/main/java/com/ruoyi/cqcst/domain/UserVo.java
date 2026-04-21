package com.ruoyi.cqcst.domain;

import lombok.Data;

@Data
public class UserVo {

    // 用户ID（关联 sys_user）
    private Long userId;

    // 用户名（登录账号）
    private String username;

    // 昵称/姓名
    private String name;

    // 部门ID
    private Long deptId;

    // 部门名称
    private String deptNames;

    // 班级
    private String clazz;
}
