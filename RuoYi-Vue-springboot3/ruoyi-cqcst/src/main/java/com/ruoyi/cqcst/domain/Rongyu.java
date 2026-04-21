package com.ruoyi.cqcst.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;


/**
 * 师生荣誉对象 rongyu
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public class Rongyu extends BaseBelongEentity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 获奖类型 */
    @Excel(name = "获奖类型",needMerge = true)
    private String leixing;

    /** 获奖级别 */
    @Excel(name = "获奖级别",needMerge = true)
    private String jibie;

    /** 奖项名称 */
    @Excel(name = "奖项名称",needMerge = true)
    private String mingcheng;

    /** 颁奖单位 */
    @Excel(name = "颁奖单位",needMerge = true)
    private String chubanshe;

    /** 获奖日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "获奖日期", width = 30, dateFormat = "yyyy-MM-dd",needMerge = true)
    private Date riqi;

    /** 备注 */
    @Excel(name = "备注",needMerge = true)
    private String beizhu;

    /** 附件 */
    @Excel(name = "附件",needMerge = true)
    private String fujian;

    private String belongs;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setLeixing(String leixing) 
    {
        this.leixing = leixing;
    }

    public String getLeixing() 
    {
        return leixing;
    }

    public void setJibie(String jibie) 
    {
        this.jibie = jibie;
    }

    public String getJibie() 
    {
        return jibie;
    }

    public void setMingcheng(String mingcheng) 
    {
        this.mingcheng = mingcheng;
    }

    public String getMingcheng() 
    {
        return mingcheng;
    }

    public void setChubanshe(String chubanshe) 
    {
        this.chubanshe = chubanshe;
    }

    public String getChubanshe() 
    {
        return chubanshe;
    }

    public void setRiqi(Date riqi) 
    {
        this.riqi = riqi;
    }

    public Date getRiqi() 
    {
        return riqi;
    }

    public void setBeizhu(String beizhu) 
    {
        this.beizhu = beizhu;
    }

    public String getBeizhu() 
    {
        return beizhu;
    }

    public void setFujian(String fujian) 
    {
        this.fujian = fujian;
    }

    public String getFujian() 
    {
        return fujian;
    }

    public void setBelongs(String belongs) 
    {
        this.belongs = belongs;
    }

    public String getBelongs() 
    {
        return belongs;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("leixing", getLeixing())
            .append("jibie", getJibie())
            .append("mingcheng", getMingcheng())
            .append("chubanshe", getChubanshe())
            .append("riqi", getRiqi())
            .append("beizhu", getBeizhu())
            .append("fujian", getFujian())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("belongs", getBelongs())
            .toString();
    }
}
