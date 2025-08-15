package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Examininfo;
import com.hbsd._3dsy.st.entity.Expercategory;
import com.hbsd._3dsy.st.entity.Experexerc;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface ExperexercMapper extends BaseMapper<Experexerc> {
    List<Experexerc> findList(@Param("ew") QueryWrapper<Experexerc> queryWrapper)throws Exception;
    IPage<Experexerc> findPage(IPage<Experexerc> page, @Param("ew") QueryWrapper<Experexerc> queryWrapper)throws Exception;
    IPage<Experexerc> HuiZongPage(IPage<Experexerc> page, @Param("ew") QueryWrapper<Experexerc> queryWrapper)throws Exception;
    List<Experexerc> HuiZongs( @Param("ew") QueryWrapper<Experexerc> queryWrapper)throws Exception;
    IPage<Experexerc> FenXin( IPage<Experexerc> page, @Param("ew") QueryWrapper<Experexerc> queryWrapper) throws Exception;
    Experexerc manCount();
    Experexerc ScoreAnx();
    List<Experexerc> avgYear();

}
