package com.ruoyi.cqcst.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Rongyu;
import org.apache.ibatis.annotations.Param;

/**
 * 师生荣誉Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public interface RongyuMapper 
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
    public int insertRongyu(Rongyu rongyu);

    /**
     * 修改师生荣誉
     * 
     * @param rongyu 师生荣誉
     * @return 结果
     */
    public int updateRongyu(Rongyu rongyu);

    /**
     * 删除师生荣誉
     * 
     * @param id 师生荣誉主键
     * @return 结果
     */
    public int deleteRongyuById(Long id);

    /**
     * 批量删除师生荣誉
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRongyuByIds(Long[] ids);

    /**
     * 审核师生荣誉
     * 
     * @param id 师生荣誉主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkRongyuById(@Param("id") Long id, @Param("checkFlag") Integer checkFlag);

    /**
     * 批量审核师生荣誉
     * 
     * @param ids 需要审核的数据主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkRongyuByIds(@Param("ids") Long[] ids, @Param("checkFlag") Integer checkFlag);

    /**
     * 按荣誉类型统计
     */
    List<Map<String, Object>> countByLeixing(Rongyu rongyu);

    /**
     * 按荣誉级别统计
     */
    List<Map<String, Object>> countByJibie(Rongyu rongyu);

    /**
     * 按归属系部统计
     */
    List<Map<String, Object>> countByDepartment(Rongyu rongyu);

    /**
     * 按获得月份统计
     */
    List<Map<String, Object>> countByYear(Rongyu rongyu);
}
