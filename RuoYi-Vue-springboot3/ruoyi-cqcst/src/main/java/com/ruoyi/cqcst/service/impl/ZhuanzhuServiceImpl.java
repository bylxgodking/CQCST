package com.ruoyi.cqcst.service.impl;

import java.util.List;
import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cqcst.mapper.ZhuanzhuMapper;
import com.ruoyi.cqcst.service.IZhuanzhuService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 专著Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-08
 */
@Service
public class ZhuanzhuServiceImpl extends BaseImportService<ZhuanzhuTemplate, Zhuanzhu> implements IZhuanzhuService
{
    @Autowired
    private ZhuanzhuMapper zhuanzhuMapper;

    private String tableName = "zhuanzhu";

    /**
     * 查询专著
     * 
     * @param id 专著主键
     * @return 专著
     */
    @Override
    public Zhuanzhu selectZhuanzhuById(Long id)
    {
        return zhuanzhuMapper.selectZhuanzhuById(id);
    }

    /**
     * 查询专著列表
     * 
     * @param zhuanzhu 专著
     * @return 专著
     */
    @Override
    @InfoBelongScope(tableName = "zhuanzhu")
    public List<Zhuanzhu> selectZhuanzhuList(Zhuanzhu zhuanzhu)
    {
        return zhuanzhuMapper.selectZhuanzhuList(zhuanzhu);
    }


    @Override
    @Transactional
    public int insertEntity(Zhuanzhu zhuanzhu) {
        zhuanzhu.setCreateTime(DateUtils.getNowDate());
        zhuanzhu.setBelongs(JSON.toJSONString(zhuanzhu.getBelongList()));
        int rows = zhuanzhuMapper.insertZhuanzhu(zhuanzhu);
        insertInfoBelongs(tableName, zhuanzhu.getId(), zhuanzhu.getBelongList());
        return rows;
    }

    /**
     * 修改专著
     * 
     * @param zhuanzhu 专著
     * @return 结果
     */
    @Override
    @Transactional
    public int updateEntity(Zhuanzhu zhuanzhu)
    {
        if (!SecurityUtils.isAdmin()) {
            Zhuanzhu existingZhuanzhu = zhuanzhuMapper.selectZhuanzhuById(zhuanzhu.getId());
            if (existingZhuanzhu != null && existingZhuanzhu.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能修改");
            }
        }
        deleteInfoBelongsByInfoId(tableName, zhuanzhu.getId());
        insertInfoBelongs(tableName, zhuanzhu.getId(), zhuanzhu.getBelongList());
        zhuanzhu.setUpdateTime(DateUtils.getNowDate());
        zhuanzhu.setBelongs(JSON.toJSONString(zhuanzhu.getBelongList()));
        return zhuanzhuMapper.updateZhuanzhu(zhuanzhu);
    }

    /**
     * 审核专著
     * 
     * @param id 专著主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    @Override
    public int checkZhuanzhuById(Long id, Integer checkFlag) {
        return zhuanzhuMapper.checkZhuanzhuById(id, checkFlag);
    }

    /**
     * 批量审核专著
     * 
     * @param ids 需要审核的专著主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    @Override
    public int checkZhuanzhuByIds(Long[] ids, Integer checkFlag) {
        return zhuanzhuMapper.checkZhuanzhuByIds(ids, checkFlag);
    }

    /**
     * 批量删除专著
     * 
     * @param ids 需要删除的专著主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteZhuanzhuByIds(Long[] ids)
    {
        if (!SecurityUtils.isAdmin()) {
            for (Long id : ids) {
                Zhuanzhu existingZhuanzhu = zhuanzhuMapper.selectZhuanzhuById(id);
                if (existingZhuanzhu != null && existingZhuanzhu.getCheckFlag() != 0) {
                    throw new ServiceException("已审核，不能删除");
                }
            }
        }
        deleteInfoBelongsByInfoIds(tableName, ids);
        return zhuanzhuMapper.deleteZhuanzhuByIds(ids);
    }

    /**
     * 删除专著信息
     * 
     * @param id 专著主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteZhuanzhuById(Long id)
    {
        if (!SecurityUtils.isAdmin()) {
            Zhuanzhu existingZhuanzhu = zhuanzhuMapper.selectZhuanzhuById(id);
            if (existingZhuanzhu != null && existingZhuanzhu.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能删除");
            }
        }
        deleteInfoBelongsByInfoId(tableName, id);
        return zhuanzhuMapper.deleteZhuanzhuById(id);
    }
}
