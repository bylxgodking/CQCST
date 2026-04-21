package com.ruoyi.cqcst.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.List;

/**
 * @author:zms
 * @create:2026-03 15-上午10:27
 * @description:
 */
public class BaseBelongEentity extends BaseEntity {
    @Excel(name = "成果归属", type = Excel.Type.EXPORT)
    private List<InfoBelong> belongList;

    public List<InfoBelong> getBelongList() {
        return belongList;
    }

    public void setBelongList(List<InfoBelong> belongList) {
        this.belongList = belongList;
    }
}
