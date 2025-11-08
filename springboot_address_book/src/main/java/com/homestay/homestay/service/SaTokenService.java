package com.homestay.homestay.service;

import java.util.List;

/**
 * @author:  LT
 * @date:  2024/7/1 18:01
 * @version: 1.0
 * @Description: 
 */
public interface SaTokenService {
    /**
     *
     * @param userId
     * @return 权限列表集合
     */
    List getPermissionStr(Integer userId);

    /**
     *
     * @param userId
     * @return 权限角色
     */
    List getRoleList(Integer userId);


}
