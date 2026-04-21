package com.ruoyi.cqcst.mapper;

import java.util.List;
import com.ruoyi.cqcst.domain.Xuekejingsai;
import org.apache.ibatis.annotations.Param;

/**
 * 学科竞赛Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-12
 */
public interface XuekejingsaiMapper 
{
    /**
     * 查询学科竞赛
     * 
     * @param id 学科竞赛主键
     * @return 学科竞赛
     */
    public Xuekejingsai selectXuekejingsaiById(Long id);

    /**
     * 查询学科竞赛列表
     * 
     * @param xuekejingsai 学科竞赛
     * @return 学科竞赛集合
     */
    public List<Xuekejingsai> selectXuekejingsaiList(Xuekejingsai xuekejingsai);

    /**
     * 新增学科竞赛
     * 
     * @param xuekejingsai 学科竞赛
     * @return 结果
     */
    public int insertXuekejingsai(Xuekejingsai xuekejingsai);

    /**
     * 修改学科竞赛
     * 
     * @param xuekejingsai 学科竞赛
     * @return 结果
     */
    public int updateXuekejingsai(Xuekejingsai xuekejingsai);

    /**
     * 删除学科竞赛
     * 
     * @param id 学科竞赛主键
     * @return 结果
     */
    public int deleteXuekejingsaiById(Long id);

    /**
     * 批量删除学科竞赛
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteXuekejingsaiByIds(Long[] ids);

    /**
     * 审核学科竞赛
     * 
     * @param id 学科竞赛主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkXuekejingsaiById(@Param("id") Long id, @Param("checkFlag") Integer checkFlag);

    /**
     * 批量审核学科竞赛
     * 
     * @param ids 需要审核的数据主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkXuekejingsaiByIds(@Param("ids") Long[] ids, @Param("checkFlag") Integer checkFlag);
}
