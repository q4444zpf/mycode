package com.hbsd._3dsy.st_controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;


import com.hbsd._3dsy.base.entity.Api_Path;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.HttpClientUtil;
import com.hbsd._3dsy.st.entity.Experiment;
import com.hbsd._3dsy.st.entity.Operationlog;
import com.hbsd._3dsy.st.entity.Student;
import com.hbsd._3dsy.st.service.*;
import com.hbsd._3dsy.st.vo.ExpInfo;
import io.swagger.annotations.Api;
import org.apache.commons.codec.binary.Hex;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

@RestController
@RequestMapping("/st/experiment")
@Api(tags = {"实验管理"})
public class ILabController {

    @Autowired
    IExperimentService iExperimentService;
    @Autowired
    IExperexercService iExperexercService;
    @Autowired
    IStudentService iStudentService;
    @Autowired
    private Api_Path api_path;
    @Autowired
    IOperationlogService iOperationlogService;

    // 字节数组转十六进制字符串函数
    public static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString().toUpperCase();
    }
    // URL编码函数
    public static String encodeURIComponent(String s) {
        try {
            return URLEncoder.encode(s, StandardCharsets.UTF_8.toString());
        } catch (Exception e) {
            throw new RuntimeException("Failed to encode URL.", e);
        }
    }


    public Student getAccessToken(String ticket,String secretKey,String aesKey ) throws Exception {
        Student student = null;
        String text = ticket + secretKey + aesKey;
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(text.getBytes(StandardCharsets.UTF_8));
        String signature = bytesToHex(digest);
        String API_PATH = this.api_path.getAPI_PATH();
        ticket=URLEncoder.encode( ticket, "UTF-8" );
        // 此处是在url中使用TICKET,需要使用url编码后的ticket
        String url = API_PATH + "/open/api/v2/token?ticket="
                + ticket
                + "&appid=" + secretKey
                + "&signature=" + signature;
        String responseData = HttpClientUtil.Get(url);
        responseData=responseData.substring(0,responseData.length()-2);
        JSONObject jsonObject=JSONObject.parseObject(responseData);
   if(jsonObject.getString("code").equals("0")) {
       QueryWrapper<Student> studentQueryWrapper = new QueryWrapper<Student>();
       studentQueryWrapper.eq("username", jsonObject.getString("un"));
       studentQueryWrapper.eq("is_iLab", 1);
       List<Student> students = iStudentService.list(studentQueryWrapper);
       if (students.size() > 0) {
           student = students.get(0);
           student.setTicket(ticket);
           student.setToken(jsonObject.getString("access_token"));
           Date date = new Date(jsonObject.getLong("expires_time"));
           student.setUsername(jsonObject.getString("un"));
           student.setRealname(jsonObject.getString("dis"));
           student.setExpiresTime(date);
           iStudentService.updateById(student);
       } else {
           student = new Student();
           student.setIsIlab(1);
           student.setUsername(jsonObject.getString("un"));
           student.setRealname(jsonObject.getString("dis"));
           student.setToken(jsonObject.getString("access_token"));
           student.setTicket(ticket);
           Date date = new Date(jsonObject.getLong("expires_time"));
           student.setExpiresTime(date);
           iStudentService.save(student);
       }
   }

        Operationlog operationlog=new Operationlog();
        operationlog.setMecDisNm(url);
        operationlog.setContent(responseData);
        operationlog.setState(1);
        operationlog.setLogtype(2);
        iOperationlogService.save(operationlog);
        return student;
    }
    public  String generateRandomString() {

        String characters = "ABCDEF1234567890";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 16; i++) {
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }
        return sb.toString();
    }


    public static String getSHA256Str(String str){

        MessageDigest messageDigest;

        String encdeStr = "";

        try {
            messageDigest = MessageDigest.getInstance("SHA-256");

            byte[] hash = messageDigest.digest(str.getBytes("UTF-8"));

            encdeStr = Hex.encodeHexString(hash);

        } catch (NoSuchAlgorithmException e) {

            e.printStackTrace();

        } catch (UnsupportedEncodingException e) {

            e.printStackTrace();

        }

        return encdeStr;

    }
    public Student validate(String username,String password,String secretKey,String aesKey ) throws Exception {
        Student student = new Student();
        String nonce=generateRandomString();
        String cnonce=generateRandomString();
        //sha256(nonce+sha256(password).toUpperCase() + cnonce).toUpperCase()
        String pass=getSHA256Str(nonce+getSHA256Str(password).toUpperCase()+cnonce).toUpperCase();
        String text = nonce +cnonce+ secretKey + aesKey;
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(text.getBytes(StandardCharsets.UTF_8));
        String signature = bytesToHex(digest);
        String API_PATH = this.api_path.getAPI_PATH();
        // 此处是在url中使用TICKET,需要使用url编码后的ticket
        String url = API_PATH + "/open/api/v2/user/validate?" +
                "username="+ username
                + "&password=" + pass
                + "&nonce=" + nonce
                + "&cnonce=" + cnonce
                + "&appid=" + secretKey
                + "&signature=" + signature;
        String responseData = HttpClientUtil.Get(url);
        responseData=responseData.substring(0,responseData.length()-2);
        JSONObject jsonObject=JSONObject.parseObject(responseData);

        QueryWrapper<Student> studentQueryWrapper = new QueryWrapper<Student>();
        studentQueryWrapper.eq("username", jsonObject.getString("un"));
        studentQueryWrapper.eq("is_iLab", 1);
        List<Student> students = iStudentService.list(studentQueryWrapper);
        if (students.size() > 0) {
            student = students.get(0);
            student.setUsername(jsonObject.getString("un"));
            student.setRealname(jsonObject.getString("dis"));
            student.setToken(jsonObject.getString("access_token"));
            Date date = new Date(jsonObject.getLong("expires_time"));
            student.setRealname(jsonObject.getString("dis"));
            student.setExpiresTime(date);
            iStudentService.updateById(student);
        } else {
            student = new Student();
            student.setIsIlab(1);
            student.setUsername(jsonObject.getString("un"));
            student.setRealname(jsonObject.getString("dis"));
            student.setToken(jsonObject.getString("access_token"));
            Date date = new Date(jsonObject.getLong("expires_time"));
            student.setExpiresTime(date);
            iStudentService.save(student);
        }
        Operationlog operationlog=new Operationlog();
        operationlog.setMecDisNm(url);
        operationlog.setContent(responseData);
        operationlog.setState(1);
        operationlog.setLogtype(2);
        iOperationlogService.save(operationlog);

        return student;
    }



    public ReturnData<Object> dataUpload(ExpInfo expInfo,String stuid,String exid) throws Exception {
        Student student = iStudentService.getById(stuid);
        if(student.getExpiresTime().getTime()-new Date().getTime()<=0 ){
            ReturnData<String> returnData = this.refreshAccessToken(exid,stuid);
            student.setToken(returnData.getData()) ;
        }
        String API_PATH = this.api_path.getAPI_PATH();
        JSONObject studentJsonObject = (JSONObject) JSONObject.toJSON(expInfo);
        String token=URLEncoder.encode( student.getToken(), "UTF-8" );
        String url = API_PATH + "/open/api/v2/data_upload?access_token=" + token;
        JSONObject jsonObject=HttpClientUtil.Post(url,studentJsonObject);
        Operationlog operationlog=new Operationlog();
        operationlog.setMecDisNm(url);
        operationlog.setContent(studentJsonObject.toJSONString());
        operationlog.setRemark(jsonObject.toJSONString());
        operationlog.setState(1);
        operationlog.setLogtype(2);
        iOperationlogService.save(operationlog);
        if(jsonObject.getString("code").equals("0")){

            return new ReturnData<>().ok("回传成功");
        }else{
            return new ReturnData<>().fail("回传失败");
        }

    }


    public ReturnData<String> refreshAccessToken(String exid,String stuid) throws Exception {
        Student student = iStudentService.getById(stuid);
        Experiment experiment=iExperimentService.getById(exid);
        String text = student.getToken() + experiment.getAesKey() + experiment.getArServer();
        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(text.getBytes(StandardCharsets.UTF_8));
        byte[] digest = md.digest();
        String signature = bytesToHex(digest);
        String API_PATH = this.api_path.getAPI_PATH();
        // 此处是在url中使用ACCESS_TOKEN 需要对ACCESS_TOKEN进行url编码
        String url = API_PATH + "/open/api/v2/token/refresh?access_token=" + encodeURIComponent(student.getToken()) + "&appid=" + experiment.getAesKey() + "&signature=" + experiment.getArServer();
        String responseData = HttpClientUtil.Get(url);
        responseData=responseData.substring(0,responseData.length()-2);
        JSONObject jsonObject = JSONObject.parseObject(responseData);
         student.setToken(jsonObject.getString("access_token"));
        Date date = new Date(jsonObject.getLong("expires_time"));
        student.setExpiresTime(date);
        iStudentService.updateById(student);

        return new ReturnData<String>().ok(jsonObject.getString("access_token"));
    }

}
