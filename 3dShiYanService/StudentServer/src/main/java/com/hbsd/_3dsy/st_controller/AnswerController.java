package com.hbsd._3dsy.st_controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Answer;
import com.hbsd._3dsy.st.entity.AnswerChild;
import com.hbsd._3dsy.st.entity.Option;
import com.hbsd._3dsy.st.entity.Subject;
import com.hbsd._3dsy.st.service.IAnswerChildService;
import com.hbsd._3dsy.st.service.IAnswerService;
import com.hbsd._3dsy.st.service.IOptionService;
import com.hbsd._3dsy.st.service.ISubjectService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器  习题练习(学生答题表)
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/answer")
@Api(tags = {"学生答题表"})
public class AnswerController implements BaseController<Answer> {


    @Autowired
    IAnswerService iAnswerService;
    @Autowired
    IAnswerChildService iAnswerChildService;
    @Autowired
    ISubjectService iSubjectService;
    @Autowired
    IOptionService iOptionService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部习题练习(学生答题表)信息
     */
    @Override
    public ReturnData<IPage<Answer>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Answer> ipage = iAnswerService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        ipage.getRecords().forEach(o->{
            QueryWrapper<AnswerChild> answerChildQueryWrapper=new QueryWrapper<AnswerChild>();
            answerChildQueryWrapper.eq("an_id",o.getId());
            answerChildQueryWrapper.eq("deleted",0);
            answerChildQueryWrapper.orderByAsc("subject_no");
            o.setChildList(iAnswerChildService.list(answerChildQueryWrapper));
        });
        return new ReturnData<IPage<Answer>>().ok(ipage);
    }

    /*
    添加习题练习信息
     */
    @Override
    public ReturnData<Object> add(Answer entity, String accessToken) {
        entity.setCreateTime(new Date());
        QueryWrapper<Answer> queryWrapper=new QueryWrapper<Answer>();
        queryWrapper.eq("kp_id",entity.getKpId());
        queryWrapper.eq("stu_id",entity.getStuId());
        iAnswerService.remove(queryWrapper);
        if(securityUtil.getCurrUser()!=null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        if(entity.getChildList()!=null) {
               entity.getChildList().forEach(item -> {
                item.setAnId(entity.getId());
                item.setAnType(1);
                Subject subject=iSubjectService.getById(item.getSubjectId());
                item.setSubjectName(subject.getSubjectContent());
                if(securityUtil.getCurrUser()!=null) {
                    String currentUserId = securityUtil.getCurrUser().getId();
                    item.setCreateUser(currentUserId);
                }
                iAnswerChildService.save(item);
           });
        }
        iAnswerService.save(entity);
        return new ResultUtil<Object>().setData(entity);
    }

    /*
    编辑习题练习
     */
    @Override
    public ReturnData<Object> edit(Answer entity, String accessToken) throws Exception {

        iAnswerService.updateById(entity);
        return  new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除答题练习信息
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for (String id : ids) {
            QueryWrapper<AnswerChild> queryWrapper = new QueryWrapper<AnswerChild>();
            queryWrapper.eq("an_id", id);
            List<AnswerChild> answers=iAnswerChildService.list(queryWrapper);
            for(AnswerChild item :answers){
                iAnswerChildService.removeById(item.getId());
            }
            iAnswerService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取答题练习信息
     */
    @Override
    public ReturnData<Answer> getById(String id) {
        Answer answer=iAnswerService.getById(id);
        QueryWrapper<AnswerChild> queryWrapper = new QueryWrapper<AnswerChild>();
        queryWrapper.eq("an_id", id);
        queryWrapper.eq("deleted", 0);
        queryWrapper.orderByAsc("subject_no");
        List<AnswerChild> answers=iAnswerChildService.list(queryWrapper);
        for(AnswerChild item :answers){
            QueryWrapper<Option> optionQueryWrapper=new QueryWrapper<Option>();
            optionQueryWrapper.eq("subject_id",item.getSubjectId());
            optionQueryWrapper.orderByAsc("option_no");
            optionQueryWrapper.eq("deleted", 0);
            List<Option> optionList=iOptionService.list(optionQueryWrapper);
            item.setOption(optionList);
        }
        answer.setChildList(answers);
        return new ResultUtil<Answer>().setData(answer);
    }

    @Override
    public ReturnData<Answer> getDetailById(String id) {
        return null;
    }
}
