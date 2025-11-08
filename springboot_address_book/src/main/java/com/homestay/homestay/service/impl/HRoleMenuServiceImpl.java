package com.homestay.homestay.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.homestay.homestay.entity.HMenu;
import com.homestay.homestay.entity.HRoleMenu;
import com.homestay.homestay.mapper.HRoleMenuMapper;
import com.homestay.homestay.service.HRoleMenuService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author LT
 * @since 2025-11-02 16:45:21
 */
@Service
public class HRoleMenuServiceImpl extends ServiceImpl<HRoleMenuMapper, HRoleMenu> implements HRoleMenuService {
    @Resource
    private HRoleMenuMapper hRoleMenuMapper;

    @Override
    public int addUpdateRoleByMenuId(List MenuHasRoleIds, Long menuId) {
        int res = 0;
        LambdaQueryWrapper<HRoleMenu> wrapper = Wrappers.<HRoleMenu>lambdaQuery();
        //新增菜单时选择的对应角色权限
        if(!MenuHasRoleIds.isEmpty()){
            //判断新增or修改操作
            wrapper.eq(HRoleMenu::getMenuId,menuId);
            List<HRoleMenu> hRoleMenus = hRoleMenuMapper.selectList(wrapper);
            if (hRoleMenus.isEmpty()){
                //为空，新增操作
                //取出前端传回的roleIds,在sys_role_menu表中插入数据
                for (Object roleId : MenuHasRoleIds) {
                    HRoleMenu hRoleMenu = new HRoleMenu();
                    hRoleMenu.setRoleId(Long.valueOf(String.valueOf(roleId)));
                    hRoleMenu.setMenuId(menuId);
//                System.out.println("addOneSysMenu中新增的MenuHasRoleIds："+MenuHasRoleIds);
                    res += hRoleMenuMapper.insert(hRoleMenu);
                }
            }else {
                //不为空，更新操作,先根据menuid删除，再重新添加
//                System.out.println("更新role_menu");
                wrapper.eq(HRoleMenu::getMenuId,menuId);
                hRoleMenuMapper.delete(wrapper);
                addUpdateRoleByMenuId(MenuHasRoleIds,menuId);
            }

        }
        return res;
    }

    @Override
    public int addUpdateRoleByRoleId(Long roleId, List<HMenu> menus) {
        int res = 0;
        LambdaQueryWrapper<HRoleMenu> wrapper = Wrappers.<HRoleMenu>lambdaQuery();
        if (!menus.isEmpty()){
            //判断新增or修改操作
            List<HRoleMenu> hRoleMenus = hRoleMenuMapper.selectList(wrapper.eq(HRoleMenu::getRoleId, roleId));
            if (hRoleMenus.isEmpty()){
                // 查询不到则为新增操作
                for (HMenu menu : menus) {
                    //如果选中的是子菜单，其应有父级菜单,这里帮忙插入一下
                    if (menu.getParentId() != 0){
                        boolean b = this.checkRoleMenu(menu.getParentId(),roleId);
                        if (b==false){//如果没有父级id的记录，那么这里插入一下
                            HRoleMenu hRoleMenu = new HRoleMenu();
                            hRoleMenu.setRoleId(roleId);
                            hRoleMenu.setMenuId(menu.getParentId());
                            res += hRoleMenuMapper.insert(hRoleMenu);

                        }
                    }
                    HRoleMenu hRoleMenu = new HRoleMenu();
                    hRoleMenu.setRoleId(roleId);
                    hRoleMenu.setMenuId(menu.getMenuId());
                    res += hRoleMenuMapper.insert(hRoleMenu);
                }
            }else {
                // 不为空，视为更新操作
                hRoleMenuMapper.delete(wrapper.eq(HRoleMenu::getRoleId,roleId));
                addUpdateRoleByRoleId(roleId,menus);
            }
        }
        return res;
    }

    @Override
    public int deleteByRoleId(Long roleId) {
        LambdaQueryWrapper<HRoleMenu> wrapper = Wrappers.<HRoleMenu>lambdaQuery();
        wrapper.eq(HRoleMenu::getRoleId,roleId);
        int delete = hRoleMenuMapper.delete(wrapper);
        return delete;
    }

    /**
     * 检查rolemenu是否已存在
     * @param parentId
     * @param roleId
     * @return true：已存在，false：不存在
     */
    public boolean checkRoleMenu(Long parentId,Long roleId){
        LambdaQueryWrapper<HRoleMenu> wrapper = Wrappers.<HRoleMenu>lambdaQuery();
        wrapper.eq(HRoleMenu::getMenuId,parentId);
        List<HRoleMenu> list = this.list(wrapper);
        if (list.isEmpty()){
            return false;
        }else {
            for (HRoleMenu hRoleMenu : list) {
                if (hRoleMenu.getRoleId() == roleId){
                    return true;
                }else {
                    continue;
                }
            }
        }
       return false;
    }
}
