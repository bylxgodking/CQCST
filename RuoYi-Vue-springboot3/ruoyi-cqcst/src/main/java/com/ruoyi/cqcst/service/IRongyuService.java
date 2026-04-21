package com.ruoyi.cqcst.service;

import java.util.List;
import com.ruoyi.cqcst.domain.Rongyu;
import com.ruoyi.cqcst.domain.RongyuTemplate;

/**
 * 师生荣誉Service接口
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public interface IRongyuService 
{
    /**
     * 查询师生荣誉
     * 
     * @param id 师生荣誉主键
     * @return 师生荣誉
     */
    public Rongyu selectRongyuById(Long id);

    /**
     * 查询师生荣誉列表
     * 
     * @param rongyu 师生荣誉
     * @return 师生荣誉集合
     */
    public List<Rongyu> selectRongyuList(Rongyu rongyu);

    /**
     * 新增师生荣誉
     * 
     * @param rongyu 师生荣誉
     * @return 结果
     */
    public int insertEntity(Rongyu rongyu);

    /**
     * 修改师生荣誉
     * 
     * @param rongyu 师生荣誉
     * @return 结果
     */
    public int updateEntity(Rongyu rongyu);

    /**
     * 审核师生荣誉
     * 
     * @param id 师生荣誉主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkRongyuById(Long id, Integer checkFlag);

    /**
     * 批量审核师生荣誉
     * 
     * @param ids 需要审核的师生荣誉主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkRongyuByIds(Long[] ids, Integer checkFlag);

    /**
     * 批量删除师生荣誉
     * 
     * @param ids 需要删除的师生荣誉主键集合
     * @return 结果
     */
    public int deleteRongyuByIds(Long[] ids);

    /**
     * 删除师生荣誉信息
     * 
     * @param id 师生荣誉主键
     * @return 结果
     */
    public int deleteRongyuById(Long id);


    List<RongyuTemplate> importFormExcel(List<RongyuTemplate> importList, String operName, Class<Rongyu> entityClass) throws Exception;


}
