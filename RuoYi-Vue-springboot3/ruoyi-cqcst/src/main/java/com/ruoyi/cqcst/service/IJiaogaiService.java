package com.ruoyi.cqcst.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.*;
import com.ruoyi.cqcst.domain.Jiaogai;

/**
 * 教改项目Service接口
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public interface IJiaogaiService 
{
    /**
     * 查询教改项目
     * 
     * @param id 教改项目主键
     * @return 教改项目
     */
    public Jiaogai selectJiaogaiById(Long id);

    /**
     * 查询教改项目列表
     * 
     * @param jiaogai 教改项目
     * @return 教改项目集合
     */
    public List<Jiaogai> selectJiaogaiList(Jiaogai jiaogai);

    /**
     * 新增教改项目
     * 
     * @param jiaogai 教改项目
     * @return 结果
     */
    public int insertEntity(Jiaogai jiaogai);

    /**
     * 修改教改项目
     * 
     * @param jiaogai 教改项目
     * @return 结果
     */
    public int updateEntity(Jiaogai jiaogai);

    /**
     * 审核教改项目
     * 
     * @param id 教改项目主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkJiaogaiById(Long id, Integer checkFlag);

    /**
     * 批量审核教改项目
     * 
     * @param ids 需要审核的教改项目主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkJiaogaiByIds(Long[] ids, Integer checkFlag);

    /**
     * 批量删除教改项目
     * 
     * @param ids 需要删除的教改项目主键集合
     * @return 结果
     */
    public int deleteJiaogaiByIds(Long[] ids);

    /**
     * 删除教改项目信息
     * 
     * @param id 教改项目主键
     * @return 结果
     */
    public int deleteJiaogaiById(Long id);

    List<JiaogaiTemplate> importFormExcel(List<JiaogaiTemplate> importList, String operName, Class<Jiaogai> entityClass) throws Exception;

    /**
     * 按项目级别统计
     */
    List<Map<String, Object>> countByJibie(Jiaogai jiaogai);

    /**
     * 按项目状态统计
     */
    List<Map<String, Object>> countByZhuangtai(Jiaogai jiaogai);

    /**
     * 按归属系部统计
     */
    List<Map<String, Object>> countByDepartment(Jiaogai jiaogai);

    /**
     * 按立项时间统计
     */
    List<Map<String, Object>> countByLixiangTime(Jiaogai jiaogai);
}
