package com.ruoyi.cqcst.service.impl;

import java.util.List;
import java.util.Map;
import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cqcst.mapper.KeyanMapper;
import com.ruoyi.cqcst.service.IKeyanService;

/**
 * 科研项目Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-09
 */
@Service
public class KeyanServiceImpl extends BaseImportService<KeyanTemplate, Keyan> implements IKeyanService {
    @Autowired
    private KeyanMapper keyanMapper;
    private String tableName = "keyan";

    /**
     * 查询科研项目
     *
     * @param id 科研项目主键
     * @return 科研项目
     */
    @Override
    public Keyan selectKeyanById(Long id) {
        return keyanMapper.selectKeyanById(id);
    }

    /**
     * 查询科研项目列表
     *
     * @param keyan 科研项目
     * @return 科研项目
     */
    @Override
    @InfoBelongScope(tableName = "keyan")
    public List<Keyan> selectKeyanList(Keyan keyan) {
        return keyanMapper.selectKeyanList(keyan);
    }

    /**
     * 新增科研项目
     *
     * @param entity 科研项目
     * @return 结果
     */
    @Override
    public int insertEntity(Keyan entity) {
        entity.setCreateTime(DateUtils.getNowDate());
        entity.setBelongs(JSON.toJSONString(entity.getBelongList()));
        int rows = keyanMapper.insertKeyan(entity);
        insertInfoBelongs(tableName, entity.getId(), entity.getBelongList());
        return rows;
    }

    /**
     * 修改科研项目
     *
     * @param keyan 科研项目
     * @return 结果
     */
    @Override
    public int updateEntity(Keyan keyan) {
        if (!SecurityUtils.isAdmin()) {
            Keyan existingKeyan = keyanMapper.selectKeyanById(keyan.getId());
            if (existingKeyan != null && existingKeyan.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能修改");
            }
        }
        deleteInfoBelongsByInfoId(tableName, keyan.getId());
        insertInfoBelongs(tableName, keyan.getId(), keyan.getBelongList());
        keyan.setUpdateTime(DateUtils.getNowDate());
        keyan.setBelongs(JSON.toJSONString(keyan.getBelongList()));
        return keyanMapper.updateKeyan(keyan);
    }

    /**
     * 批量删除科研项目
     *
     * @param ids 需要删除的科研项目主键
     * @return 结果
     */
    @Override
    public int deleteKeyanByIds(Long[] ids) {
        if (!SecurityUtils.isAdmin()) {
            for (Long id : ids) {
                Keyan existingKeyan = keyanMapper.selectKeyanById(id);
                if (existingKeyan != null && existingKeyan.getCheckFlag() != 0) {
                    throw new ServiceException("已审核，不能删除");
                }
            }
        }
        deleteInfoBelongsByInfoIds(tableName, ids);
        return keyanMapper.deleteKeyanByIds(ids);
    }

    /**
     * 删除科研项目信息
     *
     * @param id 科研项目主键
     * @return 结果
     */
    @Override
    public int deleteKeyanById(Long id) {
        if (!SecurityUtils.isAdmin()) {
            Keyan existingKeyan = keyanMapper.selectKeyanById(id);
            if (existingKeyan != null && existingKeyan.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能删除");
            }
        }
        deleteInfoBelongsByInfoId(tableName, id);
        return keyanMapper.deleteKeyanById(id);
    }

    
    @Override
    public List<Map<String, Object>> countByLevel(Keyan keyan) {
        return keyanMapper.countByLevel(keyan);
    }

    @Override
    public List<Map<String, Object>> countByStatus(Keyan keyan) {
        return keyanMapper.countByStatus(keyan);
    }

    @Override
    public List<Map<String, Object>> countByDepartment(Keyan keyan) {
        return keyanMapper.countByDepartment(keyan);
    }

    @Override
    public List<Map<String, Object>> countByYear(Keyan keyan) {
        return keyanMapper.countByYear(keyan);
    }

    @Override
    public int checkKeyanById(Long id, Integer checkFlag) {
        return keyanMapper.checkKeyanById(id, checkFlag);
    }

    @Override
    public int checkKeyanByIds(Long[] ids, Integer checkFlag) {
        return keyanMapper.checkKeyanByIds(ids, checkFlag);
    }
}

