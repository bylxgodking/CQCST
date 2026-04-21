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
import com.ruoyi.cqcst.mapper.JiaogaiMapper;
import com.ruoyi.cqcst.service.IJiaogaiService;

/**
 * 教改项目Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-09
 */
@Service
public class JiaogaiServiceImpl extends BaseImportService<JiaogaiTemplate, Jiaogai> implements IJiaogaiService {
    @Autowired
    private JiaogaiMapper jiaogaiMapper;
    private String tableName = "jiaogai";

    /**
     * 查询教改项目
     *
     * @param id 教改项目主键
     * @return 教改项目
     */
    @Override
    public Jiaogai selectJiaogaiById(Long id) {
        return jiaogaiMapper.selectJiaogaiById(id);
    }

    /**
     * 查询教改项目列表
     *
     * @param jiaogai 教改项目
     * @return 教改项目
     */
    @Override
    @InfoBelongScope(tableName = "jiaogai")
    public List<Jiaogai> selectJiaogaiList(Jiaogai jiaogai) {
        return jiaogaiMapper.selectJiaogaiList(jiaogai);
    }

    /**
     * 新增教改项目
     *
     * @param entity 教改项目
     * @return 结果
     */
    @Override
    public int insertEntity(Jiaogai entity) {
        entity.setCreateTime(DateUtils.getNowDate());
        entity.setBelongs(JSON.toJSONString(entity.getBelongList()));
        int rows = jiaogaiMapper.insertJiaogai(entity);
        insertInfoBelongs(tableName, entity.getId(), entity.getBelongList());
        return rows;
    }

    /**
     * 修改教改项目
     *
     * @param jiaogai 教改项目
     * @return 结果
     */
    @Override
    public int updateEntity(Jiaogai jiaogai) {
        if (!SecurityUtils.isAdmin()) {
            Jiaogai existingJiaogai = jiaogaiMapper.selectJiaogaiById(jiaogai.getId());
            if (existingJiaogai != null && existingJiaogai.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能修改");
            }
        }
        deleteInfoBelongsByInfoId(tableName, jiaogai.getId());
        insertInfoBelongs(tableName, jiaogai.getId(), jiaogai.getBelongList());
        jiaogai.setUpdateTime(DateUtils.getNowDate());
        jiaogai.setBelongs(JSON.toJSONString(jiaogai.getBelongList()));
        return jiaogaiMapper.updateJiaogai(jiaogai);
    }

    /**
     * 批量删除教改项目
     *
     * @param ids 需要删除的教改项目主键
     * @return 结果
     */
    @Override
    public int deleteJiaogaiByIds(Long[] ids) {
        if (!SecurityUtils.isAdmin()) {
            for (Long id : ids) {
                Jiaogai existingJiaogai = jiaogaiMapper.selectJiaogaiById(id);
                if (existingJiaogai != null && existingJiaogai.getCheckFlag() != 0) {
                    throw new ServiceException("已审核，不能删除");
                }
            }
        }
        deleteInfoBelongsByInfoIds(tableName, ids);
        return jiaogaiMapper.deleteJiaogaiByIds(ids);
    }

    /**
     * 删除教改项目信息
     *
     * @param id 教改项目主键
     * @return 结果
     */
    @Override
    public int deleteJiaogaiById(Long id) {
        if (!SecurityUtils.isAdmin()) {
            Jiaogai existingJiaogai = jiaogaiMapper.selectJiaogaiById(id);
            if (existingJiaogai != null && existingJiaogai.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能删除");
            }
        }
        deleteInfoBelongsByInfoId(tableName, id);
        return jiaogaiMapper.deleteJiaogaiById(id);
    }


    @Override
    public List<Map<String, Object>> countByJibie(Jiaogai jiaogai) {
        return jiaogaiMapper.countByJibie(jiaogai);
    }

    @Override
    public List<Map<String, Object>> countByZhuangtai(Jiaogai jiaogai) {
        return jiaogaiMapper.countByZhuangtai(jiaogai);
    }

    @Override
    public List<Map<String, Object>> countByDepartment(Jiaogai jiaogai) {
        return jiaogaiMapper.countByDepartment(jiaogai);
    }

    @Override
    public List<Map<String, Object>> countByLixiangTime(Jiaogai jiaogai) {
        return jiaogaiMapper.countByLixiangTime(jiaogai);
    }

    @Override
    public int checkJiaogaiById(Long id, Integer checkFlag) {
        return jiaogaiMapper.checkJiaogaiById(id, checkFlag);
    }

    @Override
    public int checkJiaogaiByIds(Long[] ids, Integer checkFlag) {
        return jiaogaiMapper.checkJiaogaiByIds(ids, checkFlag);
    }
}
