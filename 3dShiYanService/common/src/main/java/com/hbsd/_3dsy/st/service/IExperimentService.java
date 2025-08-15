package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Experiment;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface IExperimentService extends IService<Experiment> {

    IPage<Experiment> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) throws Exception;
    IPage<Experiment> HuiZongPage(Map<String, String> searchVo, Pageable pageable, String accessToken) throws Exception;
    List<Experiment> HuiZongs(Map<String, String> searchVo, String accessToken);
    List<Experiment> yHuiZongs(Map<String, String> searchVo, String accessToken);
    //解压文件返回url
    String inportReviewExcel(MultipartFile file, HttpServletRequest request);
}
