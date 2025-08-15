package com.hbsd._3dsy.t.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.google.gson.Gson;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.constant.CommonConstant;
import com.hbsd._3dsy.common.constant.SettingConstant;
import com.hbsd._3dsy.common.exception.XbootException;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.manager.FileManageFactory;
import com.hbsd._3dsy.sys.manager.impl.LocalFileManage;
import com.hbsd._3dsy.sys.service.SettingService;
import com.hbsd._3dsy.sys.vo.OssSetting;
import com.hbsd._3dsy.t.entity.File;
import com.hbsd._3dsy.t.service.IFileService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@RestController
@RequestMapping("/t/file")
@Api(tags = {"附件"})
public class FileController {


    @Autowired
    private IFileService iFileService;

    @Autowired
    private FileManageFactory fileManageFactory;

    @Autowired
    private LocalFileManage localFileManage;


    @Autowired
    private SettingService settingService;


    @Resource
    private SecurityUtil securityUtil;

    @RequestMapping(value = "/getByCondition", method = RequestMethod.GET)
    @ApiOperation(value = "多条件分页获取")
    @ResponseBody
    public ReturnData<IPage<File>> getFileList(@ModelAttribute File file,
                                               @ModelAttribute SearchVo searchVo,
                                               @ModelAttribute PageVo pageVo) {

        IPage<File> page = iFileService.findByCondition(file, searchVo, PageUtil.initPage(pageVo));
        page.getRecords().forEach(e -> {
            if (e.getLocation() != null && CommonConstant.OSS_LOCAL.equals(e.getLocation())) {
                OssSetting os = new Gson().fromJson(settingService.get(SettingConstant.LOCAL_OSS).getValue(), OssSetting.class);
                String url = os.getHttp() + os.getEndpoint() + "/";
                e.setUrl(url + e.getId());
            }
        });
        return new ResultUtil<IPage<File>>().setData(page);
    }


    @RequestMapping(value = "/copy", method = RequestMethod.POST)
    @ApiOperation(value = "文件复制")
    @ResponseBody
    @LogRecord(name = "附件--复制", type = "")
    public ReturnData<Object> copy(@RequestParam String id,
                                   @RequestParam String key) throws Exception {

        File file = iFileService.getById(id);
        String toKey = "副本_" + key;
        if (file.getLocation() == null) {
            return new ResultUtil<Object>().setErrorMsg("存储位置未知");
        }

        // 特殊处理本地服务器
        if (CommonConstant.OSS_LOCAL.equals(file.getLocation())) {
            key = file.getUrl();
        }
        String newUrl = fileManageFactory.getFileManage(file.getLocation()).copyFile(key, toKey);

        File newFile = new File();
        newFile.setName(file.getName());
        newFile.setFKey(toKey);
        newFile.setFileSize(file.getFileSize());
        newFile.setType(file.getType());
        newFile.setLocation(file.getLocation());
        newFile.setUrl(newUrl);
        newFile.setCreateUser(securityUtil.getCurrUser().getId());
        iFileService.save(newFile);
        return new ResultUtil<Object>().setData(null);
    }

    @RequestMapping(value = "/rename", method = RequestMethod.POST)
    @ApiOperation(value = "文件重命名")
    @ResponseBody
    @LogRecord(name = "附件--文件重命名", type = "")
    public ReturnData<Object> upload(@RequestParam String id,
                                     @RequestParam String key,
                                     @RequestParam String newKey,
                                     @RequestParam String newName) throws Exception {

        File file = iFileService.getById(id);
        if (file.getLocation() == null) {
            return new ResultUtil<Object>().setErrorMsg("存储位置未知");
        }
        String newUrl = "";
        if (!key.equals(newKey)) {
            // 特殊处理本地服务器
            if (CommonConstant.OSS_LOCAL.equals(file.getLocation())) {
                key = file.getUrl();
            }
            newUrl = fileManageFactory.getFileManage(file.getLocation()).renameFile(key, newKey);
        }
        file.setName(newName);
        file.setFKey(newKey);
        if (!key.equals(newKey)) {
            file.setUrl(newUrl);
        }
        iFileService.updateById(file);
        return new ResultUtil<Object>().setData(null);
    }

