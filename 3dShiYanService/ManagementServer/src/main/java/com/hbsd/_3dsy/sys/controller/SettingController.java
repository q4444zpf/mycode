package com.hbsd._3dsy.sys.controller;


import cn.hutool.core.util.StrUtil;
import com.google.gson.Gson;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.constant.SettingConstant;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.vo.OtherSetting;
import com.hbsd._3dsy.common.vo.VaptchaSetting;
import com.hbsd._3dsy.sys.entity.Setting;
import com.hbsd._3dsy.sys.service.SettingService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@RestController
@RequestMapping("/sys/setting")
@Api(tags = {"系统设置"})
public class SettingController {
    @Autowired
    private SettingService settingService;

    @RequestMapping(value = "/vaptcha", method = RequestMethod.GET)
    @ApiOperation(value = "查看vaptcha配置")
    public ReturnData<VaptchaSetting> vaptcha() {

        Setting setting = settingService.get(SettingConstant.VAPTCHA_SETTING);
        if (setting == null || StrUtil.isBlank(setting.getValue())) {
            return new ResultUtil<VaptchaSetting>().setData(null);
        }
        VaptchaSetting vaptchaSetting = new Gson().fromJson(setting.getValue(), VaptchaSetting.class);
        vaptchaSetting.setSecretKey("**********");
        return new ResultUtil<VaptchaSetting>().setData(vaptchaSetting);
    }


    @RequestMapping(value = "/other", method = RequestMethod.GET)
    @ApiOperation(value = "查看其他配置")
    public ReturnData<OtherSetting> other() {

        Setting setting = settingService.get(SettingConstant.OTHER_SETTING);
        if (setting == null || StrUtil.isBlank(setting.getValue())) {
            return new ResultUtil<OtherSetting>().setData(null);
        }
        OtherSetting otherSetting = new Gson().fromJson(setting.getValue(), OtherSetting.class);
        return new ResultUtil<OtherSetting>().setData(otherSetting);
    }

    @RequestMapping(value = "/other/set", method = RequestMethod.POST)
    @ApiOperation(value = "其他配置")
    @LogRecord(name = "系统设置--其他配置", type = "")
    public ReturnData<Object> otherSet(@ModelAttribute OtherSetting otherSetting) {

        Setting setting = settingService.get(SettingConstant.OTHER_SETTING);
        setting.setValue(new Gson().toJson(otherSetting));
        settingService.saveOrUpdate(setting);
        return new ResultUtil<Object>().setData(null);
    }


    // 获取系统时间 GetSystemTime
    @RequestMapping(value = "/GetSystemTime", method = RequestMethod.GET)
    @ApiOperation(value = "获取系统时间")
    public ReturnData<String> GetSystemTime() {
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");//设置日期格式
        //        System.out.println(df.format(new Date()));// new Date()为获取当前系统时间
        String now = df.format(new Date());
        return new ResultUtil<String>().setData(now);
    }

    @RequestMapping(value = "/GetWeather", method = RequestMethod.GET)
    @ApiOperation(value = "获取天气")
    public ReturnData<String> GetWeather(HttpServletRequest request, HttpServletResponse response) {

//        HttpURLConnection connection = null;
//        try {
//
//            URL url = new URL(
//
//                    "http://api.map.baidu.com/telematics/v3/weather?" +
//                            "location=石家庄" +
//                            "&output=json" +
//                            "&ak=8ixCCFzlBB617YX7tONI2P5B" +
//                            "&mcode=1C:6B:42:33:E8:A6:DC:A2:11:6E:26:EC:84:BD:42:E3:8E:6B:57:9A;" +
//                            "com.example.administrator.jsontest");
//
//            String url = "http://" + yuShiConfig.getServiceip() + ":" + yuShiConfig.getServiceport() + "/VIID/login";
//
//            parseJSONObjectOrJSONArray(response.toString());
//        } catch (MalformedURLException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }

        return new ResultUtil<String>().setData("ip");
    }

}
