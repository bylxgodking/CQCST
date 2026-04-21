package com.ruoyi.cqcst.mapper;

import java.util.List;
import com.ruoyi.cqcst.domain.Peixun;
import org.apache.ibatis.annotations.Param;

/**
 * 培训情况Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-14
 */
public interface PeixunMapper 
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
    public int insertPeixun(Peixun peixun);

    /**
     * 修改培训情况
     * 
     * @param peixun 培训情况
     * @return 结果
     */
    public int updatePeixun(Peixun peixun);

    /**
     * 删除培训情况
     * 
     * @param id 培训情况主键
     * @return 结果
     */
    public int deletePeixunById(Long id);

    /**
     * 批量删除培训情况
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePeixunByIds(Long[] ids);

    /**
     * 审核培训情况
     * 
     * @param id 培训情况主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkPeixunById(@Param("id") Long id, @Param("checkFlag") Integer checkFlag);

    /**
     * 批量审核培训情况
     * 
     * @param ids 需要审核的数据主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkPeixunByIds(@Param("ids") Long[] ids, @Param("checkFlag") Integer checkFlag);
}
