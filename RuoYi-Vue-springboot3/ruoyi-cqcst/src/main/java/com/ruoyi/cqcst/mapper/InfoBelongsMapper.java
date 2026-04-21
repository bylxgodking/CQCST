package com.ruoyi.cqcst.mapper;

import java.util.List;
import com.ruoyi.cqcst.domain.InfoBelong;
import org.apache.ibatis.annotations.Param;


public interface InfoBelongsMapper {

    public int deleteInfoBelongsByInfoIds(@Param("tableName") String tableName, @Param("infoIds") Long[] infoIds);

    public int batchInfoBelongs(List<InfoBelong> infoBelongsList);

    public int deleteInfoBelongsByInfoId(@Param("tableName") String tableName, @Param("infoId") Long infoId);
}