    @RequestMapping(value = "/delete/{ids}", method = RequestMethod.DELETE)
    @ApiOperation(value = "文件删除")
    @ResponseBody
    @LogRecord(name = "附件--删除", type = "")
    public ReturnData<Object> delete(@PathVariable String[] ids) {

        for (String id : ids) {
            File file = iFileService.getById(id);
            if (file.getLocation() == null) {
                return new ResultUtil<Object>().setErrorMsg("存储位置未知");
            }
            // 特殊处理本地服务器
            String key = file.getFKey();
            if (CommonConstant.OSS_LOCAL.equals(file.getLocation())) {
                key = file.getUrl();
            }
            fileManageFactory.getFileManage(file.getLocation()).deleteFile(key);
            iFileService.removeById(id);
        }
        return new ResultUtil<Object>().setData(null);
    }

    @PostMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @LogRecord(name = "附件--编辑", type = "")
    public ReturnData<Object> edit(@RequestBody File file) {
        try {
            iFileService.updateById(file);
            return new ReturnData<Object>().ok("编辑成功");
        } catch (Exception e) {
            return new ReturnData<Object>().error("编辑失败");
        }
    }

    @RequestMapping(value = "/view/{id}", method = RequestMethod.GET)
    @ApiOperation(value = "本地存储预览文件")
    public void view(@PathVariable String id, HttpServletResponse response) throws IOException {

        File file = iFileService.getById(id);
        if (file == null) {
            throw new XbootException("文件ID:" + id + "不存在");
        }
        response.addHeader("Content-Disposition", "attachment; filename=" + URLEncoder.encode(file.getFKey(), "UTF-8"));
        response.setContentLengthLong(file.getFileSize());
        response.setContentType(file.getType());
        response.addHeader("Accept-Ranges", "bytes");
        if (file.getFileSize() != null && file.getFileSize() > 0) {
            response.addHeader("Content-Range", "bytes " + 0 + "-" + (file.getFileSize() - 1) + "/" + file.getFileSize());
        }
        localFileManage.view(file.getUrl(), response);
    }


    /**
     * 文件留存，根据文件名称和文件夹id查询文件
     *
     * @param file (传入文件名称和文件夹id)
     * @return
     */
    @RequestMapping(value = "/folderFiles", method = RequestMethod.POST)
    @ApiOperation(value = "通过文件名称和级别，确定是否已经存在相同的文件")
    @LogRecord(name = "附件--通过文件名称和级别，确定是否已经存在相同的文件", type = "")
    public ReturnData<List<File>> folderFiles(@ModelAttribute File file) {
        List<File> list = iFileService.findFiles(file.getName(), file.getFolderId());
        return new ReturnData<List<File>>().ok(list);
    }


    @RequestMapping(value = "/fileUsed", method = RequestMethod.GET)
    @ApiOperation(value = "当前用户所用空间")
    @ResponseBody
    public ReturnData<Long> fileUsed() {
        Long used = iFileService.fileUsed();
        return new ReturnData<Long>().ok(used);
    }

    @RequestMapping(value = "/getFileByPath", method = RequestMethod.POST)
    @ApiOperation(value = "通过路径获得单个文件")
    @LogRecord(name = "附件--通过路径获得单个文件", type = "")
    public ReturnData<List<File>> getFileByPath(@RequestBody File file) throws IOException {
        QueryWrapper queryWrapper=new QueryWrapper();
        queryWrapper.eq("url",file.getUrl());
        List<File> files =iFileService.list(queryWrapper);

        return new ReturnData<List<File>>().ok(files);
    }
}
