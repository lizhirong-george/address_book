package com.homestay.homestay.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.homestay.homestay.entity.HMenu;
import com.homestay.homestay.entity.HRole;
import com.homestay.homestay.entity.HRoleMenu;
import com.homestay.homestay.mapper.HMenuMapper;
import com.homestay.homestay.mapper.HRoleMenuMapper;
import com.homestay.homestay.service.HMenuService;
import com.homestay.homestay.service.HRoleMenuService;
import com.homestay.homestay.service.HRoleService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author LT
 * @since 2025-11-02 16:47:47
 */
@Service
public class HMenuServiceImpl extends ServiceImpl<HMenuMapper, HMenu> implements HMenuService {
//    @Resource
//    private SysMenuService sysMenuService;
    @Resource
    private HMenuMapper hMenuMapper;
    @Resource
    @Lazy
    private HRoleService hRoleService;
    @Resource
    private HRoleMenuMapper hRoleMenuMapper;
    @Resource
    private HRoleMenuService hRoleMenuService;
    @Override
    public List<HMenu> buildTreeMenu(List<HMenu> hMenuList) {
//        先排序
        hMenuList.sort(Comparator.comparing(HMenu::getOrderNum));
        List<HMenu> resultMenuList=new ArrayList<>();
        for(HMenu hMenu : hMenuList){
            // 寻找子节点
            for(HMenu e: hMenuList){
                if(e.getParentId()== hMenu.getMenuId()){
                    hMenu.getChildren().add(e);
                }
            }

            if(hMenu.getParentId()==0L){
                resultMenuList.add(hMenu);
            }
        }

        return resultMenuList;
    }

    @Override
    public List<HMenu> getAllTreeMenu() {
        LambdaQueryWrapper<HMenu> wapper = Wrappers.<HMenu>lambdaQuery();
        Set<HMenu> menuSet = new HashSet<>();
        List<HMenu> hMenuList = hMenuMapper.selectList(wapper);

        for (HMenu hMenu : hMenuList) {
            // 根据当前菜单ID查询哪些角色含有访问权限
            List<HRoleMenu> hRoleMenus = getSysRoleMenus(hMenu.getMenuId());
            //权限角色详细信息,(由于使用Ids比较便捷，故此处信息丢弃)
//            List<SysRole> sysRoles = new ArrayList<>();
            //权限角色ids
            Set<Object> roleIdsSet = new HashSet<>();

            if (!hRoleMenus.isEmpty()){
                for (HRoleMenu hRoleMenu : hRoleMenus) {
                    roleIdsSet.add(hRoleMenu.getRoleId());
//                    System.out.println("当前菜单："+sysMenu.getMenuName()+",其权限id："+sysRoleMenu.getRoleId());
//                    SysRole sysRole = sysRoleMapper.selectById(sysRoleMenu.getRoleId());
//                    if (sysRole != null){
////                        System.out.println("我是sysRole："+sysRole.getName());
//                        sysRoles.add(sysRole);
//                    }
                }
            }
//            sysMenu.setMenuHasRoles(sysRoles);
            List<Object> sysRolesIds = new ArrayList<>(roleIdsSet);
            hMenu.setMenuHasRoleIds(sysRolesIds);
            //获取权限角色ids
//            LambdaQueryWrapper<SysRoleMenu> wapper2 = Wrappers.<SysRoleMenu>lambdaQuery();
//            wapper2.eq(SysRoleMenu::getMenuId,sysMenu.getMenuId());
//            List<SysRoleMenu> sysRoleMenus = sysRoleMenuMapper.selectList(wapper2);
//            if (!sysRoleMenus.isEmpty()){
//                sysMenu.setMenuHasRoleIds();
//            }
//            wapper2.inSql(SysRoleMenu::getRoleId,"select role_id from sys_role_menu where menu_id="+sysMenu.getMenuId());
//            List<Object> objects = sysRoleMenuMapper.selectObjs(wapper2);
//            sysMenu.setMenuHasRoleIds(objects);

            menuSet.add(hMenu);
        }
        hMenuList = new ArrayList<>(menuSet);
        // 排序
        hMenuList.sort(Comparator.comparing(HMenu::getOrderNum));
        // 转菜单树
        List<HMenu> menuList = buildTreeMenu(hMenuList);
        return menuList;
    }

    @Override
    public int addOneSysMenu(HMenu hMenu) {
        LambdaQueryWrapper<HMenu> wapper = Wrappers.<HMenu>lambdaQuery();
        if (hMenu.getParentId() == 0 || "M".equals(hMenu.getMenuType())){
            //目录
//            System.out.println("我进来了，我是目录！！！！");
            hMenu.setParentId(0L);
            hMenu.setMenuType("M");
        }
//        else {
//            //非目录,
//            System.out.println("我进来了,我不是目录");
//            sysMenu.setMenuType("C");
//        }
        //根据parent_id查询条数，设置菜单默认排序为当前条数+1
        wapper.eq(HMenu::getParentId, hMenu.getParentId());
        Long count = hMenuMapper.selectCount(wapper);
        hMenu.setOrderNum(Math.toIntExact(count + 1));


        hMenu.setCreateTime(new Date());
        hMenu.setUpdateTime(new Date());
        int insert = hMenuMapper.insert(hMenu);
//        System.out.println("我是插入后的menuId："+sysMenu.getMenuId());
        //加入权限列表
        hRoleMenuService.addUpdateRoleByMenuId(hMenu.getMenuHasRoleIds(), hMenu.getMenuId());
        return insert;
    }

