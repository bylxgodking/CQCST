package com.ruoyi.cqcst.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Zhuanli;
import com.ruoyi.cqcst.domain.ZhuanliTemplate;

/**
 * 专利Service接口
 * 
 * @author ruoyi
 * @date 2026-03-15
 */
public interface IZhuanliService 
{
    /**
     * 查询专利
     * 
     * @param id 专利主键
     * @return 专利
     */
    public Zhuanli selectZhuanliById(Long id);

    /**
     * 查询专利列表
     * 
     * @param zhuanli 专利
     * @return 专利集合
     */
    public List<Zhuanli> selectZhuanliList(Zhuanli zhuanli);

    /**
     * 新增专利
     * 
     * @param zhuanli 专利
     * @return 结果
     */
    public int insertEntity(Zhuanli zhuanli);

    /**
     * 修改专利
     * 
     * @param zhuanli 专利
     * @return 结果
     */
    public int updateEntity(Zhuanli zhuanli);


    /**
     * 审核专利
     * 
     * @param id 专利主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkZhuanliById(Long id, Integer checkFlag);

    /**
     * 批量审核专利
     * 
     * @param ids 需要审核的专利主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkZhuanliByIds(Long[] ids, Integer checkFlag);

    /**
     * 批量删除专利
     * 
     * @param ids 需要删除的专利主键集合
     * @return 结果
     */
    public int deleteZhuanliByIds(Long[] ids);

    /**
     * 删除专利信息
     * 
     * @param id 专利主键
     * @return 结果
     */
    public int deleteZhuanliById(Long id);

    List<ZhuanliTemplate> importFormExcel(List<ZhuanliTemplate> importList, String operName, Class<Zhuanli> entityClass) throws Exception;


    /**
     * 按学院汇总
     */
    List<Map<String, Object>> countByCollege(Zhuanli zhuanli);

    /**
     * 按系部汇总
     */
    List<Map<String, Object>> countByDept(Zhuanli zhuanli);

    /**
     * 按类型汇总
     */
    List<Map<String, Object>> countByType(Zhuanli zhuanli);

    /**
     * 按年份汇总
     */
    List<Map<String, Object>> countByYear(Zhuanli zhuanli);
}
