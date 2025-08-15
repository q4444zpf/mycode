package com.hbsd._3dsy.sys.controller;

import cn.hutool.core.date.DateUtil;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.Base64DecodeMultipartFile;
import com.hbsd._3dsy.common.utils.CommonUtil;
import com.hbsd._3dsy.common.utils.MinIoUtils;
import com.hbsd._3dsy.common.utils.ResultUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.InputStream;

/**
 * @author Exrickx
 */
@Slf4j
@RestController
@Api(description = "文件上传接口")
@RequestMapping("/sys/upload")
@Transactional
public class UploadController {

    @Resource
    private MinIoUtils minIoUtils;

    @RequestMapping(value = "/file", method = RequestMethod.POST)
    @ApiOperation(value = "文件上传")
    public ReturnData<Object> upload(@RequestParam(required = false) MultipartFile file,
                                     @RequestParam(required = false) String base64) {
        String bucketName = "map";
        if (base64 != null) {
            String avatar = "data:image/png;base64," + base64;
            file = Base64DecodeMultipartFile.base64Convert(avatar);
        }
        String result = "";
        String fKey = CommonUtil.renamePic(file.getOriginalFilename());
        try {
            InputStream inputStream = file.getInputStream();
            String day = DateUtil.format(DateUtil.date(), "yyyy/MM/dd");
            fKey = day + "/" + fKey;
            minIoUtils.putObject(bucketName, fKey, inputStream, file.getSize(), file.getContentType());
            result = "/" + bucketName + "/" + fKey;
        } catch (Exception e) {
            log.error(e.toString());
            return new ResultUtil<Object>().setErrorMsg(e.toString());
        }
        return new ResultUtil<Object>().setData(result);
    }

    @RequestMapping(value = "/base64", method = RequestMethod.POST)
    @ApiOperation(value = "文件上传")
    @ResponseBody
    public ReturnData<Object> base64(@RequestParam(required = false) String base64,
                                     @RequestParam(required = false, defaultValue = "abc") String bucketName,
                                     HttpServletRequest request) {
        MultipartFile file = null;
        if (base64 != null) {
//            String avatar = "data:image/png;base64," + base64;
            file = Base64DecodeMultipartFile.base64Convert(base64);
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
