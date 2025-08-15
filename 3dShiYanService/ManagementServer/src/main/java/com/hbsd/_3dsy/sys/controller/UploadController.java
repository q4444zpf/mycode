package com.hbsd._3dsy.sys.controller;

import cn.hutool.core.date.DateUtil;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.Base64DecodeMultipartFile;
import com.hbsd._3dsy.common.utils.CommonUtil;
import com.hbsd._3dsy.common.utils.MinIoUtils;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.t.entity.File;
import com.hbsd._3dsy.t.service.IFileService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.InputStream;
import java.util.UUID;

/**
 * @author Exrickx
 */
@Slf4j
@RestController
@Api(description = "文件上传接口")
@RequestMapping("/sys/upload")
@Transactional
public class UploadController {
    @Autowired
    private IFileService iFileService;
    @Resource
    private MinIoUtils minIoUtils;

    @RequestMapping(value = "/file", method = RequestMethod.POST)
    @ApiOperation(value = "文件上传")
    @LogRecord(name = "文件上传接口--下载", type = "")
    public ReturnData<Object> upload(@RequestParam(required = false) MultipartFile file,
                                     @RequestParam(required = false) String base64,
                                     @RequestParam("bucketName") String bucketName,
                                     HttpServletRequest request) {
        if (bucketName == null) {
            return new ResultUtil<Object>().setData("bucketName is null");
        }
        if (base64 != null) {
            String avatar = "data:image/png;base64," + base64;
            file = Base64DecodeMultipartFile.base64Convert(avatar);
        }
        String result = "";
        String fKey = CommonUtil.renamePic(file.getOriginalFilename());
        try {
            InputStream inputStream = file.getInputStream();
            // 上传至第三方云服务或服务器
            //            result = fileManageFactory.getFileManage(null).inputStreamUpload(inputStream, fKey, file);
            String day = DateUtil.format(DateUtil.date(), "yyyy/MM/dd");
            fKey = day + "/" + fKey;
            minIoUtils.putObject(bucketName, fKey, inputStream, file.getSize(), file.getContentType());
            result = "/" + bucketName + "/" + fKey;
            File f=new File();
            f.setId(UUID.randomUUID().toString().replace("-", ""));
            f.setName(file.getOriginalFilename());
            f.setFileSize(file.getSize());
            f.setType(file.getContentType());
            f.setFKey(fKey);
            f.setUrl(result);
            iFileService.save(f);
        } catch (Exception e) {
//            log.error(e.toString());
            return new ResultUtil<Object>().setErrorMsg(e.toString());
        }
        return new ResultUtil<Object>().setData(result);
    }
    @RequestMapping(value = "/base64JianCai", method = RequestMethod.POST)
    @ApiOperation(value = "文件上传")
    @LogRecord(name = "文件上传接口--文件上传", type = "")
//    @ResponseBody
    public ReturnData<Object> base64JianCai(@RequestParam(required = false) MultipartFile file,
                                            @RequestParam(required = false) String base64,
                                            @RequestParam(value = "bucketName", required = false) String bucketName,
                                            HttpServletRequest request) {

        bucketName = "map";
        String result = "";
        String fKey = UUID.randomUUID().toString().replace("-", "") + ".jpg";
        try {

            InputStream inputStream = file.getInputStream();
            // 上传至第三方云服务或服务器
            //            result = fileManageFactory.getFileManage(null).inputStreamUpload(inputStream, fKey, file);
            String day = DateUtil.format(DateUtil.date(), "yyyy/MM/dd");
            fKey = day + "/" + fKey;
            minIoUtils.putObject(bucketName, fKey, inputStream, file.getSize(), file.getContentType());
            result = "/" + bucketName + "/" + fKey;
        } catch (Exception e) {
//            log.error(e.toString());
            return new ResultUtil<Object>().setErrorMsg(e.toString());
        }
        return new ResultUtil<Object>().setData(result);
    }
    @RequestMapping(value = "/ShiPinfile", method = RequestMethod.POST)
    @ApiOperation(value = "文件上传")
    @LogRecord(name = "文件上传接口--文件上传", type = "")
    public ReturnData<Object> ShiPinupload(@RequestParam(required = false) MultipartFile file,
                                           @RequestParam(required = false) String base64,
                                           @RequestParam(value="bucketName", required = false) String bucketName,
                                           HttpServletRequest request) {

//        log.info("-----上传文件----");
        bucketName="map";
        if (bucketName == null) {
            return new ResultUtil<Object>().setData("bucketName is null");
        }
        if (base64 != null) {
            String avatar = "data:image/png;base64," + base64;
            file = Base64DecodeMultipartFile.base64Convert(avatar);
        }
        String result = "";
        String fKey = CommonUtil.renamePic(file.getOriginalFilename());
        try {
            InputStream inputStream = file.getInputStream();
            // 上传至第三方云服务或服务器
            //            result = fileManageFactory.getFileManage(null).inputStreamUpload(inputStream, fKey, file);
            String day = DateUtil.format(DateUtil.date(), "yyyy/MM/dd");
            fKey = day + "/" + fKey;
            minIoUtils.putObject(bucketName, fKey, inputStream, file.getSize(), file.getContentType());
            File f = new File();
            result = "/" + bucketName + "/" + fKey;
            f.setId(UUID.randomUUID().toString().replace("-", ""));
            // 保存数据信息至数据库

            f.setName(file.getOriginalFilename());
            f.setFileSize(file.getSize());
            f.setType(file.getContentType());
            f.setFKey(fKey);
            f.setUrl(result);
            iFileService.save(f);
            result = f.getId();
        } catch (Exception e) {
//            log.error(e.toString());
            return new ResultUtil<Object>().setErrorMsg(e.toString());
        }
        return new ResultUtil<Object>().setData(result);
    }
    @RequestMapping(value = "/base64", method = RequestMethod.POST)
    @ApiOperation(value = "文件上传")
    @LogRecord(name = "文件上传接口--文件上传", type = "")
    public ReturnData<Object> base64(@RequestParam(required = false) String base64,
                                     @RequestParam(required = false, defaultValue = "map") String bucketName,
                                     HttpServletRequest request) {
                    MultipartFile file = null;
        if (base64 != null) {
           String avatar = "data:image/png;base64," + base64;
            file = Base64DecodeMultipartFile.base64Convert(avatar);
        }
        String result = "";
        String fKey = CommonUtil.renamePic(file.getOriginalFilename());
        try {
            InputStream inputStream = file.getInputStream();
            // 上传至第三方云服务或服务器
//            result = fileManageFactory.getFileManage(null).inputStreamUpload(inputStream, fKey, file);
            String day = DateUtil.format(DateUtil.date(), "yyyy/MM/dd");
            fKey = day + "/" + fKey;
            minIoUtils.putObject(bucketName, fKey, inputStream, file.getSize(), file.getContentType());
            result = "/" + bucketName + "/" + fKey;
        } catch (Exception e) {
//            log.error(e.toString());
            return new ResultUtil<Object>().setErrorMsg(e.toString());
        }
        return new ResultUtil<Object>().setData(result);
    }
}
