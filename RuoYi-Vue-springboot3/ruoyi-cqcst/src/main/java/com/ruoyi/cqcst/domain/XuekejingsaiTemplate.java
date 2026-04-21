package com.ruoyi.cqcst.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;

import java.util.Date;

/**
 * 学科竞赛对象 xuekejingsai
 * 
 * @author ruoyi
 * @date 2026-03-12
 */
public class XuekejingsaiTemplate
{
    /** 获奖类型 */
    @Excel(name = "获奖类型",comboReadDict = true, combo = "xkjslx")
    private String leixing;

    /** 获奖级别 */
    @Excel(name = "获奖级别",comboReadDict = true,combo = "jibie")
    private String jibie;

    /** 竞赛名称 */
    @Excel(name = "竞赛名称")
    private String jingsaimingcheng;

    /** 奖项名称 */
    @Excel(name = "奖项名称",comboReadDict = true,combo = "jxmc")
    private String jiangxiangmingcheng;

    /** 颁奖单位 */
    @Excel(name = "颁奖单位")
    private String banjiangdanwei;

    /** 获奖日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "获奖日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date riqi;

    /** 备注 */
    @Excel(name = "备注")
    private String beizhu;

    @Excel(name = "参赛学生位次1")
    private String stu1;

    @Excel(name = "参赛学生位次2")
    private String stu2;

    @Excel(name = "参赛学生位次3")
    private String stu3;

    @Excel(name = "参赛学生位次4")
    private String stu4;

    @Excel(name = "参赛学生位次5")
    private String stu5;

    @Excel(name = "参赛学生位次6")
    private String stu6;

    @Excel(name = "指导教师位次1")
    private String tech1;

    @Excel(name = "指导教师位次2")
    private String tech2;

    @Excel(name = "指导教师位次3")
    private String tech3;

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

    public String getJingsaimingcheng() {
        return jingsaimingcheng;
    }

    public void setJingsaimingcheng(String jingsaimingcheng) {
        this.jingsaimingcheng = jingsaimingcheng;
    }

    public String getJiangxiangmingcheng() {
        return jiangxiangmingcheng;
    }

    public void setJiangxiangmingcheng(String jiangxiangmingcheng) {
        this.jiangxiangmingcheng = jiangxiangmingcheng;
    }

    public String getBanjiangdanwei() {
        return banjiangdanwei;
    }

    public void setBanjiangdanwei(String banjiangdanwei) {
        this.banjiangdanwei = banjiangdanwei;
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

    public String getStu1() {
        return stu1;
    }

    public void setStu1(String stu1) {
        this.stu1 = stu1;
    }

    public String getStu2() {
        return stu2;
    }

    public void setStu2(String stu2) {
        this.stu2 = stu2;
    }

    public String getStu3() {
        return stu3;
    }

    public void setStu3(String stu3) {
        this.stu3 = stu3;
    }

    public String getStu4() {
        return stu4;
    }

    public void setStu4(String stu4) {
        this.stu4 = stu4;
    }

    public String getStu5() {
        return stu5;
    }

    public void setStu5(String stu5) {
        this.stu5 = stu5;
    }

    public String getStu6() {
        return stu6;
    }

    public void setStu6(String stu6) {
        this.stu6 = stu6;
    }

    public String getTech1() {
        return tech1;
    }

    public void setTech1(String tech1) {
        this.tech1 = tech1;
    }

    public String getTech2() {
        return tech2;
    }

    public void setTech2(String tech2) {
        this.tech2 = tech2;
    }

    public String getTech3() {
        return tech3;
    }

    public void setTech3(String tech3) {
        this.tech3 = tech3;
    }
}
