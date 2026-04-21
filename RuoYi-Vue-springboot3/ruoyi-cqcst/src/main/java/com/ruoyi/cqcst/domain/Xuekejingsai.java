package com.ruoyi.cqcst.domain;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.poi.ss.usermodel.IndexedColors;

/**
 * 学科竞赛对象 xuekejingsai
 * 
 * @author ruoyi
 * @date 2026-03-12
 */
public class Xuekejingsai extends BaseEntity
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

    /** 竞赛名称 */
    @Excel(name = "竞赛名称",needMerge = true)
    private String jingsaimingcheng;

    /** 奖项名称 */
    @Excel(name = "奖项名称",needMerge = true)
    private String jiangxiangmingcheng;

    /** 颁奖单位 */
    @Excel(name = "颁奖单位",needMerge = true)
    private String banjiangdanwei;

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

    /** $column.columnComment */
    private String belongsTech;

    /** $column.columnComment */
    private String belongsStu;

    @Excel(name = "参赛学生", type = Excel.Type.EXPORT,headerBackgroundColor = IndexedColors.BLUE_GREY)
    private List<InfoBelong> belongListStu;

    @Excel(name = "指导教师", type = Excel.Type.EXPORT,headerBackgroundColor = IndexedColors.LIGHT_ORANGE)
    private List<InfoBelong> belongListTech;

    public Long getId() {
        return id;
    }

    public String getLeixing() {
        return leixing;
    }

    public String getJibie() {
        return jibie;
    }

    public String getJingsaimingcheng() {
        return jingsaimingcheng;
    }

    public String getJiangxiangmingcheng() {
        return jiangxiangmingcheng;
    }

    public String getBanjiangdanwei() {
        return banjiangdanwei;
    }

    public Date getRiqi() {
        return riqi;
    }

    public String getBeizhu() {
        return beizhu;
    }

    public String getFujian() {
        return fujian;
    }

    public String getBelongsTech() {
        return belongsTech;
    }

    public String getBelongsStu() {
        return belongsStu;
    }

    public List<InfoBelong> getBelongListStu() {
        return belongListStu;
    }

    public List<InfoBelong> getBelongListTech() {
        return belongListTech;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setLeixing(String leixing) {
        this.leixing = leixing;
    }

    public void setJibie(String jibie) {
        this.jibie = jibie;
    }

    public void setJingsaimingcheng(String jingsaimingcheng) {
        this.jingsaimingcheng = jingsaimingcheng;
    }

    public void setJiangxiangmingcheng(String jiangxiangmingcheng) {
        this.jiangxiangmingcheng = jiangxiangmingcheng;
    }

    public void setBanjiangdanwei(String banjiangdanwei) {
        this.banjiangdanwei = banjiangdanwei;
    }

    public void setRiqi(Date riqi) {
        this.riqi = riqi;
    }

    public void setBeizhu(String beizhu) {
        this.beizhu = beizhu;
    }

    public void setFujian(String fujian) {
        this.fujian = fujian;
    }

    public void setBelongsTech(String belongsTech) {
        this.belongsTech = belongsTech;
    }

    public void setBelongsStu(String belongsStu) {
        this.belongsStu = belongsStu;
    }

    public void setBelongListStu(List<InfoBelong> belongListStu) {
        this.belongListStu = belongListStu;
    }

    public void setBelongListTech(List<InfoBelong> belongListTech) {
        this.belongListTech = belongListTech;
    }
}
