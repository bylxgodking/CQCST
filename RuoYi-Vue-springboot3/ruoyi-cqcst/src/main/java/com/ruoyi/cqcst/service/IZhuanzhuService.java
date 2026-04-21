package com.ruoyi.cqcst.service;

import java.util.List;

import com.ruoyi.cqcst.domain.Zhuanzhu;
import com.ruoyi.cqcst.domain.ZhuanzhuTemplate;

/**
 * 专著Service接口
 * 
 * @author ruoyi
 * @date 2026-03-08
 */
public interface IZhuanzhuService 
{
    /**
     * 查询专著
     * 
     * @param id 专著主键
     * @return 专著
     */
    public Zhuanzhu selectZhuanzhuById(Long id);

    /**
     * 查询专著列表
     * 
     * @param zhuanzhu 专著
     * @return 专著集合
     */
    public List<Zhuanzhu> selectZhuanzhuList(Zhuanzhu zhuanzhu);

    /**
     * 新增专著
     * 
     * @param zhuanzhu 专著
     * @return 结果
     */
    public int insertEntity(Zhuanzhu zhuanzhu);

    /**
     * 修改专著
     * 
     * @param zhuanzhu 专著
     * @return 结果
     */
    public int updateEntity(Zhuanzhu zhuanzhu);

    /**
     * 审核专著
     * 
     * @param id 专著主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkZhuanzhuById(Long id, Integer checkFlag);

    /**
     * 批量审核专著
     * 
     * @param ids 需要审核的专著主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkZhuanzhuByIds(Long[] ids, Integer checkFlag);

    /**
     * 批量删除专著
     * 
     * @param ids 需要删除的专著主键集合
     * @return 结果
     */
    public int deleteZhuanzhuByIds(Long[] ids);

    /**
     * 删除专著信息
     * 
     * @param id 专著主键
     * @return 结果
     */
    public int deleteZhuanzhuById(Long id);

    List<ZhuanzhuTemplate> importFormExcel(List<ZhuanzhuTemplate> importList, String operName, Class<Zhuanzhu> entityClass) throws Exception;
}
