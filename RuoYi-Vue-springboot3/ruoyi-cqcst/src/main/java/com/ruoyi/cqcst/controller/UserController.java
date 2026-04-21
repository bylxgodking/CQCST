package com.ruoyi.cqcst.controller;

import com.ruoyi.cqcst.domain.UserVo;
import com.ruoyi.cqcst.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cqcst/user")
public class UserController {

    @Autowired
    private IUserService userService;

    @GetMapping("/list")
    public List<UserVo> list(@RequestParam(required = false) String name) {
        if (name != null && !name.isEmpty()) {
            return userService.selectUserVoListByName(name);
        }
        return userService.selectUserVoList();
    }

    @GetMapping("/listByIds")
    public List<UserVo> listByIds(@RequestParam List<Long> userIds) {
        return userService.selectUserVoListByIds(userIds);
    }
}