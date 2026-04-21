package com.ruoyi.cqcst.service.impl;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.Peixun;
import com.ruoyi.cqcst.domain.PeixunTemplate;
import com.ruoyi.cqcst.mapper.PeixunMapper;
import com.ruoyi.cqcst.service.IPeixunService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 培训情况Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-14
 */
@Service
public class PeixunServiceImpl extends BaseImportService<PeixunTemplate, Peixun> implements IPeixunService {
    @Autowired
    private PeixunMapper peixunMapper;

    private String tableName = "peixun";

    /**
     * 查询培训情况
     *
     * @param id 培训情况主键
     * @return 培训情况
     */
    @Override
    public Peixun selectPeixunById(Long id) {
        return peixunMapper.selectPeixunById(id);
    }

    /**
     * 查询培训情况列表
     *
     * @param peixun 培训情况
     * @return 培训情况
     */
    @Override
    @InfoBelongScope(tableName = "peixun")
    public List<Peixun> selectPeixunList(Peixun peixun) {
        return peixunMapper.selectPeixunList(peixun);
    }

    /**
     * 新增培训情况
     *
     * @param peixun 培训情况
     * @return 结果
     */
    @Override
    @Transactional
    public int insertEntity(Peixun peixun) {
        peixun.setCreateTime(DateUtils.getNowDate());
        peixun.setBelongs(JSON.toJSONString(peixun.getBelongList()));
        int rows = peixunMapper.insertPeixun(peixun);
        insertInfoBelongs(tableName, peixun.getId(), peixun.getBelongList());
        return rows;
    }

    /**
     * 修改培训情况
     *
     * @param peixun 培训情况
     * @return 结果
     */
    @Override
    @Transactional
    public int updateEntity(Peixun peixun) {
        if (!SecurityUtils.isAdmin()) {
            Peixun existingPeixun = peixunMapper.selectPeixunById(peixun.getId());
            if (existingPeixun != null && existingPeixun.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能修改");
            }
        }
        deleteInfoBelongsByInfoId(tableName, peixun.getId());
        insertInfoBelongs(tableName, peixun.getId(), peixun.getBelongList());
        peixun.setUpdateTime(DateUtils.getNowDate());
        peixun.setBelongs(JSON.toJSONString(peixun.getBelongList()));
        return peixunMapper.updatePeixun(peixun);
    }

    /**
     * 批量删除培训情况
     *
     * @param ids 需要删除的培训情况主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deletePeixunByIds(Long[] ids) {
        if (!SecurityUtils.isAdmin()) {
            for (Long id : ids) {
                Peixun existingPeixun = peixunMapper.selectPeixunById(id);
                if (existingPeixun != null && existingPeixun.getCheckFlag() != 0) {
                    throw new ServiceException("已审核，不能删除");
                }
            }
        }
        deleteInfoBelongsByInfoIds(tableName, ids);
        return peixunMapper.deletePeixunByIds(ids);
    }

    /**
     * 删除培训情况信息
     *
     * @param id 培训情况主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deletePeixunById(Long id) {
        if (!SecurityUtils.isAdmin()) {
            Peixun existingPeixun = peixunMapper.selectPeixunById(id);
            if (existingPeixun != null && existingPeixun.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能删除");
            }
        }
        deleteInfoBelongsByInfoId(tableName, id);
        return peixunMapper.deletePeixunById(id);
    }

    @Override
    public int checkPeixunById(Long id, Integer checkFlag) {
        return peixunMapper.checkPeixunById(id, checkFlag);
    }

    @Override
    public int checkPeixunByIds(Long[] ids, Integer checkFlag) {
        return peixunMapper.checkPeixunByIds(ids, checkFlag);
    }
}