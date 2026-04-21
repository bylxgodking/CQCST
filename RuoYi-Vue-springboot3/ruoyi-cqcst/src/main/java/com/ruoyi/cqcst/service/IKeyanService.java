package com.ruoyi.cqcst.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.cqcst.domain.Keyan;
import com.ruoyi.cqcst.domain.KeyanTemplate;

/**
 * 科研项目Service接口
 *
 * @author ruoyi
 * @date 2026-03-09
 */
public interface IKeyanService {
    /**
     * 查询科研项目
     *
     * @param id 科研项目主键
     * @return 科研项目
     */
    Keyan selectKeyanById(Long id);

    /**
     * 查询科研项目列表
     *
     * @param keyan 科研项目
     * @return 科研项目集合
     */
    List<Keyan> selectKeyanList(Keyan keyan);

    /**
     * 新增科研项目
     *
     * @param keyan 科研项目
     * @return 结果
     */
    int insertEntity(Keyan keyan);

    /**
     * 修改科研项目
     *
     * @param keyan 科研项目
     * @return 结果
     */
    int updateEntity(Keyan keyan);

    /**
     * 审核科研项目
     * 
     * @param id 科研项目主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkKeyanById(Long id, Integer checkFlag);

    /**
     * 批量审核科研项目
     * 
     * @param ids 需要审核的科研项目主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkKeyanByIds(Long[] ids, Integer checkFlag);

    /**
     * 批量删除科研项目
     *
     * @param ids 需要删除的科研项目主键集合
     * @return 结果
     */
    int deleteKeyanByIds(Long[] ids);

    /**
     * 删除科研项目信息
     *
     * @param id 科研项目主键
     * @return 结果
     */
    int deleteKeyanById(Long id);

    List<KeyanTemplate> importFormExcel(List<KeyanTemplate> importList, String operName, Class<Keyan> entityClass) throws Exception;

    List<Map<String, Object>> countByLevel(Keyan keyan);

    List<Map<String, Object>> countByStatus(Keyan keyan);

    List<Map<String, Object>> countByDepartment(Keyan keyan);

    List<Map<String, Object>> countByYear(Keyan keyan);
}

