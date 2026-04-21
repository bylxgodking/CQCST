package com.ruoyi.cqcst.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Keyan;
import org.apache.ibatis.annotations.Param;

/**
 * 科研项目Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public interface KeyanMapper 
{
    /**
     * 查询科研项目
     * 
     * @param id 科研项目主键
     * @return 科研项目
     */
    public Keyan selectKeyanById(Long id);

    /**
     * 查询科研项目列表
     * 
     * @param keyan 科研项目
     * @return 科研项目集合
     */
    public List<Keyan> selectKeyanList(Keyan keyan);

    /**
     * 新增科研项目
     * 
     * @param keyan 科研项目
     * @return 结果
     */
    public int insertKeyan(Keyan keyan);

    /**
     * 修改科研项目
     * 
     * @param keyan 科研项目
     * @return 结果
     */
    public int updateKeyan(Keyan keyan);

    /**
     * 删除科研项目
     * 
     * @param id 科研项目主键
     * @return 结果
     */
    public int deleteKeyanById(Long id);

    /**
     * 批量删除科研项目
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteKeyanByIds(Long[] ids);

    /**
     * 审核科研项目
     * 
     * @param id 科研项目主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkKeyanById(@Param("id") Long id, @Param("checkFlag") Integer checkFlag);

    /**
     * 批量审核科研项目
     * 
     * @param ids 需要审核的数据主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkKeyanByIds(@Param("ids") Long[] ids, @Param("checkFlag") Integer checkFlag);

    List<Map<String, Object>> countByLevel(Keyan keyan);

    List<Map<String, Object>> countByStatus(Keyan keyan);

    List<Map<String, Object>> countByDepartment(Keyan keyan);

    List<Map<String, Object>> countByYear(Keyan keyan);
}
