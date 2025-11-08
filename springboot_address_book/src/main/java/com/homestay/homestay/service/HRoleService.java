package com.homestay.homestay.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.homestay.homestay.entity.HRole;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author LT
 * @since 2025-11-02 21:23:23
 */
public interface HRoleService extends IService<HRole> {

    /**
     *
     * @return 权限角色及其可访问的菜单列表
     */
    List<HRole> findRoleAndMenus();

    /**
     * 删除一个权限角色
     * @param roleId
     * @return
     */
    boolean deleteOneRole(Long roleId);


    boolean addOneRole(HRole hRole);

    boolean updateOneRole(HRole hRole);

    /**
     * 启用/禁用状态转换
     * @return
     */
    boolean statusHandle(HRole hRole);

    /**
     * 根据roleid查询该权限是否启用
     * @param roleId
     * @return
     */
    boolean checkStatus(Integer roleId);
}