    @Override
    public boolean deleteOneSysMenu(Long id) {
        HMenu hMenu = hMenuMapper.selectById(id);
        //如果parent_id为0，即视为菜单目录，需先删除完其子菜单才可进行删除菜单目录操作
        if (hMenu.getParentId() == 0){
            LambdaQueryWrapper<HMenu> wapper = Wrappers.<HMenu>lambdaQuery();
            wapper.eq(HMenu::getParentId,id); //查询有多少个子菜单的parent_id是这个需要删除的id
            List<HMenu> hMenus = hMenuMapper.selectList(wapper);
//            System.out.println("sysMenus.isEmpty():"+sysMenus.isEmpty());
//            System.out.println("sysMenus.size():"+sysMenus.size());
            if (hMenus.isEmpty()){
//                System.out.println("没有子菜单，可以删除");
                hMenuMapper.deleteById(id);
                hRoleMenuMapper.delete(Wrappers.<HRoleMenu>lambdaQuery().eq(HRoleMenu::getMenuId,id));
                return true;
            }else {
//                System.out.println("有子菜单，需要先删除完子菜单再删除菜单目录");
                return false;
            }
        }
        else {
//            System.out.println("我不是目录菜单，可以删除");
            hRoleMenuMapper.delete(Wrappers.<HRoleMenu>lambdaQuery().eq(HRoleMenu::getMenuId,id));
            hMenuMapper.deleteById(id);
            return true;
        }
    }

    @Override
    public boolean updateOneSysMenu(HMenu hMenu) {
        int i = hMenuMapper.updateById(hMenu);
        //更新权限
        hRoleMenuService.addUpdateRoleByMenuId(hMenu.getMenuHasRoleIds(), hMenu.getMenuId());
        if (i>0){
            return true;
        }else {
            return false;
        }
    }

    @Override
    public boolean statusHandle(HMenu hMenu) {

        if (hMenu.getStatus() == 0){
            hMenu.setStatus(1L);
        }else {
            hMenu.setStatus(0L);
        }
        int i = hMenuMapper.updateById(hMenu);
        if (i > 0){
            return true;
        }else {
            return false;
        }
    }

    @Override
    public List<HRoleMenu> getSysRoleMenus(Long menuId) {
        LambdaQueryWrapper<HRoleMenu> wrapper = Wrappers.<HRoleMenu>lambdaQuery();
        wrapper.eq(HRoleMenu::getMenuId,menuId);
        List<HRoleMenu> hRoleMenus = hRoleMenuMapper.selectList(wrapper);
//        List<SysRoleMenu> sysRoleMenus = Collections.synchronizedList(sysRoleMenuMapper.selectList(wrapper));
        // 拿到菜单权限id，去判断sysRole权限id是否为0，即是否为启用状态，非启用状态则不显示;使用list.remove会报错，采用下面这种方式遍历
        Iterator<HRoleMenu> iterator = hRoleMenus.iterator();
        while (iterator.hasNext()){
            HRoleMenu hRoleMenu = iterator.next();
            HRole hRole = hRoleService.getById(hRoleMenu.getRoleId());
            if (hRole.getStatus() != 0){
//                sysRoleMenus.remove(sysRoleMenu);
                iterator.remove();
            }else {
                continue;
            }
        }

        return hRoleMenus;
    }

    @Override
    public List<HMenu> getParents() {
        LambdaQueryWrapper<HMenu> wapper = Wrappers.<HMenu>lambdaQuery();
        wapper.eq(HMenu::getParentId,0);
        List<HMenu> parents = hMenuMapper.selectList(wapper);
        HMenu gen = new HMenu();
        gen.setMenuId(0L);
        gen.setParentId(0L);
        gen.setMenuName("根目录");
        parents.add(gen);
        parents.sort(Comparator.comparing(HMenu::getMenuId));
        return parents;
    }
    @Override
    public List<HMenu> listSysMenuByRoleId(Long roleId) {
        List<HMenu> hMenus = new ArrayList<>();
        // 先根据role_id获取menu_id
        LambdaQueryWrapper<HRoleMenu> sysRoleMenuWrapper = Wrappers.<HRoleMenu>lambdaQuery();
        sysRoleMenuWrapper.eq(HRoleMenu::getRoleId,roleId);
        List<HRoleMenu> hRoleMenus = hRoleMenuMapper.selectList(sysRoleMenuWrapper);
        if (!hRoleMenus.isEmpty()){

            for (HRoleMenu hRoleMenu : hRoleMenus) {
                HMenu byId = hMenuMapper.selectById(hRoleMenu.getMenuId());

                hMenus.add(byId);
            }
        }

//        List<SysMenu> treeMenu = buildTreeMenu(sysMenus);
//        for (SysMenu menu : treeMenu) {
//            System.out.println("==============================");
//            System.out.println(menu.getMenuId());
//        }
        return hMenus;
    }
}
