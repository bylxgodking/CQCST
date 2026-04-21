package com.ruoyi.cqcst.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Zhuanli;
import org.apache.ibatis.annotations.Param;

/**
 * 专利Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-15
 */
public interface ZhuanliMapper 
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
    public int insertZhuanli(Zhuanli zhuanli);

    /**
     * 修改专利
     * 
     * @param zhuanli 专利
     * @return 结果
     */
    public int updateZhuanli(Zhuanli zhuanli);

    /**
     * 删除专利
     * 
     * @param id 专利主键
     * @return 结果
     */
    public int deleteZhuanliById(Long id);

    /**
     * 批量删除专利
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteZhuanliByIds(Long[] ids);

    /**
     * 审核专利
     * 
     * @param id 专利主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkZhuanliById(@Param("id") Long id, @Param("checkFlag") Integer checkFlag);

    /**
     * 批量审核专利
     * 
     * @param ids 需要审核的数据主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkZhuanliByIds(@Param("ids") Long[] ids, @Param("checkFlag") Integer checkFlag);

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
