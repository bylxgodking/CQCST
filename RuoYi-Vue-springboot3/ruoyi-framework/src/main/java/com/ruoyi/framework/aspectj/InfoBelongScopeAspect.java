package com.ruoyi.framework.aspectj;

import java.util.ArrayList;
import java.util.List;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;

@Aspect
@Component
public class InfoBelongScopeAspect {
    // 固定归属表
    private static final String BELONG_TABLE = "info_belongs";

    // 数据权限类型
    public static final String DATA_SCOPE_ALL = "1";
    public static final String DATA_SCOPE_CUSTOM = "2";
    public static final String DATA_SCOPE_DEPT = "3";
    public static final String DATA_SCOPE_DEPT_AND_CHILD = "4";
    public static final String DATA_SCOPE_SELF = "5";

    // 独立参数key
    public static final String DATA_SCOPE_KEY = "infoBelongScope";

    // 拦截注解
    @Before("@annotation(controllerDataScope)")
    public void doBefore(JoinPoint point, InfoBelongScope controllerDataScope) throws Throwable {
        clearDataScope(point);
        handleDataScope(point, controllerDataScope);
    }

    protected void handleDataScope(JoinPoint point, InfoBelongScope scope) {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        if (loginUser == null) return;

        SysUser user = loginUser.getUser();
        if (user == null || user.isAdmin()) return;

        // 只需要业务表名
        String tableName = scope.tableName();

        // 拼接权限SQL
        dataScopeFilter(point, user, tableName);
    }

    private void dataScopeFilter(JoinPoint point, SysUser user, String tableName) {
        if (StringUtils.isBlank(tableName)) return;

        StringBuilder sql = new StringBuilder();
        List<String> handledTypes = new ArrayList<>();
        List<String> customRoleIds = new ArrayList<>();

        // 收集自定义权限角色
        for (SysRole role : user.getRoles()) {
            if (DATA_SCOPE_CUSTOM.equals(role.getDataScope())
                    && UserConstants.ROLE_NORMAL.equals(role.getStatus())) {
                customRoleIds.add(Convert.toStr(role.getRoleId()));
            }
        }

        for (SysRole role : user.getRoles()) {
            String ds = role.getDataScope();
            if (handledTypes.contains(ds) || UserConstants.ROLE_DISABLE.equals(role.getStatus())) continue;

            // 1. 全部数据
            if (DATA_SCOPE_ALL.equals(ds)) {
                sql.setLength(0);
                handledTypes.add(ds);
                break;
            }

            // 2. 自定义部门权限
            else if (DATA_SCOPE_CUSTOM.equals(ds)) {
                String roleInSql = String.join(",", customRoleIds);
                sql.append(String.format(" OR b.dept_id IN (SELECT dept_id FROM sys_role_dept WHERE role_id IN (%s))", roleInSql));
            }

            // 3. 本部门权限
            else if (DATA_SCOPE_DEPT.equals(ds)) {
                sql.append(String.format(" OR b.dept_id = %s", user.getDeptId()));
            }

            // 4. 部门及子部门权限
            else if (DATA_SCOPE_DEPT_AND_CHILD.equals(ds)) {
                sql.append(String.format(" OR b.dept_id IN (SELECT dept_id FROM sys_dept WHERE dept_id = %s OR find_in_set(%s, ancestors))",
                        user.getDeptId(), user.getDeptId()));
            }

            // 5. 仅本人 + 归属成员
            else if (DATA_SCOPE_SELF.equals(ds)) {
                sql.append(String.format(" OR %s.create_by = %s", tableName, user.getUserId()));
                sql.append(String.format(" OR b.user_id = %s", user.getUserId()));
            }

            handledTypes.add(ds);
        }

        // 放入参数
        if (StringUtils.isNotBlank(sql)) {
            Object arg0 = point.getArgs()[0];
            if (arg0 instanceof BaseEntity) {
                BaseEntity entity = (BaseEntity) arg0;
                entity.getParams().put(DATA_SCOPE_KEY, " AND (" + sql.substring(4) + ")");
            }
        }
    }

    // 清空
    private void clearDataScope(final JoinPoint point) {
        Object arg0 = point.getArgs()[0];
        if (arg0 instanceof BaseEntity) {
            BaseEntity entity = (BaseEntity) arg0;
            entity.getParams().put(DATA_SCOPE_KEY, "");
        }
    }
}