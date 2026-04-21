package com.ruoyi.cqcst.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;


import java.util.Date;

/**
 * 师生荣誉对象 rongyu
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public class RongyuTemplate extends BaseImport
{
    /** 获奖类型 */
    @Excel(name = "获奖类型",comboReadDict = true,dictType = "huojiangleixing")
    private String leixing;

    /** 获奖级别 */
    @Excel(name = "获奖级别",comboReadDict = true,dictType = "jibie")
    private String jibie;

    /** 奖项名称 */
    @Excel(name = "奖项名称")
    private String mingcheng;

    /** 颁奖单位 */
    @Excel(name = "颁奖单位")
    private String chubanshe;

    /** 获奖日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "获奖日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date riqi;

    /** 备注 */
    @Excel(name = "备注")
    private String beizhu;

    public String getLeixing() {
        return leixing;
    }

    public void setLeixing(String leixing) {
        this.leixing = leixing;
    }

    public String getJibie() {
        return jibie;
    }

    public void setJibie(String jibie) {
        this.jibie = jibie;
    }

    public String getMingcheng() {
        return mingcheng;
    }

    public void setMingcheng(String mingcheng) {
        this.mingcheng = mingcheng;
    }

    public String getChubanshe() {
        return chubanshe;
    }

    public void setChubanshe(String chubanshe) {
        this.chubanshe = chubanshe;
    }

    public Date getRiqi() {
        return riqi;
    }

    public void setRiqi(Date riqi) {
        this.riqi = riqi;
    }

    public String getBeizhu() {
        return beizhu;
    }

    public void setBeizhu(String beizhu) {
        this.beizhu = beizhu;
    }
}
