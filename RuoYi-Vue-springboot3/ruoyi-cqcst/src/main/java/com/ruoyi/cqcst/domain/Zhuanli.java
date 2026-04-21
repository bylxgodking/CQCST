package com.ruoyi.cqcst.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;


/**
 * 专利对象 zhuanli
 *
 * @author ruoyi
 * @date 2026-03-15
 */
public class Zhuanli extends BaseBelongEentity {
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    private Long id;

    /**
     * 专利类型
     */
    @Excel(name = "专利类型", needMerge = true,comboReadDict = true,dictType = "zl")
    private String leixing;

    /**
     * 项目
     */
    @Excel(name = "项目", needMerge = true)
    private String xiangmu;

    /**
     * 编号
     */
    @Excel(name = "编号", needMerge = true)
    private String zhengshu;

    /**
     * 日期
     */
    @Excel(name = "日期", needMerge = true, dateFormat = "yyyy-MM-dd")
    private String riqi;

    /**
     * 备注
     */
    @Excel(name = "备注", needMerge = true)
    private String beizhu;

    /**
     * 附件
     */
    @Excel(name = "附件", needMerge = true)
    private String fujian;

    /**
     * 成果归属
     */
    @Excel(name = "成果归属", needMerge = true, type = Excel.Type.IMPORT)
    private String belongs;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setLeixing(String leixing) {
        this.leixing = leixing;
    }

    public String getLeixing() {
        return leixing;
    }

    public void setXiangmu(String xiangmu) {
        this.xiangmu = xiangmu;
    }

    public String getXiangmu() {
        return xiangmu;
    }

    public void setZhengshu(String zhengshu) {
        this.zhengshu = zhengshu;
    }

    public String getZhengshu() {
        return zhengshu;
    }

    public void setRiqi(String riqi) {
        this.riqi = riqi;
    }

    public String getRiqi() {
        return riqi;
    }

    public void setBeizhu(String beizhu) {
        this.beizhu = beizhu;
    }

    public String getBeizhu() {
        return beizhu;
    }

    public void setFujian(String fujian) {
        this.fujian = fujian;
    }

    public String getFujian() {
        return fujian;
    }

    public void setBelongs(String belongs) {
        this.belongs = belongs;
    }

    public String getBelongs() {
        return belongs;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("leixing", getLeixing())
                .append("xiangmu", getXiangmu())
                .append("zhengshu", getZhengshu())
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
