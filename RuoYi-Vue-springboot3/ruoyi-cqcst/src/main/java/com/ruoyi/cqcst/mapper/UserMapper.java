package com.ruoyi.cqcst.mapper;

import com.ruoyi.cqcst.domain.UserVo;

import java.util.List;


public interface UserMapper {
    public List<UserVo> selectUserVoList();

    public List<UserVo> selectUserVoListByName(String name);

    public List<UserVo> selectUserVoListByIds(List<Long> userIds);
}
