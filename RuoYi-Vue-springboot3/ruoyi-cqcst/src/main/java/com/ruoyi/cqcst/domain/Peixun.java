package com.ruoyi.cqcst.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;


/**
 * 培训情况对象 peixun
 * 
 * @author ruoyi
 * @date 2026-03-14
 */
public class Peixun extends BaseBelongEentity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 培训类型 */
    @Excel(name = "培训类型",needMerge = true)
    private String leixing;

    /** 培训项目 */
    @Excel(name = "培训项目",needMerge = true)
    private String xiangmu;

    /** 证书编号 */
    @Excel(name = "证书编号",needMerge = true)
    private String zhengshu;

    /** 培训日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "培训日期", width = 30, dateFormat = "yyyy-MM-dd",needMerge = true)
    private Date riqi;

    /** 培训单位 */
    @Excel(name = "培训单位",needMerge = true)
    private String danwei;

    /** 备注 */
    @Excel(name = "备注",needMerge = true)
    private String beizhu;

    /** 附件 */
    @Excel(name = "附件",needMerge = true)
    private String fujian;

    /** $column.columnComment */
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

    public void setXiangmu(String xiangmu) 
    {
        this.xiangmu = xiangmu;
    }

    public String getXiangmu() 
    {
        return xiangmu;
    }

    public void setZhengshu(String zhengshu) 
    {
        this.zhengshu = zhengshu;
    }

    public String getZhengshu() 
    {
        return zhengshu;
    }

    public void setRiqi(Date riqi) 
    {
        this.riqi = riqi;
    }

    public Date getRiqi() 
    {
        return riqi;
    }

    public void setDanwei(String danwei) 
    {
        this.danwei = danwei;
    }

    public String getDanwei() 
    {
        return danwei;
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
            .append("xiangmu", getXiangmu())
            .append("zhengshu", getZhengshu())
            .append("riqi", getRiqi())
            .append("danwei", getDanwei())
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
