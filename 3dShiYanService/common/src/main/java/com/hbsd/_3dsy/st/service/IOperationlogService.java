package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Operationlog;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * <p>
 * 操作日志 服务类
 * </p>
 *
 * @author zpf
 * @since 2022-04-23
 */
public interface IOperationlogService extends IService<Operationlog> {
    IPage<Operationlog> findPage(Map<String, String> searchVo, PageVo pageVo);

//    Operationlog getDtailById(String sid);

}
