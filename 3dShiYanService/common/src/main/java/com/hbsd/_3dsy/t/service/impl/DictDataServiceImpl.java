package com.hbsd._3dsy.t.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.constant.CommonConstant;
import com.hbsd._3dsy.common.vo.SearchVo;

import com.hbsd._3dsy.t.entity.DictData;
import com.hbsd._3dsy.t.mapper.DictDataMapper;
import com.hbsd._3dsy.t.service.IDictDataService;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.hbsd._3dsy.t.vo.DictDataVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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
public class DictDataServiceImpl extends ServiceImpl<DictDataMapper, DictData> implements IDictDataService {
    @Autowired
    private DictDataMapper dictDataMapper;


    @Override
    public IPage<DictData> findByCondition(DictData dictData, Pageable pageable) {

//        return dictDataDao.findAll(new Specification<DictData>() {
//            @Nullable
//            @Override
//            public Predicate toPredicate(Root<DictData> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
//
//                Path<String> titleField = root.get("title");
//                Path<Integer> statusField = root.get("status");
//                Path<String> dictIdField = root.get("dictId");
//
//                List<Predicate> list = new ArrayList<Predicate>();
//
//                //模糊搜素
//                if (StrUtil.isNotBlank(dictData.getTitle())) {
//                    list.add(cb.like(titleField, '%' + dictData.getTitle() + '%'));
//                }
//
//                //状态
//                if (dictData.getStatus() != null) {
//                    list.add(cb.equal(statusField, dictData.getStatus()));
//                }
//
//                //所属字典
//                if () {
//                    list.add(cb.equal(dictIdField, dictData.getDictId()));
//                }
//
//                Predicate[] arr = new Predicate[list.size()];
//                cq.where(list.toArray(arr));
//                cq.orderBy(cb.asc(root.get("code").as(String.class)));
//                cq.orderBy(cb.asc(root.get("dictLevel").as(String.class)));
//                return null;
//            }
//        }, pageable);

//分页器对象
        IPage<DictData> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<DictData>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<DictData> queryWrapper = new QueryWrapper<DictData>();

        //title
        queryWrapper.like(StrUtil.isNotBlank(dictData.getTitle()), "title", dictData.getTitle());
        //状态

        queryWrapper.eq(dictData.getStatus() != null, "status", dictData.getStatus());

        //所属字典
        queryWrapper.eq(StrUtil.isNotBlank(dictData.getDictId()), "dict_Id", dictData.getDictId());

        queryWrapper.orderByDesc("create_time");

        IPage<DictData> athleteBOIPage = null;
        try {
            athleteBOIPage = dictDataMapper.selectPage(page, queryWrapper);
        } catch (Exception e) {
            throw e;
        }
        return athleteBOIPage;


    }

    @Override
    public List<DictData> findByDictId(String dictId) {
//        return dictDataDao.findByDictIdAndStatusOrderBySortOrder(dictId, CommonConstant.STATUS_NORMAL);
        return dictDataMapper.selectList(new QueryWrapper<DictData>().eq("dict_id", dictId).eq("status", CommonConstant.STATUS_NORMAL).orderByAsc("sort_order"));
    }

    /**
     * 通过dictId，标题获取
     *
     * @param dictId
     * @param title
     * @return
     */
    @Override
    public List<DictData> findByDictIdAndTitleLike(String dictId, String title) {
        return dictDataMapper.selectList(new QueryWrapper<DictData>().eq("dict_id", dictId).eq("status", CommonConstant.STATUS_NORMAL).like("title", title));
    }


    /**
     * 通过pId，获取其子id
     *
     * @return
     */
    @Override
    public List<DictData> findByParentIdAndStatusOrderBySortOrder(String pId) {
        return dictDataMapper.selectList(new QueryWrapper<DictData>().eq("parent_id", pId).eq("status", CommonConstant.STATUS_NORMAL).orderByAsc("sort_order"));
    }

    @Override
    public void deleteByDictId(String dictId) {
        dictDataMapper.delete(new QueryWrapper<DictData>().eq("dict_Id", dictId));
    }

    @Override
    public List<DictData> getByDictDataId(String id) {
        return dictDataMapper.getByDictDataId(id);
    }


    @Override
    public IPage<DictDataVo> findPage(SearchVo searchVo, Pageable pageable) {

        //分页器对象
        IPage<DictDataVo> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<DictDataVo>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<DictDataVo> queryWrapper = new QueryWrapper<DictDataVo>();


        //科目类型
        if (StrUtil.isNotBlank(searchVo.getTitle())) {
            queryWrapper.like("dict_id", searchVo.getTitle());
        }

        queryWrapper.eq("deleted", 0);
        queryWrapper.orderByDesc("create_time");

        IPage<DictDataVo> athleteBOIPage = null;
        try {
            athleteBOIPage = dictDataMapper.findPage(page, queryWrapper);
        } catch (Exception e) {
//            throw e;
        }
        return athleteBOIPage;
    }


}
