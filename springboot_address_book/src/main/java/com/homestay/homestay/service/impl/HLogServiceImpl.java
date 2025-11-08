package com.homestay.homestay.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.homestay.homestay.entity.HLogEntity;
import com.homestay.homestay.mapper.HLogMapper;
import com.homestay.homestay.service.HLogService;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author LT
 * @since 2025-11-24 15:22:30
 */
@Service
public class HLogServiceImpl extends ServiceImpl<HLogMapper, HLogEntity> implements HLogService {


    @Override
    public void saveSysLog(HLogEntity entity) {
        this.save(entity);
    }

    /**
     * 获取当前登录用户的登录日志
     *
     * @param pageNum
     * @param pageSize
     * @return
     */
    @Override
    public Page<HLogEntity> getLoginLog(Integer pageNum, Integer pageSize) {
        Object loginId = StpUtil.getLoginIdDefaultNull();
//        Object loginId = "10001";
        if (loginId != null){
            LambdaQueryWrapper<HLogEntity> wrapper = Wrappers.<HLogEntity>lambdaQuery();
            wrapper.eq(HLogEntity::getOperatorId,Long.valueOf(loginId.toString())).and(w -> w.eq(HLogEntity::getUri,"/sys/user/login"));
//            List<SysLogEntity> list = this.list(wrapper);
//            list.sort(Comparator.comparing(SysLogEntity::getId).reversed()); //倒排序
            Page<HLogEntity> page = this.page(new Page<>(pageNum, pageSize), wrapper.orderByDesc(HLogEntity::getId));
            return page;
        }else {
            return null;
        }
    }

    /**
     * 获取前端当前登录用户的登录日志
     *
     * @param pageNum
     * @param pageSize
     * @return
     */
    @Override
    public Page<HLogEntity> frontLoginLog(Integer pageNum, Integer pageSize) {
        Object loginId = StpUtil.getLoginIdDefaultNull();
        if (loginId != null){
            LambdaQueryWrapper<HLogEntity> wrapper = Wrappers.<HLogEntity>lambdaQuery();
            wrapper.eq(HLogEntity::getOperatorId,Long.valueOf(loginId.toString())).and(w -> w.eq(HLogEntity::getUri,"/h/user/login"));
            Page<HLogEntity> page = this.page(new Page<>(pageNum, pageSize), wrapper.orderByDesc(HLogEntity::getId));
            return page;
        }else {
            return null;
        }
    }


}
