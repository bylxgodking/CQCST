package com.ruoyi.cqcst.service.impl;

import java.util.List;
import java.util.Map;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.*;
import com.ruoyi.cqcst.domain.Kechengjianshe;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cqcst.mapper.KechengjiansheMapper;
import com.ruoyi.cqcst.service.IKechengjiansheService;

/**
 * 课程建设Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-09
 */
@Service
public class KechengjiansheServiceImpl extends BaseImportService<KechengjiansheTemplate, Kechengjianshe> implements IKechengjiansheService {
    @Autowired
    private KechengjiansheMapper kechengjiansheMapper;

    private String tableName = "kechengjianshe";

    /**
     * 查询课程建设
     *
     * @param id 课程建设主键
     * @return 课程建设
     */
    @Override
    public Kechengjianshe selectKechengjiansheById(Long id) {
        return kechengjiansheMapper.selectKechengjiansheById(id);
    }

    /**
     * 查询课程建设列表
     *
     * @param kechengjianshe 课程建设
     * @return 课程建设
     */
    @Override
    @InfoBelongScope(tableName = "kechengjianshe")
    public List<Kechengjianshe> selectKechengjiansheList(Kechengjianshe kechengjianshe) {
        return kechengjiansheMapper.selectKechengjiansheList(kechengjianshe);
    }

    /**
     * 新增课程建设
     *
     * @param entity 课程建设
     * @return 结果
     */
    @Override
    public int insertEntity(Kechengjianshe entity) {
        entity.setCreateTime(DateUtils.getNowDate());
        entity.setBelongs(JSON.toJSONString(entity.getBelongList()));
        int rows = kechengjiansheMapper.insertKechengjianshe(entity);
        insertInfoBelongs(tableName, entity.getId(), entity.getBelongList());
        return rows;
    }

    /**
     * 修改课程建设
     *
     * @param kechengjianshe 课程建设
     * @return 结果
     */
    @Override
    public int updateEntity(Kechengjianshe kechengjianshe) {
        if (!SecurityUtils.isAdmin()) {
            Kechengjianshe existingKechengjianshe = kechengjiansheMapper.selectKechengjiansheById(kechengjianshe.getId());
            if (existingKechengjianshe != null && existingKechengjianshe.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能修改");
            }
        }
        deleteInfoBelongsByInfoId(tableName, kechengjianshe.getId());
        insertInfoBelongs(tableName, kechengjianshe.getId(), kechengjianshe.getBelongList());
        kechengjianshe.setUpdateTime(DateUtils.getNowDate());
        kechengjianshe.setBelongs(JSON.toJSONString(kechengjianshe.getBelongList()));
        return kechengjiansheMapper.updateKechengjianshe(kechengjianshe);
    }

    /**
     * 批量删除课程建设
     *
     * @param ids 需要删除的课程建设主键
     * @return 结果
     */
    @Override
    public int deleteKechengjiansheByIds(Long[] ids) {
        if (!SecurityUtils.isAdmin()) {
            for (Long id : ids) {
                Kechengjianshe existingKechengjianshe = kechengjiansheMapper.selectKechengjiansheById(id);
                if (existingKechengjianshe != null && existingKechengjianshe.getCheckFlag() != 0) {
                    throw new ServiceException("已审核，不能删除");
                }
            }
        }
        deleteInfoBelongsByInfoIds(tableName, ids);
        return kechengjiansheMapper.deleteKechengjiansheByIds(ids);
    }

    /**
     * 删除课程建设信息
     *
     * @param id 课程建设主键
     * @return 结果
     */
    @Override
    public int deleteKechengjiansheById(Long id) {
        if (!SecurityUtils.isAdmin()) {
            Kechengjianshe existingKechengjianshe = kechengjiansheMapper.selectKechengjiansheById(id);
            if (existingKechengjianshe != null && existingKechengjianshe.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能删除");
            }
        }
        deleteInfoBelongsByInfoId(tableName, id);
        return kechengjiansheMapper.deleteKechengjiansheById(id);
    }


    @Override
    public List<Map<String, Object>> countByJibie(Kechengjianshe kechengjianshe) {
        return kechengjiansheMapper.countByJibie(kechengjianshe);
    }

    @Override
    public List<Map<String, Object>> countByLeixing(Kechengjianshe kechengjianshe) {
        return kechengjiansheMapper.countByLeixing(kechengjianshe);
    }

    @Override
    public List<Map<String, Object>> countByZhuangtai(Kechengjianshe kechengjianshe) {
        return kechengjiansheMapper.countByZhuangtai(kechengjianshe);
    }

    @Override
    public List<Map<String, Object>> countByYear(Kechengjianshe kechengjianshe) {
        return kechengjiansheMapper.countByYear(kechengjianshe);
    }

    @Override
    public int checkKechengjiansheById(Long id, Integer checkFlag) {
        return kechengjiansheMapper.checkKechengjiansheById(id, checkFlag);
    }

    @Override
    public int checkKechengjiansheByIds(Long[] ids, Integer checkFlag) {
        return kechengjiansheMapper.checkKechengjiansheByIds(ids, checkFlag);
    }
}
