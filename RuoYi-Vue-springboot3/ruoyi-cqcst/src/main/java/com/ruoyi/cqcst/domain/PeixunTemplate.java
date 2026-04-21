package com.ruoyi.cqcst.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;

import java.util.Date;

/**
 * 培训情况对象 peixun
 *
 * @author ruoyi
 * @date 2026-03-14
 */
public class PeixunTemplate extends BaseImport {
    /**
     * 培训类型
     */
    @Excel(name = "培训类型", comboReadDict = true, combo = {"教师", "学生"})
    private String leixing;

    /**
     * 培训项目
     */
    @Excel(name = "培训项目")
    private String xiangmu;

    /**
     * 证书编号
     */
    @Excel(name = "证书编号")
    private String zhengshu;

    /**
     * 培训日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "培训日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date riqi;

    /**
     * 培训单位
     */
    @Excel(name = "培训单位")
    private String danwei;

    /**
     * 备注
     */
    @Excel(name = "备注")
    private String beizhu;

    public String getLeixing() {
        return leixing;
    }

    public void setLeixing(String leixing) {
        this.leixing = leixing;
    }

    public String getXiangmu() {
        return xiangmu;
    }

    public void setXiangmu(String xiangmu) {
        this.xiangmu = xiangmu;
    }

    public String getZhengshu() {
        return zhengshu;
    }

    public void setZhengshu(String zhengshu) {
        this.zhengshu = zhengshu;
    }

    public Date getRiqi() {
        return riqi;
    }

    public void setRiqi(Date riqi) {
        this.riqi = riqi;
    }

    public String getDanwei() {
        return danwei;
    }

    public void setDanwei(String danwei) {
        this.danwei = danwei;
    }

    public String getBeizhu() {
        return beizhu;
    }

    public void setBeizhu(String beizhu) {
        this.beizhu = beizhu;
    }
}
