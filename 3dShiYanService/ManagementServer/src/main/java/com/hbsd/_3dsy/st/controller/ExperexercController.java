package com.hbsd._3dsy.st.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.*;
import com.hbsd._3dsy.st.mapper.ExperexercMapper;
import com.hbsd._3dsy.st.service.*;
import com.hbsd._3dsy.st.vo.ExpInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/experexerc")
@Api(tags = {"实验练习"})
public class ExperexercController implements BaseController<Experexerc> {
    @Autowired
    IExperexercService iExperexercService;

    @Resource
    ExperexercMapper experexercMapper;
    @Autowired
    IExperexercChildAnswService iExperexercChildAnswService;

    @Autowired
    IExperexercChildStepService iExperexercChildStepService;
    @Autowired
    IExperexercChildService iExperexercChildService;


    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部实验练习信息
     */
    @Override
    @LogRecord(name = "实验练习--查看分页", type = "")
    public ReturnData<IPage<Experexerc>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Experexerc> ipage = iExperexercService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        for(Experexerc item:ipage.getRecords()){
            QueryWrapper<ExperexercChildAnsw> queryWrapper = new QueryWrapper<ExperexercChildAnsw>();
            queryWrapper.eq("ex_id", item.getId());
            queryWrapper.orderByAsc("create_time");
            item.setExperexercChildAnsws(iExperexercChildAnswService.list(queryWrapper));
            QueryWrapper<ExperexercChildStep> queryWrapper1 = new QueryWrapper<ExperexercChildStep>();
            queryWrapper1.eq("ex_id", item.getId());
            queryWrapper1.orderByAsc("create_time");
            item.setExperexercChildSteps(iExperexercChildStepService.list(queryWrapper1));
        }
        return new ReturnData<IPage<Experexerc>>().ok(ipage);

    }
    @GetMapping(value = "/FenXin")
    @ApiOperation(value = "成绩分析--查看分页", notes = "成绩分析--查看分页")
    @LogRecord(name = "成绩分析--查看分页", type = "")
    public ReturnData<IPage<Experexerc>> FenXin(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        IPage<Experexerc> ipage = iExperexercService.FenXin(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<Experexerc>>().ok(ipage);

    }
    @GetMapping(value = "/manCount")
    @ApiOperation(value = "成绩等级分步人数", notes = "成绩等级分步人数")
    @LogRecord(name = "成绩等级分步人数", type = "")
    public ReturnData<Experexerc> manCount(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        Experexerc examininfo= experexercMapper.manCount();
        return new ReturnData<Experexerc>().ok(examininfo);
    }

    @GetMapping(value = "/ScoreAnx")
    @ApiOperation(value = "成绩分析", notes = "成绩分析")
    @LogRecord(name = "成绩分析", type = "")
    public ReturnData<Experexerc> AchievementAnx(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        Experexerc examininfo= experexercMapper.ScoreAnx();
        return new ReturnData<Experexerc>().ok(examininfo);
    }

    @GetMapping(value = "/avgYear")
    @ApiOperation(value = "每场平均分数", notes = "每场平均分数")
    @LogRecord(name = "每场平均分数", type = "")
    public ReturnData<List<Experexerc>> avgYear(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        List<Experexerc> examininfo= experexercMapper.avgYear();
        return new ReturnData<List<Experexerc>>().ok(examininfo);
    }
    @PostMapping(value = "/getExerexercs")
    @ApiOperation(value = "获得学生实训列表", notes = "获得学生实训列表")
    public ReturnData<Object> getExerexercs(@RequestParam Map<String, String> searchVo) throws Exception {
        //条件构造器对象
        QueryWrapper<Experexerc> queryWrapper = new QueryWrapper<Experexerc>();

        //2、条件------------根据实验类别名称(ecName)筛选条件
        if (StrUtil.isNotBlank(searchVo.get("title"))) {
            queryWrapper.like("t.title", searchVo.get("title"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgId"))) {
            queryWrapper.eq("t.org_id", searchVo.get("orgId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("realname"))) {
            queryWrapper.like("s.realname", searchVo.get("realname"));
        }
        if (StrUtil.isNotBlank(searchVo.get("sno"))) {
            queryWrapper.like("s.sno", searchVo.get("sno"));
        }
        if (StrUtil.isNotBlank(searchVo.get("className"))) {
            queryWrapper.like("c.class_name", searchVo.get("className"));
        }
        if (StrUtil.isNotBlank(searchVo.get("createUser"))) {
            queryWrapper.eq("t.create_user", searchVo.get("createUser"));
        }


        if (StrUtil.isNotBlank(searchVo.get("startTime"))) {
            queryWrapper.ge("t.create_time", searchVo.get("startTime") + " 00:00:00");
        }
        if (StrUtil.isNotBlank(searchVo.get("endTime"))) {
            queryWrapper.le("t.create_time", searchVo.get("endTime") + " 23:59:59");
        }
        if (StrUtil.isNotBlank(searchVo.get("orgYuanId"))) {
            queryWrapper.eq("t.org_yuan_id", searchVo.get("orgYuanId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgXiId"))) {
            queryWrapper.eq("t.org_xi_id", searchVo.get("orgXiId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("classId"))) {
            queryWrapper.eq("t.class_id", searchVo.get("classId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("termId"))) {
            queryWrapper.eq("t.term_id", searchVo.get("termId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("currId"))) {
            queryWrapper.eq("e.curr_id", searchVo.get("currId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("isTest"))) {
            queryWrapper.eq("t.is_test", searchVo.get("isTest"));
        }
        if (StringUtils.isNotBlank(searchVo.get("currids"))) {
            if (searchVo.get("currids").contains(",")) {
                String[] tmp = searchVo.get("currids").split(",");
                queryWrapper.in("e.curr_id", tmp);

            }

        }
        //发布时间
        if (StrUtil.isNotBlank(searchVo.get("startDate")) && StrUtil.isNotBlank(searchVo.get("endDate"))) {
            Date start = DateUtil.parse(searchVo.get("startDate"));
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.between("t.create_time", start, DateUtil.endOfDay(end));
        } else if (StrUtil.isNotBlank(searchVo.get("startDate"))) {
            Date start = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.gt("t.create_time", start);
        } else if (StrUtil.isNotBlank(searchVo.get("startDate"))) {
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.lt("t.create_time", end);
        }
        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);

        //根据创建时间排序
        queryWrapper.orderByDesc("t.create_time");

        List<Experexerc> students = experexercMapper.findList(queryWrapper);
        return new ResultUtil<Object>().setData(students);
    }

    @GetMapping("/HuiZongPage")
    @ApiOperation(value = "连表多条件分页查询")
    public ReturnData<IPage<Experexerc>> HuiZongPage(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        IPage<Experexerc> ipage = iExperexercService.HuiZongPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<Experexerc>>().ok(ipage);

    }

    @GetMapping("/HuiZongs")
    @ApiOperation(value = "连表多条件分页查询")
    public ReturnData<List<Experexerc>> HuiZongs(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        List<Experexerc> ipage = iExperexercService.HuiZongs(searchVo, accessToken);
        return new ReturnData<List<Experexerc>>().ok(ipage);

    }

    /*
    添加实验练习信息
     */
    @Override
    @LogRecord(name = "实验练习--添加", type = "")
    public ReturnData<Object> add(Experexerc entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if (securityUtil.getCurrUser() != null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        if (entity.getExperexercChildren() != null) {
            entity.getExperexercChildren().forEach(item -> {
                item.setExId(entity.getId());
                if (securityUtil.getCurrUser() != null) {
                    String currentUserId = securityUtil.getCurrUser().getId();
                    item.setCreateUser(currentUserId);
                }
                iExperexercChildService.save(item);

            });
        }
        //保存
        iExperexercService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");

    }

    @PostMapping(value = "/setTest")
    @ApiOperation(value = "更改考核状态", notes = "更改考核状态")
    public ReturnData<Object> getzhuanyes(@RequestBody Experexerc experexerc) {
        Experexerc entity = iExperexercService.getById(experexerc.getId());
        if (entity.getIsTest() == 1) {
            entity.setIsTest(0);
        } else
            entity.setIsTest(1);
        iExperexercService.updateById(entity);
        return new ReturnData<Object>().ok("更改成功");
    }

    /*
    编辑实验练习信息
     */
    @Override
    @LogRecord(name = "实验练习--修改", type = "")
    public ReturnData<Object> edit(Experexerc entity, String accessToken) throws Exception {
        iExperexercService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除实验类别信息
     */
    @Override
    @LogRecord(name = "实验练习--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for (String id : ids) {
            QueryWrapper<ExperexercChild> queryWrapper = new QueryWrapper<ExperexercChild>();
            queryWrapper.eq("ex_id", id);

            iExperexercChildService.remove(queryWrapper);

            iExperexercService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取实验类别信息
     */
    @Override
    public ReturnData<Experexerc> getById(String id) {
        Experexerc entity = iExperexercService.getById(id);
        QueryWrapper<ExperexercChild> queryWrapper = new QueryWrapper<ExperexercChild>();
        queryWrapper.eq("ex_id", id);
        entity.setExperexercChildren(iExperexercChildService.list(queryWrapper));
        return new ReturnData<Experexerc>().ok(entity);
    }


    @Override
    public ReturnData<Experexerc> getDetailById(String id) {
        return null;
    }

}
