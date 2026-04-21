package com.ruoyi.cqcst.service.impl;

import com.ruoyi.cqcst.domain.UserVo;
import com.ruoyi.cqcst.mapper.UserMapper;
import com.ruoyi.cqcst.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<UserVo> selectUserVoList() {
        return userMapper.selectUserVoList();
    }

    @Override
    public List<UserVo> selectUserVoListByName(String name) {
        return userMapper.selectUserVoListByName(name);
    }

    @Override
    public List<UserVo> selectUserVoListByIds(List<Long> userIds) {
        return userMapper.selectUserVoListByIds(userIds);
    }
}
