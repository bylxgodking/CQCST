package com.ruoyi.cqcst.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;


/**
 * 课程建设对象 kechengjianshe
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public class Kechengjianshe extends BaseBelongEentity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 项目级别 */
    @Excel(name = "项目级别",needMerge = true)
    private String jibie;

    /** 建设类型 */
    @Excel(name = "建设类型",needMerge = true)
    private String leixing;

    /** 项目名称 */
    @Excel(name = "项目名称",needMerge = true)
    private String mingcheng;

    /** 负责人 */
    @Excel(name = "负责人",needMerge = true)
    private String fuzeren;

    /** 立项时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "立项时间", width = 30, dateFormat = "yyyy-MM-dd",needMerge = true)
    private Date lixiangshij;

    /** 立项编号 */
    @Excel(name = "立项编号",needMerge = true)
    private String lixiangbianhao;

    /** 结题时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结题时间", width = 30, dateFormat = "yyyy-MM-dd",needMerge = true)
    private Date jietishijian;

    /** 结题编号 */
    @Excel(name = "结题编号",needMerge = true)
    private String jietibianhao;

    /** 当前状态 */
    @Excel(name = "当前状态",needMerge = true)
    private String zhuangtai;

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

    public void setJibie(String jibie) 
    {
        this.jibie = jibie;
    }

    public String getJibie() 
    {
        return jibie;
    }

    public void setLeixing(String leixing) 
    {
        this.leixing = leixing;
    }

    public String getLeixing() 
    {
        return leixing;
    }

    public void setMingcheng(String mingcheng) 
    {
        this.mingcheng = mingcheng;
    }

    public String getMingcheng() 
    {
        return mingcheng;
    }

    public void setFuzeren(String fuzeren) 
    {
        this.fuzeren = fuzeren;
    }

    public String getFuzeren() 
    {
        return fuzeren;
    }

    public void setLixiangshij(Date lixiangshij) 
    {
        this.lixiangshij = lixiangshij;
    }

    public Date getLixiangshij() 
    {
        return lixiangshij;
    }

    public void setLixiangbianhao(String lixiangbianhao) 
    {
        this.lixiangbianhao = lixiangbianhao;
    }

    public String getLixiangbianhao() 
    {
        return lixiangbianhao;
    }

    public void setJietishijian(Date jietishijian) 
    {
        this.jietishijian = jietishijian;
    }

    public Date getJietishijian() 
    {
        return jietishijian;
    }

    public void setJietibianhao(String jietibianhao) 
    {
        this.jietibianhao = jietibianhao;
    }

    public String getJietibianhao() 
    {
        return jietibianhao;
    }

    public void setZhuangtai(String zhuangtai) 
    {
        this.zhuangtai = zhuangtai;
    }

    public String getZhuangtai() 
    {
        return zhuangtai;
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
            .append("jibie", getJibie())
            .append("leixing", getLeixing())
            .append("mingcheng", getMingcheng())
            .append("fuzeren", getFuzeren())
            .append("lixiangshij", getLixiangshij())
            .append("lixiangbianhao", getLixiangbianhao())
            .append("jietishijian", getJietishijian())
            .append("jietibianhao", getJietibianhao())
            .append("zhuangtai", getZhuangtai())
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
