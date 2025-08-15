package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.AchievementPro;
import com.hbsd._3dsy.st.service.IAchievementProService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Map;

/**
 * <p>
 *  前端控制器   课程比重设置
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@Api(tags = {"课程比重设置"})
@RestController
@RequestMapping("/st/achievement-pro")
public class AchievementProController implements BaseController<AchievementPro> {
    @Autowired
    SecurityUtil securityUtil;

    @Autowired
    IAchievementProService iAchievementProService;

    /*
    查询全部课程比重信息
     */
    @Override
    @LogRecord(name = "课程比重--查看分页", type = "")
    public ReturnData<IPage<AchievementPro>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<AchievementPro> ipage = iAchievementProService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<AchievementPro>>().ok(ipage);
    }

    /*
    添加课程比重信息
     */
    @Override
    @LogRecord(name = "课程比重--添加", type = "")
    public ReturnData<Object> add(AchievementPro entity, String accessToken) {

        entity.setCreateTime(new Date());
        if(securityUtil.getCurrUser()!=null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        iAchievementProService.save(entity);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑课程比重信息
     */
    @Override
    @LogRecord(name = "课程比重--编辑", type = "")
    public ReturnData<Object> edit(AchievementPro entity, String accessToken) throws Exception {

        iAchievementProService.updateById(entity);
        return  new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除课程比重信息
     */
    @Override
    @LogRecord(name = "课程比重--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {

        for (String id : ids) {
            iAchievementProService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，查询课程比重信息
     */
    @Override
    public ReturnData<AchievementPro> getById(String id) {
        AchievementPro entity= iAchievementProService.getById(id);
        return new ReturnData<AchievementPro>().ok(entity);
    }

    @Override
    public ReturnData<AchievementPro> getDetailById(String id) {

        return null;
    }
}
