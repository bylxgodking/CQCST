package com.ruoyi.cqcst.domain;

import com.ruoyi.common.annotation.Excel;

public class ZhuanliTemplate extends BaseImport{

    @Excel(name = "专利类型", comboReadDict = true, dictType = "zl")
    private String leixing;

    @Excel(name = "项目")
    private String xiangmu;

    @Excel(name = "编号")
    private String zhengshu;

    @Excel(name = "日期", dateFormat = "yyyy-MM-dd")
    private String riqi;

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

    public String getRiqi() {
        return riqi;
    }

    public void setRiqi(String riqi) {
        this.riqi = riqi;
    }

    public String getBeizhu() {
        return beizhu;
    }

    public void setBeizhu(String beizhu) {
        this.beizhu = beizhu;
    }
}
