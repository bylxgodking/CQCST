package com.ruoyi.cqcst.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.InfoBelongScope;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.cqcst.domain.InfoBelong;
import com.ruoyi.cqcst.domain.UserVo;
import com.ruoyi.cqcst.domain.Xuekejingsai;
import com.ruoyi.cqcst.domain.XuekejingsaiTemplate;
import com.ruoyi.cqcst.mapper.InfoBelongsMapper;
import com.ruoyi.cqcst.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cqcst.mapper.XuekejingsaiMapper;
import com.ruoyi.cqcst.service.IXuekejingsaiService;

/**
 * 学科竞赛Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-12
 */
@Service
public class XuekejingsaiServiceImpl implements IXuekejingsaiService {
    @Autowired
    private XuekejingsaiMapper xuekejingsaiMapper;
    @Autowired
    private InfoBelongsMapper infoBelongsMapper;
    @Autowired
    private IUserService userService;
    private static final String tableName = "xuekejingsai";

    /**
     * 查询学科竞赛
     *
     * @param id 学科竞赛主键
     * @return 学科竞赛
     */
    @Override
    public Xuekejingsai selectXuekejingsaiById(Long id) {
        return xuekejingsaiMapper.selectXuekejingsaiById(id);
    }

    /**
     * 查询学科竞赛列表
     *
     * @param xuekejingsai 学科竞赛
     * @return 学科竞赛
     */
    @Override
    @InfoBelongScope(tableName = "xuekejingsai")
    public List<Xuekejingsai> selectXuekejingsaiList(Xuekejingsai xuekejingsai) {
        return xuekejingsaiMapper.selectXuekejingsaiList(xuekejingsai);
    }

    /**
     * 新增学科竞赛
     *
     * @param entity 学科竞赛
     * @return 结果
     */
    @Override
    public int insertEntity(Xuekejingsai entity) {
        entity.setCreateTime(DateUtils.getNowDate());
        entity.setBelongsTech(JSON.toJSONString(entity.getBelongListTech()));
        entity.setBelongsStu(JSON.toJSONString(entity.getBelongListStu()));
        int rows = xuekejingsaiMapper.insertXuekejingsai(entity);
        insertInfoBelongs(entity.getId(), entity.getBelongListTech());
        insertInfoBelongs(entity.getId(), entity.getBelongListStu());
        return rows;
    }

    private void insertInfoBelongs(long infoId, List<InfoBelong> infoBelongsList) {
        if (StringUtils.isNotNull(infoBelongsList)) {
            List<InfoBelong> list = new ArrayList<InfoBelong>();
            for (InfoBelong item : infoBelongsList) {
                item.setTablename(tableName);
                item.setInfoId(infoId);
                list.add(item);
            }
            if (!list.isEmpty()) {
                infoBelongsMapper.batchInfoBelongs(list);
            }
        }
    }

    private void deleteInfoBelongsByInfoIds(Long[] infoIds) {
        if (!SecurityUtils.isAdmin()) {
            for (Long id : infoIds) {
                Xuekejingsai existingXuekejingsai = xuekejingsaiMapper.selectXuekejingsaiById(id);
                if (existingXuekejingsai != null && existingXuekejingsai.getCheckFlag() != 0) {
                    throw new ServiceException("已审核，不能删除");
                }
            }
        }
        infoBelongsMapper.deleteInfoBelongsByInfoIds(tableName, infoIds);
    }

    private void deleteInfoBelongsByInfoId(Long infoId) {
        if (!SecurityUtils.isAdmin()) {
            Xuekejingsai existingXuekejingsai = xuekejingsaiMapper.selectXuekejingsaiById(infoId);
            if (existingXuekejingsai != null && existingXuekejingsai.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能删除");
            }
        }
        infoBelongsMapper.deleteInfoBelongsByInfoId(tableName, infoId);
    }

