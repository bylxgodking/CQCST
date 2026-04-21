package com.ruoyi.cqcst.service.impl;

import java.util.List;
import java.util.Map;
import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cqcst.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cqcst.mapper.LunwenMapper;
import com.ruoyi.cqcst.service.ILunwenService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 论文Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-11
 */
@Service
public class LunwenServiceImpl extends BaseImportService<LunwenTemplate, Lunwen> implements ILunwenService {
    @Autowired
    private LunwenMapper lunwenMapper;

    private String tableName = "lunwen";

    /**
     * 查询论文
     *
     * @param id 论文主键
     * @return 论文
     */
    @Override
    public Lunwen selectLunwenById(Long id) {
        return lunwenMapper.selectLunwenById(id);
    }

    /**
     * 查询论文列表
     *
     * @param lunwen 论文
     * @return 论文
     */
    @Override
    public List<Lunwen> selectLunwenList(Lunwen lunwen) {
        return lunwenMapper.selectLunwenList(lunwen);
    }

    /**
     * 新增论文
     *
     * @param entity 论文
     * @return 结果
     */
    @Override
    public int insertEntity(Lunwen entity) {
        entity.setCreateTime(DateUtils.getNowDate());
        entity.setBelongs(JSON.toJSONString(entity.getBelongList()));
        int rows = lunwenMapper.insertLunwen(entity);
        insertInfoBelongs(tableName, entity.getId(), entity.getBelongList());
        return rows;
    }

    /**
     * 修改论文
     *
     * @param lunwen 论文
     * @return 结果
     */
    @Override
    public int updateEntity(Lunwen lunwen) {
        if (!SecurityUtils.isAdmin()) {
            Lunwen existingLunwen = lunwenMapper.selectLunwenById(lunwen.getId());
            if (existingLunwen != null && existingLunwen.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能修改");
            }
        }
        deleteInfoBelongsByInfoId(tableName, lunwen.getId());
        insertInfoBelongs(tableName, lunwen.getId(), lunwen.getBelongList());
        lunwen.setUpdateTime(DateUtils.getNowDate());
        lunwen.setBelongs(JSON.toJSONString(lunwen.getBelongList()));
        return lunwenMapper.updateLunwen(lunwen);
    }

    @Override
    @Transactional
    public int deleteLunwenByIds(Long[] ids) {
        if (!SecurityUtils.isAdmin()) {
            for (Long id : ids) {
                Lunwen existingLunwen = lunwenMapper.selectLunwenById(id);
                if (existingLunwen != null && existingLunwen.getCheckFlag() != 0) {
                    throw new ServiceException("已审核，不能删除");
                }
            }
        }
        deleteInfoBelongsByInfoIds(tableName, ids);
        return lunwenMapper.deleteLunwenByIds(ids);
    }

    @Override
    @Transactional
    public int deleteLunwenById(Long id) {
        if (!SecurityUtils.isAdmin()) {
            Lunwen existingLunwen = lunwenMapper.selectLunwenById(id);
            if (existingLunwen != null && existingLunwen.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能删除");
            }
        }
        deleteInfoBelongsByInfoId(tableName, id);
        return lunwenMapper.deleteLunwenById(id);
    }


    @Override
    public List<Map<String, Object>> countByFangxiang(Lunwen lunwen) {
        return lunwenMapper.countByFangxiang(lunwen);
    }

    @Override
    public List<Map<String, Object>> countByDengji(Lunwen lunwen) {
        return lunwenMapper.countByDengji(lunwen);
    }

    @Override
    public List<Map<String, Object>> countByDepartment(Lunwen lunwen) {
        return lunwenMapper.countByDepartment(lunwen);
    }

    @Override
    public List<Map<String, Object>> countByMonth(Lunwen lunwen) {
        return lunwenMapper.countByMonth(lunwen);
    }

    @Override
    public List<Map<String, Object>> countByUser(Lunwen lunwen) {
        return lunwenMapper.countByUser(lunwen);
    }

    @Override
    public int checkLunwenById(Long id, Integer checkFlag) {
        return lunwenMapper.checkLunwenById(id, checkFlag);
    }

    @Override
    public int checkLunwenByIds(Long[] ids, Integer checkFlag) {
        return lunwenMapper.checkLunwenByIds(ids, checkFlag);
    }
}
