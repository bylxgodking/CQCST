package com.ruoyi.cqcst.mapper;

import java.util.List;
import com.ruoyi.cqcst.domain.Jiaocai;
import org.apache.ibatis.annotations.Param;

/**
 * 教材Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public interface JiaocaiMapper 
{
    /**
     * 查询教材
     * 
     * @param id 教材主键
     * @return 教材
     */
    public Jiaocai selectJiaocaiById(Long id);

    /**
     * 查询教材列表
     * 
     * @param jiaocai 教材
     * @return 教材集合
     */
    public List<Jiaocai> selectJiaocaiList(Jiaocai jiaocai);

    /**
     * 新增教材
     * 
     * @param jiaocai 教材
     * @return 结果
     */
    public int insertJiaocai(Jiaocai jiaocai);

    /**
     * 修改教材
     * 
     * @param jiaocai 教材
     * @return 结果
     */
    public int updateJiaocai(Jiaocai jiaocai);

    /**
     * 删除教材
     * 
     * @param id 教材主键
     * @return 结果
     */
    public int deleteJiaocaiById(Long id);

    /**
     * 批量删除教材
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteJiaocaiByIds(Long[] ids);

    /**
     * 审核教材
     * 
     * @param id 教材主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkJiaocaiById(@Param("id") Long id, @Param("checkFlag") Integer checkFlag);

    /**
     * 批量审核教材
     * 
     * @param ids 需要审核的数据主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkJiaocaiByIds(@Param("ids") Long[] ids, @Param("checkFlag") Integer checkFlag);
}
