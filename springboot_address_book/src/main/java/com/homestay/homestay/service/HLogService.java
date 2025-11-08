package com.homestay.homestay.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.homestay.homestay.entity.HLogEntity;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author LT
 * @since 2025-11-24 15:22:30
 */
public interface HLogService extends IService<HLogEntity> {
    /**
     * 保存日志
     * @param entity
     */
    void saveSysLog(HLogEntity entity);

    /**
     * 获取当前登录用户的登录日志
     * @return
     */
    Page<HLogEntity> getLoginLog(Integer pageNum, Integer pageSize);

    /**
     * 获取前端当前登录用户的登录日志
     * @param pageNum
     * @param pageSize
     * @return
     */
    Page<HLogEntity> frontLoginLog(Integer pageNum, Integer pageSize);
}