    /**
     * 修改学科竞赛
     *
     * @param xuekejingsai 学科竞赛
     * @return 结果
     */
    @Override
    public int updateEntity(Xuekejingsai xuekejingsai) {
        if (!SecurityUtils.isAdmin()) {
            Xuekejingsai existingXuekejingsai = xuekejingsaiMapper.selectXuekejingsaiById(xuekejingsai.getId());
            if (existingXuekejingsai != null && existingXuekejingsai.getCheckFlag() != 0) {
                throw new ServiceException("已审核，不能修改");
            }
        }
        deleteInfoBelongsByInfoId(xuekejingsai.getId());
        insertInfoBelongs(xuekejingsai.getId(), xuekejingsai.getBelongListTech());
        insertInfoBelongs(xuekejingsai.getId(), xuekejingsai.getBelongListStu());
        xuekejingsai.setUpdateTime(DateUtils.getNowDate());
        xuekejingsai.setBelongsStu(JSON.toJSONString(xuekejingsai.getBelongListStu()));
        xuekejingsai.setBelongsTech(JSON.toJSONString(xuekejingsai.getBelongListTech()));
        return xuekejingsaiMapper.updateXuekejingsai(xuekejingsai);
    }

    /**
     * 批量删除学科竞赛
     *
     * @param ids 需要删除的学科竞赛主键
     * @return 结果
     */
    @Override
    public int deleteXuekejingsaiByIds(Long[] ids) {
        deleteInfoBelongsByInfoIds(ids);
        return xuekejingsaiMapper.deleteXuekejingsaiByIds(ids);
    }

    /**
     * 删除学科竞赛信息
     *
     * @param id 学科竞赛主键
     * @return 结果
     */
    @Override
    public int deleteXuekejingsaiById(Long id) {
        deleteInfoBelongsByInfoId(id);
        return xuekejingsaiMapper.deleteXuekejingsaiById(id);
    }


    @Override
    public List<XuekejingsaiTemplate> importFormExcel(List<XuekejingsaiTemplate> importList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(importList) || importList.isEmpty()) {
            throw new ServiceException("导入数据不能为空！");
        }
        List<XuekejingsaiTemplate> failList = new ArrayList<>();
        List<UserVo> userVoList = userService.selectUserVoList();

        Map<String, UserVo> usernameMap = userVoList.stream()
                .collect(Collectors.toMap(UserVo::getUsername, v -> v));

        Map<String, List<UserVo>> nameMap = userVoList.stream()
                .collect(Collectors.groupingBy(UserVo::getName));

        userVoList.clear();
        String regex = "^\\d+[a-zA-Z]*\\d$";

