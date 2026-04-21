package com.ruoyi.cqcst.service.impl;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.cqcst.domain.*;
import com.ruoyi.cqcst.mapper.InfoBelongsMapper;
import com.ruoyi.cqcst.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 通用导入服务（泛型 + 基类，无反射）
 * T: 模板类（extends BaseImport）
 * D: 实体类（Peixun/Rongyu）
 */
@Service
public abstract class BaseImportService<T extends BaseImport, D extends BaseBelongEentity> {

    @Autowired
    private InfoBelongsMapper infoBelongsMapper;

    @Autowired
    IUserService userService;

    public List<T> importFormExcel(
            List<T> importList,
            String operName,
            Class<D> entityClass
    ) throws Exception{
        if (importList == null || importList.isEmpty()) {
            throw new ServiceException("导入数据不能为空！");
        }

        List<T> failList = new ArrayList<>();
        List<UserVo> userVoList = userService.selectUserVoList();

        Map<String, UserVo> usernameMap = userVoList.stream()
                .collect(Collectors.toMap(UserVo::getUsername, v -> v));

        Map<String, List<UserVo>> nameMap = userVoList.stream()
                .collect(Collectors.groupingBy(UserVo::getName));

        userVoList.clear();
        String regex = "^\\d+[a-zA-Z]*\\d$";

        for (var item : importList) {
            List<InfoBelong> itemBelongs = new ArrayList<>();
            boolean flag = true;
            flag = flag && belongProcess(item, item.getBelong1(), 1, nameMap, usernameMap, regex, itemBelongs);
            flag = flag && belongProcess(item, item.getBelong2(), 2, nameMap, usernameMap, regex, itemBelongs);
            flag = flag && belongProcess(item, item.getBelong3(), 3, nameMap, usernameMap, regex, itemBelongs);
            flag = flag && belongProcess(item, item.getBelong4(), 4, nameMap, usernameMap, regex, itemBelongs);
            flag = flag && belongProcess(item, item.getBelong5(), 5, nameMap, usernameMap, regex, itemBelongs);
            flag = flag && belongProcess(item, item.getBelong6(), 6, nameMap, usernameMap, regex, itemBelongs);
            if (flag && !itemBelongs.isEmpty()) {
                D entity = entityClass.getDeclaredConstructor().newInstance();
                BeanUtils.copyProperties(item, entity);
                entity.setBelongList(itemBelongs);
                insertEntity(entity);
            } else
                failList.add(item);
        }
        return failList;
    }

    // 原有归属处理逻辑
    protected boolean belongProcess(
            T item,
            String belongValue,
            int belongNum,
            Map<String, List<UserVo>> nameMap,
            Map<String, UserVo> usernameMap,
            String regex,
            List<InfoBelong> belongs
    ) {
        InfoBelong belong = null;
        String msg;
        if (StringUtils.isEmpty(belongValue))
            msg = "缺少";
        else {
            // 根据工号或学号查找
            if (belongValue.matches(regex)) {
                var userVo = usernameMap.get(belongValue);
                if (userVo == null) {
                    msg = "工号或学号不存在";
                } else {
                    belong = new InfoBelong();
                    BeanUtils.copyProperties(userVo, belong);
                    msg = "success";
                }
            } else {
                // 根据姓名查找
                var groupItems = nameMap.get(belongValue);
                msg = groupItems == null ? "姓名不存在" : groupItems.size() > 1 ? "姓名重名，请使用工号或学号" : "success";
                if ("success".equals(msg)) {
                    var userVo = groupItems.get(0);
                    belong = new InfoBelong();
                    BeanUtils.copyProperties(userVo, belong);
                } else {
                    // 临时数据导入【本来是应当要报用户不存在的】
                    belong = new InfoBelong();
                    belong.setName(belongValue);
                }
            }
        }
        if (!"success".equals(msg)) {
            switch (belongNum) {
                case 1:
                    item.setBelong1(item.getBelong1() + msg);
                    break;
                case 2:
                    item.setBelong2(item.getBelong2() + msg);
                    break;
                case 3:
                    item.setBelong3(item.getBelong3() + msg);
                    break;
                case 4:
                    item.setBelong4(item.getBelong4() + msg);
                    break;
                case 5:
                    item.setBelong5(item.getBelong5() + msg);
                    break;
                case 6:
                    item.setBelong6(item.getBelong6() + msg);
                    break;
            }
        }
        if (belong != null) {
            belong.setSort(belongNum);
            belongs.add(belong);
        }

        return "缺少".equals(msg) || belong != null;
    }

    // 子类实现：插入实体
    protected abstract int insertEntity(D entity);

    public void deleteInfoBelongsByInfoIds(String tableName, Long[] infoIds) {
        infoBelongsMapper.deleteInfoBelongsByInfoIds(tableName, infoIds);
    }

    public void deleteInfoBelongsByInfoId(String tableName, Long infoId) {
        infoBelongsMapper.deleteInfoBelongsByInfoId(tableName, infoId);
    }

    public void insertInfoBelongs(String tableName, long infoId, List<InfoBelong> infoBelongsList) {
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
}