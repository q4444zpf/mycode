package com.hbsd._3dsy.t.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;

import com.hbsd._3dsy.t.entity.DictData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hbsd._3dsy.t.vo.DictDataVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
public interface DictDataMapper extends BaseMapper<DictData> {
    /**
     * 通过dictId查找
     *
     * @param
     */
    List<DictData> getByDictDataId(@Param("id") String id);


    List<DictData> getByType(@Param("type") String type);

    // 龙虎榜科目分页
    IPage<DictDataVo> findPage(IPage<DictDataVo> page,
                               @Param("ew") QueryWrapper<DictDataVo> queryWrapper)
            throws Exception;


}
