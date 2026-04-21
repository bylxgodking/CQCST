package com.ruoyi.cqcst.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.cqcst.domain.Zhuanzhu;

/**
 * 专著Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-08
 */
public interface ZhuanzhuMapper 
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
    public int insertZhuanzhu(Zhuanzhu zhuanzhu);

    /**
     * 修改专著
     * 
     * @param zhuanzhu 专著
     * @return 结果
     */
    public int updateZhuanzhu(Zhuanzhu zhuanzhu);

    /**
     * 删除专著
     * 
     * @param id 专著主键
     * @return 结果
     */
    public int deleteZhuanzhuById(Long id);

    /**
     * 批量删除专著
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteZhuanzhuByIds(Long[] ids);

    /**
     * 审核专著
     * 
     * @param id 专著主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkZhuanzhuById(@Param("id") Long id, @Param("checkFlag") Integer checkFlag);

    /**
     * 批量审核专著
     * 
     * @param ids 需要审核的数据主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkZhuanzhuByIds(@Param("ids") Long[] ids, @Param("checkFlag") Integer checkFlag);
}
