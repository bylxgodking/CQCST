package com.ruoyi.cqcst.domain;

import com.ruoyi.common.annotation.Excel;
import org.apache.poi.ss.usermodel.IndexedColors;

/**
 * @author:zms
 * @create:2026-03 19-下午8:12
 * @description:
 */
public class BaseImport {
    @Excel(name = "成果归属人位次1",headerBackgroundColor = IndexedColors.BROWN)
    private String belong1;

    @Excel(name = "成果归属人位次2",headerBackgroundColor = IndexedColors.BROWN)
    private String belong2;

    @Excel(name = "成果归属人位次3",headerBackgroundColor = IndexedColors.BROWN)
    private String belong3;

    @Excel(name = "成果归属人位次4",headerBackgroundColor = IndexedColors.BROWN)
    private String belong4;

    @Excel(name = "成果归属人位次5",headerBackgroundColor = IndexedColors.BROWN)
    private String belong5;

    @Excel(name = "成果归属人位次6",headerBackgroundColor = IndexedColors.BROWN)
    private String belong6;

    public String getBelong1() {
        return belong1;
    }

    public void setBelong1(String belong1) {
        this.belong1 = belong1;
    }

    public String getBelong2() {
        return belong2;
    }

    public void setBelong2(String belong2) {
        this.belong2 = belong2;
    }

    public String getBelong3() {
        return belong3;
    }

    public void setBelong3(String belong3) {
        this.belong3 = belong3;
    }

    public String getBelong4() {
        return belong4;
    }

    public void setBelong4(String belong4) {
        this.belong4 = belong4;
    }

    public String getBelong5() {
        return belong5;
    }

    public void setBelong5(String belong5) {
        this.belong5 = belong5;
    }

    public String getBelong6() {
        return belong6;
    }

    public void setBelong6(String belong6) {
        this.belong6 = belong6;
    }
}
