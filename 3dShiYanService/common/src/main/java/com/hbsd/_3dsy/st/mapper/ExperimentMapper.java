package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Experiment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface ExperimentMapper extends BaseMapper<Experiment> {

    IPage<Experiment> findPage(IPage<Experiment> page,@Param("ew") QueryWrapper<Experiment> queryWrapper) throws Exception;
    IPage<Experiment> HuiZongPage(IPage<Experiment> page,@Param("ew") QueryWrapper<Experiment> queryWrapper) throws Exception;
    List<Experiment> HuiZongs(@Param("ew") QueryWrapper<Experiment> queryWrapper) throws Exception;
    List<Experiment> yHuiZongs(@Param("ew") QueryWrapper<Experiment> queryWrapper) throws Exception;

}
