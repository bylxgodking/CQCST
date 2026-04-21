package com.ruoyi.cqcst.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;

/**
 * 专著对象 zhuanzhu
 * 
 * @author ruoyi
 * @date 2026-03-08
 */
public class Zhuanzhu extends BaseBelongEentity
{
    private static final long serialVersionUID = 1L;


    private Long id;

    /** 专著名称 */
    @Excel(name = "专著名称",needMerge = true)
    private String mingcheng;

    /** 出版社 */
    @Excel(name = "出版社", needMerge = true)
    private String chubanshe;

    /** ISBN */
    @Excel(name = "ISBN", needMerge = true)
    private String isbn;

    /** 日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd", needMerge = true)
    private Date riqi;

    /** 主编 */
    @Excel(name = "主编", needMerge = true)
    private String zhubian;

    /** 副主编 */
    @Excel(name = "副主编", needMerge = true)
    private String fuzhubian;

    /** 备注 */
    @Excel(name = "备注", needMerge = true)
    private String beizhu;

    /** 附件 */
    @Excel(name = "附件", needMerge = true)
    private String fujian;

    /** 成果归属 */
    private String belongs;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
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

    public void setIsbn(String isbn) 
    {
        this.isbn = isbn;
    }

    public String getIsbn() 
    {
        return isbn;
    }

    public void setRiqi(Date riqi) 
    {
        this.riqi = riqi;
    }

    public Date getRiqi() 
    {
        return riqi;
    }

    public void setZhubian(String zhubian) 
    {
        this.zhubian = zhubian;
    }

    public String getZhubian() 
    {
        return zhubian;
    }

    public void setFuzhubian(String fuzhubian) 
    {
        this.fuzhubian = fuzhubian;
    }

    public String getFuzhubian() 
    {
        return fuzhubian;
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
            .append("mingcheng", getMingcheng())
            .append("chubanshe", getChubanshe())
            .append("isbn", getIsbn())
            .append("riqi", getRiqi())
            .append("zhubian", getZhubian())
            .append("fuzhubian", getFuzhubian())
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
