package com.homestay.homestay.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.homestay.homestay.common.Res;
import com.homestay.homestay.entity.HRole;
import com.homestay.homestay.service.HRoleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;


/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author LT
 * @since 2025-11-02 21:23:23
 */

@RestController
@RequestMapping("/sys/role")
public class HRoleController {
    @Resource
    private HRoleService hRoleService;

    /**
     * @return 获取权限角色列表
     */
    @GetMapping
    public Res<?> findRoleList() {

        LambdaQueryWrapper<HRole> wrapper = Wrappers.<HRole>lambdaQuery().eq(HRole::getStatus, 0);
        List<HRole> list = hRoleService.list(wrapper);
        return Res.success(list);

    }

    /**
     * @return 获取权限角色列表和该权限的菜单
     */
    @GetMapping("/roleAndMenus")
    public Res<?> findRoleAndMenus() {
//        if (StpUtil.hasRole("admin")) { //是否为admin权限
//            List<SysRole> list = sysRoleService.findRoleAndMenus();
//            return Res.success(list);
//        } else {
//            return Res.error("-1", "无权限");
//        }
        List<HRole> list = hRoleService.findRoleAndMenus();
        return Res.success(list);
    }

    /**
     * 新增角色
     */
    @PostMapping
    public Res<?> addMenu(@RequestBody HRole hRole) {
        boolean b = hRoleService.addOneRole(hRole);
        if (b) {
            return Res.success();
        } else {
            return Res.error("-1", "添加失败");
        }
//        System.out.println(sysRole);
//        return Res.success(sysRole);
    }

    /**
     * 修改角色
     */
    @PutMapping
    public Res<String> updateMenu(@RequestBody HRole hRole) {

        boolean b = hRoleService.updateOneRole(hRole);
        if (b) {
            return Res.success();
        } else {
            return Res.error("-1", "更新失败");
        }
    }

    /**
     * 删除角色
     */
    @DeleteMapping("/{id}")
    public Res<?> deleteMenu(@PathVariable Long id) {
        boolean b = hRoleService.deleteOneRole(id);
        if (b) {
            return Res.success();
        } else {
            return Res.error("-1", "删除失败,删除角色之前需要先清空其下用户");
        }
    }

    /**
     * 状态切换控制
     */
    @PutMapping("/status")
    public Res<String> statusHandle(@RequestBody HRole hRole) {
        boolean b = hRoleService.statusHandle(hRole);
        if (b) {
            return Res.success();
        } else {
            return Res.error("-1", "切换失败");
        }
    }
}

