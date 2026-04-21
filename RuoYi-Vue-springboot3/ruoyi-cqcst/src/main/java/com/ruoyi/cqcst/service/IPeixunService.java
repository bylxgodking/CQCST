package com.ruoyi.cqcst.service;

import com.ruoyi.cqcst.domain.Peixun;
import com.ruoyi.cqcst.domain.PeixunTemplate;
import java.util.List;

/**
 * 培训情况Service接口
 * 
 * @author ruoyi
 * @date 2026-03-14
 */
public interface IPeixunService 
{
    /**
     * 查询培训情况
     * 
     * @param id 培训情况主键
     * @return 培训情况
     */
    public Peixun selectPeixunById(Long id);

    /**
     * 查询培训情况列表
     * 
     * @param peixun 培训情况
     * @return 培训情况集合
     */
    public List<Peixun> selectPeixunList(Peixun peixun);

    /**
     * 新增培训情况
     *
     * @param peixun 培训情况
     * @return 结果
     */
    public int insertEntity(Peixun peixun);

    /**
     * 修改培训情况
     * 
     * @param peixun 培训情况
     * @return 结果
     */
    public int updateEntity(Peixun peixun);

    /**
     * 审核培训情况
     * 
     * @param id 培训情况主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkPeixunById(Long id, Integer checkFlag);

    /**
     * 批量审核培训情况
     * 
     * @param ids 需要审核的培训情况主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkPeixunByIds(Long[] ids, Integer checkFlag);

    /**
     * 批量删除培训情况
     * 
     * @param ids 需要删除的培训情况主键集合
     * @return 结果
     */
    public int deletePeixunByIds(Long[] ids);

    /**
     * 删除培训情况信息
     * 
     * @param id 培训情况主键
     * @return 结果
     */
    public int deletePeixunById(Long id);

    List<PeixunTemplate> importFormExcel(List<PeixunTemplate> importList, String operName, Class<Peixun> entityClass) throws Exception;
}
