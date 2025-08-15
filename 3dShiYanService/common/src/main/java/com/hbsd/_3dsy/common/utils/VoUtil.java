package com.hbsd._3dsy.common.utils;

import cn.hutool.core.bean.BeanUtil;
import com.hbsd._3dsy.sys.entity.Permission;
import com.hbsd._3dsy.sys.vo.MenuVo;

/**
 * @author Exrick
 */
public class VoUtil {

    public static MenuVo permissionToMenuVo(Permission p) {
        MenuVo menuVo = new MenuVo();
        BeanUtil.copyProperties(p, menuVo);
        return menuVo;
    }
}
