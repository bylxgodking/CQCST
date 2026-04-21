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
import com.ruoyi.cqcst.mapper.JiaocaiMapper;
import com.ruoyi.cqcst.service.IJiaocaiService;

/**
 * 教材Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-09
 */
@Service
public class JiaocaiServiceImpl extends BaseImportService<JiaocaiTemplate, Jiaocai> implements IJiaocaiService {
    @Autowired
    private JiaocaiMapper jiaocaiMapper;
    private String tableName = "jiaocai";

    /**
     * 查询教材
     *
     * @param id 教材主键
     * @return 教材
     */
    @Override
    public Jiaocai selectJiaocaiById(Long id) {
        return jiaocaiMapper.selectJiaocaiById(id);
    }

    /**
     * 查询教材列表
     *
     * @param jiaocai 教材
     * @return 教材
     */
    @Override
    @InfoBelongScope(tableName = "jiaocai")
    public List<Jiaocai> selectJiaocaiList(Jiaocai jiaocai) {
        return jiaocaiMapper.selectJiaocaiList(jiaocai);
    }

    /**
     * 新增教材
     *
     * @param jiaocai 教材
     * @return 结果
     */
    @Override
    public int insertEntity(Jiaocai jiaocai) {
        jiaocai.setCreateTime(DateUtils.getNowDate());
        jiaocai.setBelongs(JSON.toJSONString(jiaocai.getBelongList()));
        int rows = jiaocaiMapper.insertJiaocai(jiaocai);
        insertInfoBelongs(tableName, jiaocai.getId(), jiaocai.getBelongList());
        return rows;
    }

    /**
     * 修改教材
     *
     * @param jiaocai 教材
     * @return 结果
     */
    @Override
    public int updateEntity(Jiaocai jiaocai) {
        if (!SecurityUtils.isAdmin()) {
            Jiaocai existingJiaocai = jiaocaiMapper.selectJiaocaiById(jiaocai.getId());
            if (existingJiaocai != null && existingJiaocai.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能修改");
            }
        }
        deleteInfoBelongsByInfoId(tableName, jiaocai.getId());
        insertInfoBelongs(tableName, jiaocai.getId(), jiaocai.getBelongList());
        jiaocai.setUpdateTime(DateUtils.getNowDate());
        jiaocai.setBelongs(JSON.toJSONString(jiaocai.getBelongList()));
        return jiaocaiMapper.updateJiaocai(jiaocai);
    }


    /**
     * 批量删除教材
     *
     * @param ids 需要删除的教材主键
     * @return 结果
     */
    @Override
    public int deleteJiaocaiByIds(Long[] ids) {
        if (!SecurityUtils.isAdmin()) {
            for (Long id : ids) {
                Jiaocai existingJiaocai = jiaocaiMapper.selectJiaocaiById(id);
                if (existingJiaocai != null && existingJiaocai.getCheckFlag() != 0) {
                    throw new ServiceException("已审核，不能删除");
                }
            }
        }
        deleteInfoBelongsByInfoIds(tableName, ids);
        return jiaocaiMapper.deleteJiaocaiByIds(ids);
    }

    /**
     * 删除教材信息
     *
     * @param id 教材主键
     * @return 结果
     */
    @Override
    public int deleteJiaocaiById(Long id) {
        if (!SecurityUtils.isAdmin()) {
            Jiaocai existingJiaocai = jiaocaiMapper.selectJiaocaiById(id);
            if (existingJiaocai != null && existingJiaocai.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能删除");
            }
        }
        deleteInfoBelongsByInfoId(tableName, id);
        return jiaocaiMapper.deleteJiaocaiById(id);
    }

    @Override
    public int checkJiaocaiById(Long id, Integer checkFlag) {
        return jiaocaiMapper.checkJiaocaiById(id, checkFlag);
    }

    @Override
    public int checkJiaocaiByIds(Long[] ids, Integer checkFlag) {
        return jiaocaiMapper.checkJiaocaiByIds(ids, checkFlag);
    }
}
