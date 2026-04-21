package com.ruoyi.cqcst.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import java.util.Date;


public class JiaogaiTemplate extends BaseImport
{
    /** 项目级别 */
    @Excel(name = "项目级别",comboReadDict = true, dictType = "jibie")
    private String jibie;

    /** 项目来源 */
    @Excel(name = "项目来源")
    private String laiyuan;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String mingcheng;

    /** 负责人 */
    @Excel(name = "负责人")
    private String fuzeren;

    /** 立项时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "立项时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date lixiangshij;

    /** 立项编号 */
    @Excel(name = "立项编号")
    private String lixiangbianhao;

    /** 结题时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结题时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date jietishijian;

    /** 结题编号 */
    @Excel(name = "结题编号")
    private String jietibianhao;

    /** 当前状态 */
    @Excel(name = "当前状态",comboReadDict = true, dictType = "xmzt")
    private String zhuangtai;

    /** 备注 */
    @Excel(name = "备注")
    private String beizhu;

    /** 附件 */
    @Excel(name = "附件")
    private String fujian;

    public String getJibie() {
        return jibie;
    }

    public void setJibie(String jibie) {
        this.jibie = jibie;
    }

    public String getLaiyuan() {
        return laiyuan;
    }

    public void setLaiyuan(String laiyuan) {
        this.laiyuan = laiyuan;
    }

    public String getMingcheng() {
        return mingcheng;
    }

    public void setMingcheng(String mingcheng) {
        this.mingcheng = mingcheng;
    }

    public String getFuzeren() {
        return fuzeren;
    }

    public void setFuzeren(String fuzeren) {
        this.fuzeren = fuzeren;
    }

    public Date getLixiangshij() {
        return lixiangshij;
    }

    public void setLixiangshij(Date lixiangshij) {
        this.lixiangshij = lixiangshij;
    }

    public String getLixiangbianhao() {
        return lixiangbianhao;
    }

    public void setLixiangbianhao(String lixiangbianhao) {
        this.lixiangbianhao = lixiangbianhao;
    }

    public Date getJietishijian() {
        return jietishijian;
    }

    public void setJietishijian(Date jietishijian) {
        this.jietishijian = jietishijian;
    }

    public String getJietibianhao() {
        return jietibianhao;
    }

    public void setJietibianhao(String jietibianhao) {
        this.jietibianhao = jietibianhao;
    }

    public String getZhuangtai() {
        return zhuangtai;
    }

    public void setZhuangtai(String zhuangtai) {
        this.zhuangtai = zhuangtai;
    }

    public String getBeizhu() {
        return beizhu;
    }

    public void setBeizhu(String beizhu) {
        this.beizhu = beizhu;
    }

    public String getFujian() {
        return fujian;
    }

    public void setFujian(String fujian) {
        this.fujian = fujian;
    }
}
