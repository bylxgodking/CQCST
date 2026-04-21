package com.ruoyi.cqcst.service;

import java.util.List;
import com.ruoyi.cqcst.domain.Jiaocai;
import com.ruoyi.cqcst.domain.JiaocaiTemplate;

/**
 * 教材Service接口
 *
 * @author ruoyi
 * @date 2026-03-09
 */
public interface IJiaocaiService {
    /**
     * 查询教材
     *
     * @param id 教材主键
     * @return 教材
     */
    Jiaocai selectJiaocaiById(Long id);

    /**
     * 查询教材列表
     *
     * @param jiaocai 教材
     * @return 教材集合
     */
    List<Jiaocai> selectJiaocaiList(Jiaocai jiaocai);

    /**
     * 新增教材
     *
     * @param jiaocai 教材
     * @return 结果
     */
    int insertEntity(Jiaocai jiaocai);

    /**
     * 修改教材
     *
     * @param jiaocai 教材
     * @return 结果
     */
    int updateEntity(Jiaocai jiaocai);

    /**
     * 审核教材
     * 
     * @param id 教材主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkJiaocaiById(Long id, Integer checkFlag);

    /**
     * 批量审核教材
     * 
     * @param ids 需要审核的教材主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkJiaocaiByIds(Long[] ids, Integer checkFlag);

    /**
     * 批量删除教材
     *
     * @param ids 需要删除的教材主键集合
     * @return 结果
     */
    int deleteJiaocaiByIds(Long[] ids);

    /**
     * 删除教材信息
     *
     * @param id 教材主键
     * @return 结果
     */
    int deleteJiaocaiById(Long id);

    List<JiaocaiTemplate> importFormExcel(List<JiaocaiTemplate> importList, String operName, Class<Jiaocai> entityClass) throws Exception;
}