        for (var item : importList) {
            List<InfoBelong> stuBelongs = new ArrayList<>();
            List<InfoBelong> techBelongs = new ArrayList<>();
            boolean flag = true;
            flag = flag && belongProcessStu(item, item.getStu1(), 1, nameMap, usernameMap, regex, stuBelongs);
            flag = flag && belongProcessStu(item, item.getStu2(), 2, nameMap, usernameMap, regex, stuBelongs);
            flag = flag && belongProcessStu(item, item.getStu3(), 3, nameMap, usernameMap, regex, stuBelongs);
            flag = flag && belongProcessStu(item, item.getStu4(), 4, nameMap, usernameMap, regex, stuBelongs);
            flag = flag && belongProcessStu(item, item.getStu5(), 5, nameMap, usernameMap, regex, stuBelongs);
            flag = flag && belongProcessStu(item, item.getStu6(), 6, nameMap, usernameMap, regex, stuBelongs);
            belongProcessTech(item, item.getTech1(), 1, nameMap, usernameMap, regex, techBelongs);
            belongProcessTech(item, item.getTech2(), 2, nameMap, usernameMap, regex, techBelongs);
            belongProcessTech(item, item.getTech3(), 3, nameMap, usernameMap, regex, techBelongs);

            if (flag && !stuBelongs.isEmpty()) {
                Xuekejingsai xuekejingsai = new Xuekejingsai();
                xuekejingsai.setCreateBy(operName);
                xuekejingsai.setCreateTime(DateUtils.getNowDate());
                xuekejingsai.setLeixing(item.getLeixing());
                xuekejingsai.setJibie(item.getJibie());
                xuekejingsai.setJingsaimingcheng(item.getJingsaimingcheng());
                xuekejingsai.setJiangxiangmingcheng(item.getJiangxiangmingcheng());
                xuekejingsai.setBanjiangdanwei(item.getBanjiangdanwei());
                xuekejingsai.setRiqi(item.getRiqi());
                xuekejingsai.setBeizhu(item.getBeizhu());
                xuekejingsai.setBelongsStu(JSON.toJSONString(stuBelongs));
                xuekejingsai.setBelongsTech(JSON.toJSONString(techBelongs));
                xuekejingsaiMapper.insertXuekejingsai(xuekejingsai);
                insertInfoBelongs(xuekejingsai.getId(), stuBelongs);
                insertInfoBelongs(xuekejingsai.getId(), techBelongs);
            } else {
                failList.add(item);
            }
        }
        return failList;
    }

    private boolean belongProcessStu(XuekejingsaiTemplate item, String nameOrUsername, int belongNum,
                                     Map<String, List<UserVo>> nameMap, Map<String, UserVo> usernameMap,
                                     String regex, List<InfoBelong> itemBelongs) {
        InfoBelong belong = null;
        String msg;
        if (StringUtils.isEmpty(nameOrUsername)) {
            msg = "缺少";
        } else {
            if (nameOrUsername.matches(regex)) {
                var userVo = usernameMap.get(nameOrUsername);
                if (userVo == null) {
                    msg = "工号或学号不存在";
                } else {
                    belong = new InfoBelong();
                    belong.setUserId(userVo.getUserId());
                    belong.setUsername(userVo.getUsername());
                    belong.setName(userVo.getName());
                    belong.setDeptId(userVo.getDeptId());
                    belong.setClazz(userVo.getClazz());
                    msg = "success";
                }
            } else {
                var groupItems = nameMap.get(nameOrUsername);
                msg = groupItems == null ? "姓名不存在" : groupItems.size() > 1 ? "姓名重名，请使用工号或学号" : "success";
                if ("success".equals(msg)) {
                    var userVo = groupItems.get(0);
                    belong = new InfoBelong();
                    belong.setUserId(userVo.getUserId());
                    belong.setUsername(userVo.getUsername());
                    belong.setName(userVo.getName());
                    belong.setDeptId(userVo.getDeptId());
                    belong.setClazz(userVo.getClazz());
                } else {
                    belong = new InfoBelong();
                    belong.setName(nameOrUsername);
                }
            }
        }
        if (!"success".equals(msg)) {
            switch (belongNum) {
                case 1: item.setStu1(item.getStu1() + msg); break;
                case 2: item.setStu2(item.getStu2() + msg); break;
                case 3: item.setStu3(item.getStu3() + msg); break;
                case 4: item.setStu4(item.getStu4() + msg); break;
                case 5: item.setStu5(item.getStu5() + msg); break;
                case 6: item.setStu6(item.getStu6() + msg); break;
            }
        }
        if (belong != null) {
            belong.setSort(belongNum);
            itemBelongs.add(belong);
        }
        return "缺少".equals(msg) || belong != null;
    }

    private void belongProcessTech(XuekejingsaiTemplate item, String nameOrUsername, int belongNum,
                                   Map<String, List<UserVo>> nameMap, Map<String, UserVo> usernameMap,
                                   String regex, List<InfoBelong> itemBelongs) {
        if (StringUtils.isEmpty(nameOrUsername)) {
            return;
        }
        InfoBelong belong = null;
        if (nameOrUsername.matches(regex)) {
            var userVo = usernameMap.get(nameOrUsername);
            if (userVo != null) {
                belong = new InfoBelong();
                belong.setUserId(userVo.getUserId());
                belong.setUsername(userVo.getUsername());
                belong.setName(userVo.getName());
                belong.setDeptId(userVo.getDeptId());
            }
        } else {
            var groupItems = nameMap.get(nameOrUsername);
            if (groupItems != null && groupItems.size() == 1) {
                var userVo = groupItems.get(0);
                belong = new InfoBelong();
                belong.setUserId(userVo.getUserId());
                belong.setUsername(userVo.getUsername());
                belong.setName(userVo.getName());
                belong.setDeptId(userVo.getDeptId());
            } else {
                belong = new InfoBelong();
                belong.setName(nameOrUsername);
            }
        }
        if (belong != null) {
            belong.setSort(belongNum);
            itemBelongs.add(belong);
        }
    }

    @Override
    public int checkXuekejingsaiById(Long id, Integer checkFlag) {
        return xuekejingsaiMapper.checkXuekejingsaiById(id, checkFlag);
    }

    @Override
    public int checkXuekejingsaiByIds(Long[] ids, Integer checkFlag) {
        return xuekejingsaiMapper.checkXuekejingsaiByIds(ids, checkFlag);
    }
}
