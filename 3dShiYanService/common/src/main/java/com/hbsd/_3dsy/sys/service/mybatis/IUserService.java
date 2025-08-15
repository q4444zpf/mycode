package com.hbsd._3dsy.sys.service.mybatis;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.st.entity.AchievementPro;
import com.hbsd._3dsy.sys.entity.User;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

public interface IUserService extends IService<User> {

    IPage<User> findPage(SearchVo searchVo, Pageable pageable);
    IPage<User> HuiZongPage(Map<String, String> searchVo, Pageable initPage);
    List<User> HuiZongs(Map<String, String> searchVo);
     List<String> findUserByRole(String name1, String name2);
}