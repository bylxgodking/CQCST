package com.ruoyi.cqcst.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Lunwen;
import com.ruoyi.cqcst.domain.LunwenTemplate;

/**
 * 论文Service接口
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public interface ILunwenService 
{
    /**
     * 查询论文
     * 
     * @param id 论文主键
     * @return 论文
     */
    Lunwen selectLunwenById(Long id);

    /**
     * 查询论文列表
     * 
     * @param lunwen 论文
     * @return 论文集合
     */
    List<Lunwen> selectLunwenList(Lunwen lunwen);

    /**
     * 新增论文
     * 
     * @param lunwen 论文
     * @return 结果
     */
    int insertEntity(Lunwen lunwen);

    /**
     * 修改论文
     * 
     * @param lunwen 论文
     * @return 结果
     */
    int updateEntity(Lunwen lunwen);

    /**
     * 审核论文
     * 
     * @param id 论文主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkLunwenById(Long id, Integer checkFlag);

    /**
     * 批量审核论文
     * 
     * @param ids 需要审核的论文主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkLunwenByIds(Long[] ids, Integer checkFlag);

    /**
     * 批量删除论文
     * 
     * @param ids 需要删除的论文主键集合
     * @return 结果
     */
    int deleteLunwenByIds(Long[] ids);

    /**
     * 删除论文信息
     * 
     * @param id 论文主键
     * @return 结果
     */
    int deleteLunwenById(Long id);

    List<LunwenTemplate> importFormExcel(List<LunwenTemplate> importList,String operName,Class<Lunwen> entityClass) throws Exception;

    List<Map<String, Object>> countByFangxiang(Lunwen lunwen);
    List<Map<String, Object>> countByDengji(Lunwen lunwen);
    List<Map<String, Object>> countByDepartment(Lunwen lunwen);
    List<Map<String, Object>> countByMonth(Lunwen lunwen);
    List<Map<String, Object>> countByUser(Lunwen lunwen);
}
