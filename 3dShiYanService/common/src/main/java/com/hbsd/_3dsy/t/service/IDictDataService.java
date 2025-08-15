package com.hbsd._3dsy.t.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.t.entity.DictData;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.t.vo.DictDataVo;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
public interface IDictDataService extends IService<DictData> {
    /**
     * 多条件获取
     * @param dictData
     * @param pageable
     * @return
     */
    IPage<DictData> findByCondition(DictData dictData, Pageable pageable);

    // 龙虎榜科目分页
    IPage<DictDataVo> findPage(SearchVo searchVo, Pageable pageable);

    /**
     * 通过dictId获取启用字典 已排序
     * @param dictId
     * @return
     */
    List<DictData> findByDictId(String dictId);

    /**
     * 通过dictId，标题获取
     * @param dictId
     * @param title
     * @return
     */
    List<DictData> findByDictIdAndTitleLike(String dictId, String title);

    /**
     * 通过pId，获取其子id
     * @param pId
     * @return
     */
    List<DictData> findByParentIdAndStatusOrderBySortOrder(String pId);

    /**
     * 通过dictId删除
     * @param dictId
     */
    void deleteByDictId(String dictId);

    /**
     * 通过dictId查询
     * @param
     * @return
     */
    List<DictData> getByDictDataId(String id);


}
