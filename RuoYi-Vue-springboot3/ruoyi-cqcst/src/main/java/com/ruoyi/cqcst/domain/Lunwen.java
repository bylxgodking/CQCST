package com.ruoyi.cqcst.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;


/**
 * 论文对象 lunwen
 *
 * @author ruoyi
 * @date 2026-03-11
 */
public class Lunwen extends BaseBelongEentity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 类型 */
    @Excel(name = "类型",needMerge = true)
    private String leixing;

    /** 方向 */
    @Excel(name = "方向",needMerge = true)
    private String fangxiang;

    /** 等级 */
    @Excel(name = "等级",needMerge = true)
    private String dengji;

    /** 名称 */
    @Excel(name = "名称",needMerge = true)
    private String mingcheng;

    /** 期刊 */
    @Excel(name = "期刊",needMerge = true)
    private String qikan;

    /** 期数 */
    @Excel(name = "期数",needMerge = true)
    private String qishu;

    /** 刊号 */
    @Excel(name = "刊号",needMerge = true)
    private String kanhao;

    /** 检索号 */
    @Excel(name = "检索号",needMerge = true)
    private String jiansuohao;

    /** 日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd",needMerge = true)
    private Date riqi;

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

    public void setFangxiang(String fangxiang)
    {
        this.fangxiang = fangxiang;
    }

    public String getFangxiang()
    {
        return fangxiang;
    }

    public void setDengji(String dengji)
    {
        this.dengji = dengji;
    }

    public String getDengji()
    {
        return dengji;
    }

    public void setMingcheng(String mingcheng)
    {
        this.mingcheng = mingcheng;
    }

    public String getMingcheng()
    {
        return mingcheng;
    }

    public void setQikan(String qikan)
    {
        this.qikan = qikan;
    }

    public String getQikan()
    {
        return qikan;
    }

    public void setQishu(String qishu)
    {
        this.qishu = qishu;
    }

    public String getQishu()
    {
        return qishu;
    }

    public void setKanhao(String kanhao)
    {
        this.kanhao = kanhao;
    }

    public String getKanhao()
    {
        return kanhao;
    }

    public void setJiansuohao(String jiansuohao)
    {
        this.jiansuohao = jiansuohao;
    }

    public String getJiansuohao()
    {
        return jiansuohao;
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
            .append("fangxiang", getFangxiang())
            .append("dengji", getDengji())
            .append("mingcheng", getMingcheng())
            .append("qikan", getQikan())
            .append("qishu", getQishu())
            .append("kanhao", getKanhao())
            .append("jiansuohao", getJiansuohao())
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
