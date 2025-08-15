package com.hbsd._3dsy.st.controller;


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
import com.hbsd._3dsy.st.service.IOptionService;
import com.hbsd._3dsy.st.service.ISubjectService;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.t.vo.QuestionVo;
import com.hbsd._3dsy.util.ExcelListener;
import com.hbsd._3dsy.util.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

/**
 * <p>
 * 前端控制器  习题管理(题目表)
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/server/subject")
@Api(tags = {"题目"})
public class SubjectController implements BaseController<Subject> {

    @Autowired
    ISubjectService iSubjectService;
    @Autowired
    IOptionService iOptionService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部习题信息
     */
    @Override
    @LogRecord(name = "习题管理--查看分页", type = "")
    public ReturnData<IPage<Subject>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Subject> ipage = iSubjectService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<Subject>>().ok(ipage);
    }

    /*
    添加习题信息
     */
    @Override
    @LogRecord(name = "习题管理--添加", type = "")
    public ReturnData<Object> add(Subject entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        if (entity.getOption() != null) {
            entity.getOption().forEach(o -> {
                o.setSubjectId(entity.getId());
                if (securityUtil.getCurrUser() != null) {
                    String currentUserId = securityUtil.getCurrUser().getId();
                    o.setCreateUser(currentUserId);
                }
                iOptionService.save(o);

            });
        }

        //添加创建人
        if (securityUtil.getCurrUser() != null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iSubjectService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑习题信息
     */
    @Override
    @LogRecord(name = "习题管理--修改", type = "")
    public ReturnData<Object> edit(Subject entity, String accessToken) throws Exception {
        iSubjectService.updateById(entity);
        QueryWrapper<Option> queryWrapper = new QueryWrapper<Option>();
        String id = entity.getId();
        queryWrapper.eq("subject_id", id);
        queryWrapper.eq("state", 1);
        iOptionService.remove(queryWrapper);
        if (entity.getOption() != null) {
            entity.getOption().forEach(o -> {
                o.setId(UUID.randomUUID().toString().replace("-", ""));
                o.setSubjectId(entity.getId());
                if (securityUtil.getCurrUser() != null) {
                    String currentUserId = securityUtil.getCurrUser().getId();
                    o.setCreateUser(currentUserId);
                }
                iOptionService.save(o);

            });
        }
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除习题
     */
    @Override
    @LogRecord(name = "习题管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for (String id : ids) {
            QueryWrapper<Option> queryWrapper = new QueryWrapper<Option>();
            queryWrapper.eq("subject_id", id);
            queryWrapper.eq("state", 1);

            iOptionService.remove(queryWrapper);
            iSubjectService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }


    /*
        通过多个id，批量删除题目信息
         */
    @LogRecord(name = "题目管理--批量删除", type = "")
    @GetMapping(value = "/removeMore")
    @ApiOperation(value = "批量删除", notes = "批量删除")
    public ReturnData<Object> removeMore(@RequestParam Map<String, String> searchVo) {
        String ids = searchVo.get("ids");
        List<String> idsArr = new ArrayList<>();
        if (ids != null) {
            idsArr = Arrays.asList(ids.split(","));
        }
        for (String id : idsArr) {
            QueryWrapper<Option> queryWrapper = new QueryWrapper<Option>();
            queryWrapper.eq("subject_id", id);
//            queryWrapper.eq("state", 1);

            iOptionService.remove(queryWrapper);

            iSubjectService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    @PostMapping("/getSubjects")
    @ApiOperation(value = "查询题目列表")
    public ReturnData<List<Subject>> getSubJect(@RequestBody Subject subject, String accessToken) throws Exception {

        List<Subject> TermEntity = iSubjectService.getList(subject, accessToken);
        return new ReturnData<List<Subject>>().ok(TermEntity);
    }

    /*
    通过id，获取习题信息
     */
    @Override
    public ReturnData<Subject> getById(String id) {
        Subject entity = iSubjectService.getById(id);
        QueryWrapper<Option> queryWrapper = new QueryWrapper<Option>();
        queryWrapper.eq("subject_id", entity.getId());
        queryWrapper.orderByAsc("option_no");
        List<Option> optionList = iOptionService.list(queryWrapper);
        entity.setOption(optionList);
        return new ReturnData<Subject>().ok(entity);
    }


    @PostMapping(value = "/importExcel")
    @ApiOperation(value = "上传题目模板文件", notes = "获得习题列表")
    public ReturnData<Object> importExcel(@RequestParam(required = false) MultipartFile file) {
        String result = "";
        try {
            if (file != null) {
                // 把现有的List清空,否则会叠加。
                ExcelListener.setDatas(new ArrayList<>());
                // 读取数据 存入List
                ExcelUtil.readExcel(file.getInputStream(), QuestionVo.class);
                // 获取读取完成的List
                List<Object> datas = ExcelListener.getDatas();

                //  执行导入操作
                result = iSubjectService.importExcel(datas);
            }
        } catch (Exception e) {
            return new ResultUtil<Object>().setData(e.toString());
        }

        if ("".equals(result)) {
            result = "ok";
        }
        // 导入成功
        return new ResultUtil<Object>().setData(result);
    }

    @Override
    public ReturnData<Subject> getDetailById(String id) {
        return null;
    }
}
