package com.ruoyi.cqcst.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import java.util.Date;

/**
 * 专著对象 zhuanzhu
 *
 * @author ruoyi
 * @date 2026-03-08
 */
public class ZhuanzhuTemplate extends BaseImport
{
    /** 专著名称 */
    @Excel(name = "专著名称")
    private String mingcheng;

    /** 出版社 */
    @Excel(name = "出版社")
    private String chubanshe;

    /** ISBN */
    @Excel(name = "ISBN")
    private String isbn;

    /** 日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date riqi;

    /** 主编 */
    @Excel(name = "主编")
    private String zhubian;

    /** 副主编 */
    @Excel(name = "副主编")
    private String fuzhubian;

    /** 备注 */
    @Excel(name = "备注")
    private String beizhu;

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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Date getRiqi() {
        return riqi;
    }

    public void setRiqi(Date riqi) {
        this.riqi = riqi;
    }

    public String getZhubian() {
        return zhubian;
    }

    public void setZhubian(String zhubian) {
        this.zhubian = zhubian;
    }

    public String getFuzhubian() {
        return fuzhubian;
    }

    public void setFuzhubian(String fuzhubian) {
        this.fuzhubian = fuzhubian;
    }

    public String getBeizhu() {
        return beizhu;
    }

    public void setBeizhu(String beizhu) {
        this.beizhu = beizhu;
    }
}
