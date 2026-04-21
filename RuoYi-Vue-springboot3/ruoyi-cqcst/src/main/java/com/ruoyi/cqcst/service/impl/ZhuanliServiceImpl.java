package com.ruoyi.cqcst.service.impl;

import java.util.*;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.ZhuanliTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cqcst.mapper.ZhuanliMapper;
import com.ruoyi.cqcst.domain.Zhuanli;
import com.ruoyi.cqcst.service.IZhuanliService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 专利Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-15
 */
@Service
public class ZhuanliServiceImpl extends BaseImportService<ZhuanliTemplate, Zhuanli> implements IZhuanliService {
    @Autowired
    private ZhuanliMapper zhuanliMapper;
    private String tableName = "zhuanli";
    /**
     * 查询专利
     *
     * @param id 专利主键
     * @return 专利
     */
    @Override
    public Zhuanli selectZhuanliById(Long id) {
        return zhuanliMapper.selectZhuanliById(id);
    }

    /**
     * 查询专利列表
     *
     * @param zhuanli 专利
     * @return 专利
     */
    @Override
    @InfoBelongScope(tableName = "zhuanli")
    public List<Zhuanli> selectZhuanliList(Zhuanli zhuanli) {
        return zhuanliMapper.selectZhuanliList(zhuanli);
    }

    @Override
    @Transactional
    public int insertEntity(Zhuanli zhuanli) {
        zhuanli.setCreateTime(DateUtils.getNowDate());
        zhuanli.setBelongs(JSON.toJSONString(zhuanli.getBelongList()));
        int rows = zhuanliMapper.insertZhuanli(zhuanli);
        insertInfoBelongs(tableName, zhuanli.getId(), zhuanli.getBelongList());
        return rows;
    }


    /**
     * 修改专利
     *
     * @param zhuanli 专利
     * @return 结果
     */
    @Override
    @Transactional
    public int updateEntity(Zhuanli zhuanli) {
        if (!SecurityUtils.isAdmin()) {
            Zhuanli existingZhuanli = zhuanliMapper.selectZhuanliById(zhuanli.getId());
            if (existingZhuanli != null && existingZhuanli.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能修改");
            }
        }
        deleteInfoBelongsByInfoId(tableName, zhuanli.getId());
        insertInfoBelongs(tableName, zhuanli.getId(), zhuanli.getBelongList());
        zhuanli.setUpdateTime(DateUtils.getNowDate());
        zhuanli.setBelongs(JSON.toJSONString(zhuanli.getBelongList()));
        return zhuanliMapper.updateZhuanli(zhuanli);
    }

    /**
     * 批量删除专利
     *
     * @param ids 需要删除的专利主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteZhuanliByIds(Long[] ids) {
        if (!SecurityUtils.isAdmin()) {
            for (Long id : ids) {
                Zhuanli zhuanli = zhuanliMapper.selectZhuanliById(id);
                if (zhuanli != null && zhuanli.getCheckFlag() != 0) {
                    throw new ServiceException("已审核，不能删除");
                }
            }
        }
        deleteInfoBelongsByInfoIds(tableName, ids);
        return zhuanliMapper.deleteZhuanliByIds(ids);
    }

    /**
     * 删除专利信息
     *
     * @param id 专利主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteZhuanliById(Long id) {
        if (!SecurityUtils.isAdmin()) {
            Zhuanli zhuanli = zhuanliMapper.selectZhuanliById(id);
            if (zhuanli != null && zhuanli.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能删除");
            }
        }
        deleteInfoBelongsByInfoId(tableName, id);
        return zhuanliMapper.deleteZhuanliById(id);
    }

    @Override
    @InfoBelongScope(tableName = "zhuanli")
    public List<Map<String, Object>> countByCollege(Zhuanli zhuanli) {
        return zhuanliMapper.countByCollege(zhuanli);
    }

    @Override
    @InfoBelongScope(tableName = "zhuanli")
    public List<Map<String, Object>> countByDept(Zhuanli zhuanli) {
        return zhuanliMapper.countByDept(zhuanli);
    }

    @Override
    @InfoBelongScope(tableName = "zhuanli")
    public List<Map<String, Object>> countByType(Zhuanli zhuanli) {
        return zhuanliMapper.countByType(zhuanli);
    }

    @Override
    @InfoBelongScope(tableName = "zhuanli")
    public List<Map<String, Object>> countByYear(Zhuanli zhuanli) {
        return zhuanliMapper.countByYear(zhuanli);
    }

    @Override
    public int checkZhuanliById(Long id, Integer checkFlag) {
        return zhuanliMapper.checkZhuanliById(id, checkFlag);
    }

    @Override
    public int checkZhuanliByIds(Long[] ids, Integer checkFlag) {
        return zhuanliMapper.checkZhuanliByIds(ids, checkFlag);
    }
}