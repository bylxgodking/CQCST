package com.ruoyi.cqcst.service.impl;


import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.Rongyu;
import com.ruoyi.cqcst.domain.RongyuTemplate;
import com.ruoyi.cqcst.mapper.RongyuMapper;
import com.ruoyi.cqcst.service.IRongyuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 师生荣誉Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-09
 */
@Service
public class RongyuServiceImpl extends BaseImportService<RongyuTemplate, Rongyu> implements IRongyuService {
    @Autowired
    private RongyuMapper rongyuMapper;

    private String tableName = "rongyu";

    /**
     * 查询师生荣誉
     *
     * @param id 师生荣誉主键
     * @return 师生荣誉
     */
    @Override
    public Rongyu selectRongyuById(Long id) {
        return rongyuMapper.selectRongyuById(id);
    }

    /**
     * 查询师生荣誉列表
     *
     * @param rongyu 师生荣誉
     * @return 师生荣誉
     */
    @Override
    public List<Rongyu> selectRongyuList(Rongyu rongyu) {
        return rongyuMapper.selectRongyuList(rongyu);
    }

    @Override
    @Transactional
    public int insertEntity(Rongyu entity) {
        entity.setCreateTime(DateUtils.getNowDate());
        entity.setBelongs(JSON.toJSONString(entity.getBelongList()));
        int rows = rongyuMapper.insertRongyu(entity);
        insertInfoBelongs(tableName, entity.getId(), entity.getBelongList());
        return rows;
    }

    /**
     * 修改师生荣誉
     *
     * @param rongyu 师生荣誉
     * @return 结果
     */
    @Override
    @Transactional
    public int updateEntity(Rongyu rongyu) {
        if (!SecurityUtils.isAdmin()) {
            Rongyu existingRongyu = rongyuMapper.selectRongyuById(rongyu.getId());
            if (existingRongyu != null && existingRongyu.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能修改");
            }
        }
        deleteInfoBelongsByInfoId(tableName, rongyu.getId());
        insertInfoBelongs(tableName, rongyu.getId(), rongyu.getBelongList());
        rongyu.setUpdateTime(DateUtils.getNowDate());
        rongyu.setBelongs(JSON.toJSONString(rongyu.getBelongList()));
        return rongyuMapper.updateRongyu(rongyu);
    }

    /**
     * 批量删除师生荣誉
     *
     * @param ids 需要删除的师生荣誉主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteRongyuByIds(Long[] ids) {
        if (!SecurityUtils.isAdmin()) {
            for (Long id : ids) {
                Rongyu existingRongyu = rongyuMapper.selectRongyuById(id);
                if (existingRongyu != null && existingRongyu.getCheckFlag() != 0) {
                    throw new ServiceException("已审核，不能删除");
                }
            }
        }
        deleteInfoBelongsByInfoIds(tableName, ids);
        return rongyuMapper.deleteRongyuByIds(ids);
    }

    /**
     * 删除师生荣誉信息
     *
     * @param id 师生荣誉主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteRongyuById(Long id) {
        if (!SecurityUtils.isAdmin()) {
            Rongyu existingRongyu = rongyuMapper.selectRongyuById(id);
            if (existingRongyu != null && existingRongyu.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能删除");
            }
        }
        deleteInfoBelongsByInfoId(tableName, id);
        return rongyuMapper.deleteRongyuById(id);
    }

    @Override
    public int checkRongyuById(Long id, Integer checkFlag) {
        return rongyuMapper.checkRongyuById(id, checkFlag);
    }

    @Override
    public int checkRongyuByIds(Long[] ids, Integer checkFlag) {
        return rongyuMapper.checkRongyuByIds(ids, checkFlag);
    }
}