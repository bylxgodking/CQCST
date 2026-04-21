package com.ruoyi.cqcst.service;

import java.util.List;
import com.ruoyi.cqcst.domain.Xuekejingsai;
import com.ruoyi.cqcst.domain.XuekejingsaiTemplate;

/**
 * 学科竞赛Service接口
 * 
 * @author ruoyi
 * @date 2026-03-12
 */
public interface IXuekejingsaiService 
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
    public int insertEntity(Xuekejingsai xuekejingsai);

    /**
     * 修改学科竞赛
     * 
     * @param xuekejingsai 学科竞赛
     * @return 结果
     */
    public int updateEntity(Xuekejingsai xuekejingsai);

    /**
     * 审核学科竞赛
     * 
     * @param id 学科竞赛主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkXuekejingsaiById(Long id, Integer checkFlag);

    /**
     * 批量审核学科竞赛
     * 
     * @param ids 需要审核的学科竞赛主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkXuekejingsaiByIds(Long[] ids, Integer checkFlag);

    /**
     * 批量删除学科竞赛
     * 
     * @param ids 需要删除的学科竞赛主键集合
     * @return 结果
     */
    public int deleteXuekejingsaiByIds(Long[] ids);

    /**
     * 删除学科竞赛信息
     * 
     * @param id 学科竞赛主键
     * @return 结果
     */
    public int deleteXuekejingsaiById(Long id);

    /**
     * 导入学科竞赛数据
     *
     * @paramxuekejingsaiList 数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public List<XuekejingsaiTemplate> importFormExcel(List<XuekejingsaiTemplate>xuekejingsaiList, Boolean isUpdateSupport, String operName);
}
