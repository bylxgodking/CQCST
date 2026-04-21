package com.ruoyi.cqcst.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.cqcst.domain.Lunwen;
import org.apache.ibatis.annotations.Param;

/**
 * 论文Mapper接口
 *
 * @author ruoyi
 * @date 2026-03-11
 */
public interface LunwenMapper {
    /**
     * 查询论文
     *
     * @param id 论文主键
     * @return 论文
     */
    public Lunwen selectLunwenById(Long id);

    /**
     * 查询论文列表
     *
     * @param lunwen 论文
     * @return 论文集合
     */
    public List<Lunwen> selectLunwenList(Lunwen lunwen);

    /**
     * 新增论文
     *
     * @param lunwen 论文
     * @return 结果
     */
    public int insertLunwen(Lunwen lunwen);

    /**
     * 修改论文
     *
     * @param lunwen 论文
     * @return 结果
     */
    public int updateLunwen(Lunwen lunwen);

    /**
     * 删除论文
     *
     * @param id 论文主键
     * @return 结果
     */
    public int deleteLunwenById(Long id);

    /**
     * 批量删除论文
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLunwenByIds(Long[] ids);

    /**
     * 审核论文
     * 
     * @param id 论文主键
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkLunwenById(@Param("id") Long id, @Param("checkFlag") Integer checkFlag);

    /**
     * 批量审核论文
     * 
     * @param ids 需要审核的数据主键集合
     * @param checkFlag 审核标志
     * @return 结果
     */
    public int checkLunwenByIds(@Param("ids") Long[] ids, @Param("checkFlag") Integer checkFlag);

    // 论文方向
    List<Map<String, Object>> countByFangxiang(Lunwen lunwen);

    // 论文等级
    List<Map<String, Object>> countByDengji(Lunwen lunwen);

    // 归属系部
    List<Map<String, Object>> countByDepartment(Lunwen lunwen);

    // 发表月份
    List<Map<String, Object>> countByMonth(Lunwen lunwen);

    // 个人成果统计
    List<Map<String, Object>> countByUser(Lunwen lunwen);
}
