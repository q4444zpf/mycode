package com.hbsd._3dsy.t.service;

import com.hbsd._3dsy.t.entity.Dict;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
public interface IDictService extends IService<Dict> {

    /**
     * 排序获取全部
     * @return
     */
    List<Dict> findAllOrderBySortOrder();

    /**
     * 通过type获取
     * @param type
     * @return
     */
    Dict findByType(String type);

    /**
     * 模糊搜索
     * @param key
     * @return
     */
    List<Dict> findByTitleOrTypeLike(String key);

    /**
     * 模糊搜索
     * @param description
     * @return
     */
    List<Dict> findByDescription(String description);
}
