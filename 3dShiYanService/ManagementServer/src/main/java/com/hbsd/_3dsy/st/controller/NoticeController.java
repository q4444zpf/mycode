package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Notice;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.service.INoticeService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Map;

/**
 * <p>
 *  前端控制器  通知公告信息
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@Api(tags = {"通知公告"})
@RequestMapping("/st/notice")
public class NoticeController implements BaseController<Notice> {

    @Autowired
    INoticeService iNoticeService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部通知公告信息
     */
    @Override
    @LogRecord(name = "通知公告信息--查看分页", type = "")
    public ReturnData<IPage<Notice>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Notice> ipage = iNoticeService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Notice>>().ok(ipage);
    }

    /*
    添加通知公告信息
     */
    @Override
    @LogRecord(name = "通知公告信息--添加", type = "")
    public ReturnData<Object> add(Notice entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iNoticeService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑通知公告信息
     */
    @Override
    @LogRecord(name = "通知公告信息--修改", type = "")
    public ReturnData<Object> edit(Notice entity, String accessToken) throws Exception {
        iNoticeService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除通知公告信息
     */
    @Override
    @LogRecord(name = "通知公告信息--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {

        for(String id : ids){
            iNoticeService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取通知公告信息
     */
    @Override
    public ReturnData<Notice> getById(String id) {

        Notice entity = iNoticeService.getById(id);
        return new ReturnData<Notice>().ok(entity);
    }

    @Override
    public ReturnData<Notice> getDetailById(String id) {
        return null;
    }
}
