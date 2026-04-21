package com.ruoyi.cqcst.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Kechengjianshe;
import com.ruoyi.cqcst.domain.KechengjiansheTemplate;

/**
 * 课程建设Service接口
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public interface IKechengjiansheService 
{
    /**
     * 查询课程建设
     * 
     * @param id 课程建设主键
     * @return 课程建设
     */
    public Kechengjianshe selectKechengjiansheById(Long id);

    /**
     * 查询课程建设列表
     * 
     * @param kechengjianshe 课程建设
     * @return 课程建设集合
     */
    public List<Kechengjianshe> selectKechengjiansheList(Kechengjianshe kechengjianshe);

    /**
     * 新增课程建设
     * 
     * @param kechengjianshe 课程建设
     * @return 结果
     */
    public int insertEntity(Kechengjianshe kechengjianshe);

    /**
     * 修改课程建设
     * 
     * @param kechengjianshe 课程建设
     * @return 结果
     */
    public int updateEntity(Kechengjianshe kechengjianshe);

    /**
     * 审核课程建设
     * 
     * @param id 课程建设主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkKechengjiansheById(Long id, Integer checkFlag);

    /**
     * 批量审核课程建设
     * 
     * @param ids 需要审核的课程建设主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkKechengjiansheByIds(Long[] ids, Integer checkFlag);

    /**
     * 批量删除课程建设
     * 
     * @param ids 需要删除的课程建设主键集合
     * @return 结果
     */
    public int deleteKechengjiansheByIds(Long[] ids);

    /**
     * 删除课程建设信息
     * 
     * @param id 课程建设主键
     * @return 结果
     */
    public int deleteKechengjiansheById(Long id);

    List<KechengjiansheTemplate> importFormExcel(List<KechengjiansheTemplate> importList, String operName, Class<Kechengjianshe> entityClass) throws Exception;

    List<Map<String, Object>> countByJibie(Kechengjianshe kechengjianshe);
    List<Map<String, Object>> countByLeixing(Kechengjianshe kechengjianshe);
    List<Map<String, Object>> countByZhuangtai(Kechengjianshe kechengjianshe);
    List<Map<String, Object>> countByYear(Kechengjianshe kechengjianshe);
}
