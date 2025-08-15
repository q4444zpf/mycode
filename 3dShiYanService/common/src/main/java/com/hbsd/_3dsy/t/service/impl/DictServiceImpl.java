package com.hbsd._3dsy.t.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.hbsd._3dsy.t.entity.Dict;
import com.hbsd._3dsy.t.mapper.DictMapper;
import com.hbsd._3dsy.t.service.IDictService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@Service
public class DictServiceImpl extends ServiceImpl<DictMapper, Dict> implements IDictService {
    @Resource
    private DictMapper dictMapper;

    @Override
    public List<Dict> findAllOrderBySortOrder() {
        return dictMapper.selectList(new QueryWrapper<Dict>().orderByAsc("sort_order"));
    }

    @Override
    public Dict findByType(String type) {
        return dictMapper.selectOne(new QueryWrapper<Dict>().eq("type", type));
    }

    @Override
    public List<Dict> findByTitleOrTypeLike(String key) {
        return dictMapper.selectList(new QueryWrapper<Dict>().like("title", key).or().like("type", key));
    }

    @Override
    public List<Dict> findByDescription(String description) {
        return dictMapper.selectList(new QueryWrapper<Dict>().like("description", description));
    }
}
