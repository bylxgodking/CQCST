package com.ruoyi.common.annotation;
import java.lang.annotation.*;

/**
 * 教学成果专用 数据权限注解
 * 与原生 @DataScope 完全隔离
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface InfoBelongScope
{
    String tableName() default "";
}