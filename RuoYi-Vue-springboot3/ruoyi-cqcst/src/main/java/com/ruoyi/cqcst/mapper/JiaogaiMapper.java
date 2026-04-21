package com.ruoyi.cqcst.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Jiaogai;
import org.apache.ibatis.annotations.Param;

/**
 * 教改项目Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public interface JiaogaiMapper 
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
    public int insertJiaogai(Jiaogai jiaogai);

    /**
     * 修改教改项目
     * 
     * @param jiaogai 教改项目
     * @return 结果
     */
    public int updateJiaogai(Jiaogai jiaogai);

    /**
     * 删除教改项目
     * 
     * @param id 教改项目主键
     * @return 结果
     */
    public int deleteJiaogaiById(Long id);

    /**
     * 批量删除教改项目
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteJiaogaiByIds(Long[] ids);

    /**
     * 审核教改项目
     * 
     * @param id 教改项目主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkJiaogaiById(@Param("id") Long id, @Param("checkFlag") Integer checkFlag);

    /**
     * 批量审核教改项目
     * 
     * @param ids 需要审核的数据主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkJiaogaiByIds(@Param("ids") Long[] ids, @Param("checkFlag") Integer checkFlag);

    List<Map<String, Object>> countByJibie(Jiaogai jiaogai);

    List<Map<String, Object>> countByZhuangtai(Jiaogai jiaogai);

    List<Map<String, Object>> countByDepartment(Jiaogai jiaogai);

    List<Map<String, Object>> countByLixiangTime(Jiaogai jiaogai);
}