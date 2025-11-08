package com.homestay.homestay.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.homestay.homestay.entity.HMenu;
import com.homestay.homestay.entity.HRole;
import com.homestay.homestay.entity.SysUser;
import com.homestay.homestay.mapper.HRoleMapper;
import com.homestay.homestay.mapper.SysUserMapper;
import com.homestay.homestay.service.HMenuService;
import com.homestay.homestay.service.HRoleMenuService;
import com.homestay.homestay.service.HRoleService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author LT
 * @since 2025-11-02 21:23:23
 */
@Service
public class HRoleServiceImpl extends ServiceImpl<HRoleMapper, HRole> implements HRoleService {

    @Resource
    private HMenuService hMenuService;
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    @Lazy
    private HRoleMenuService hRoleMenuService;

    //    @Resource
//    private SysRoleMapper sysRoleMapper;
    @Override
    public List<HRole> findRoleAndMenus() {
        List<HRole> hRoles = this.list();
        if (!hRoles.isEmpty()) {
            for (HRole hRole : hRoles) {
//                sysRole.setRoleMenus(sysMenuService.listSysMenuByRoleId(sysRole.getId()));
                List<HMenu> hMenus = hMenuService.listSysMenuByRoleId(hRole.getId());
                if (!hMenus.isEmpty()){
                    //角色含有的菜单ids
                    List<Object> sysMenuIds = new ArrayList<>();
                    for (HMenu hMenu : hMenus) {
                        if (hMenu.getParentId() == 0){
                            // 这里因为前端Tree接收到父id会默认全选，所以不返回给前端parentId为0的
                            continue;
                        }
                        sysMenuIds.add(hMenu.getMenuId());
                    }
                    hRole.setRoleHasMenuIds(sysMenuIds);
                }
            }
        }

        return hRoles;
    }

    @Override
    public boolean deleteOneRole(Long roleId) {
        List<SysUser> sysUsers = sysUserMapper.selectList(Wrappers.<SysUser>lambdaQuery().eq(SysUser::getRole, roleId));
        if (!sysUsers.isEmpty()) {
            System.out.println("该权限下有用户，需先清空该权限下的用户");
            return false;
        }
        // 删除角色
        boolean b = this.removeById(roleId);
        // 删除角色权限菜单
        hRoleMenuService.deleteByRoleId(roleId);
        return b;
    }

    @Override
    public boolean addOneRole(HRole hRole) {
        // 新增一个role
        hRole.setCreateTime(new Date());
        boolean save = this.save(hRole);
        // 添加其授权菜单
        if (hRole.getRoleMenus() != null && !hRole.getRoleMenus().isEmpty()) {
            hRoleMenuService.addUpdateRoleByRoleId(hRole.getId(), hRole.getRoleMenus());
        }
        return save;
    }

    @Override
    public boolean updateOneRole(HRole hRole) {
        hRole.setUpdateTime(new Date());
        // 更新一个role
        boolean b = this.updateById(hRole);
        // 更新其授权菜单
        if (hRole.getRoleMenus() != null && !hRole.getRoleMenus().isEmpty()) {
            hRoleMenuService.addUpdateRoleByRoleId(hRole.getId(), hRole.getRoleMenus());
        }
        return b;
    }

    @Override
    public boolean statusHandle(HRole hRole) {
        if (hRole.getStatus() == 0) {
            hRole.setStatus(1L);
        } else {
            hRole.setStatus(0L);
        }
        boolean b = this.updateById(hRole);
        return b;
    }

    /**
     * 根据roleid查询该权限是否启用
     *
     * @param roleId
     * @return
     */
    @Override
    public boolean checkStatus(Integer roleId) {
        LambdaQueryWrapper<HRole> wrapper = Wrappers.<HRole>lambdaQuery().eq(HRole::getId, roleId);
//        System.out.println(roleId);
        HRole hRole = this.getOne(wrapper);
        if (hRole.getStatus() == 0){
            return true;
        }else {
            return false;
        }
    }
}
