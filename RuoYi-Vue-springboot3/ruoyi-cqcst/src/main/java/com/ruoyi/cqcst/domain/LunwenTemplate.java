package com.ruoyi.cqcst.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;

import java.util.Date;

/**
 * 论文对象 lunwen
 *
 * @author ruoyi
 * @date 2026-03-11
 */
public class LunwenTemplate extends BaseImport {

    @Excel(name = "类型", needMerge = true)
    private String leixing;

    @Excel(name = "方向", needMerge = true)
    private String fangxiang;

    @Excel(name = "等级", needMerge = true)
    private String dengji;

    @Excel(name = "名称", needMerge = true)
    private String mingcheng;

    @Excel(name = "期刊", needMerge = true)
    private String qikan;

    @Excel(name = "期数", needMerge = true)
    private String qishu;

    @Excel(name = "刊号", needMerge = true)
    private String kanhao;

    @Excel(name = "检索号", needMerge = true)
    private String jiansuohao;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd", needMerge = true)
    private Date riqi;

    @Excel(name = "备注", needMerge = true)
    private String beizhu;

    public String getLeixing() {
        return leixing;
    }

    public void setLeixing(String leixing) {
        this.leixing = leixing;
    }

    public String getFangxiang() {
        return fangxiang;
    }

    public void setFangxiang(String fangxiang) {
        this.fangxiang = fangxiang;
    }

    public String getDengji() {
        return dengji;
    }

    public void setDengji(String dengji) {
        this.dengji = dengji;
    }

    public String getMingcheng() {
        return mingcheng;
    }

    public void setMingcheng(String mingcheng) {
        this.mingcheng = mingcheng;
    }

    public String getQikan() {
        return qikan;
    }

    public void setQikan(String qikan) {
        this.qikan = qikan;
    }

    public String getQishu() {
        return qishu;
    }

    public void setQishu(String qishu) {
        this.qishu = qishu;
    }

    public String getKanhao() {
        return kanhao;
    }

    public void setKanhao(String kanhao) {
        this.kanhao = kanhao;
    }

    public String getJiansuohao() {
        return jiansuohao;
    }

    public void setJiansuohao(String jiansuohao) {
        this.jiansuohao = jiansuohao;
    }

    public Date getRiqi() {
        return riqi;
    }

    public void setRiqi(Date riqi) {
        this.riqi = riqi;
    }

    public String getBeizhu() {
        return beizhu;
    }

    public void setBeizhu(String beizhu) {
        this.beizhu = beizhu;
    }
}
