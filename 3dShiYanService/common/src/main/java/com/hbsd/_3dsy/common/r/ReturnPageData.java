package com.hbsd._3dsy.common.r;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.vo.ResponseCode;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import net.sf.json.JSONObject;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;


@ApiModel
public class ReturnPageData<E> implements Serializable {

    private static final long serialVersionUID = -187570094792271948L;

    /**
     * 操作结果的状态码，具体定义参见ResponseCode类的定义
     */
    @ApiModelProperty(value = "状态码 20000成功 99登录失效 98服务器内部错误 其他状态均为失败")
    protected int code;

    /**
     * 操作结果的描述信息，可作为页面提示信息使用
     */
    @ApiModelProperty(value = "描述")
    protected String msg;

    /**
     * 返回的业务数据
     */
    @ApiModelProperty(value = "业务参数")
    protected ReturnPageDataList<E> data;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
        if (code == 20000) {
            this.msg = "success";
        }
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String message) {
        this.msg = message;
    }

    public ReturnPageDataList getData() {
        return data;
    }

    public void setData(ReturnPageDataList data) {
        this.data = data;
    }

    /**
     * 有参构造方法
     *
     * @param
     */
    public ReturnPageData() {

    }

    public ReturnPageData(int code, String message, ReturnPageDataList data) {
        this.code = code;
        this.msg = message;
        this.data = data;
    }

    public ReturnPageData<String> ok() {
        ReturnPageData<String> data = new ReturnPageData<String>();
        data.setCode(ResponseCode.SUCCESS);
        data.setMsg(ResponseCode.SUCCESS_MSG);
        data.setData(null);
        return data;
    }

    public ReturnPageData ok(IPage page) {
        ReturnPageData<Object> data = new ReturnPageData<Object>();
        ReturnPageDataList returnPageDataList = new ReturnPageDataList();
        returnPageDataList.setItems(page.getRecords());
        returnPageDataList.setTotal(page.getTotal());
        data.setCode(ResponseCode.SUCCESS);
        data.setMsg(ResponseCode.SUCCESS_MSG);
        data.setData(returnPageDataList);
        return data;
    }

    public ReturnPageData<String> failToken(String message) {
        ReturnPageData<String> data = new ReturnPageData<String>();
        data.setCode(ResponseCode.ERROR_TOKEN);
        data.setMsg(StringUtils.isBlank(message) ? ResponseCode.TOKEN_FALI : message);
        data.setData(null);
        return data;
    }

    public ReturnPageData<String> fail(String message) {
        ReturnPageData<String> data = new ReturnPageData<String>();
        data.setCode(ResponseCode.FAIL);
        data.setMsg(message);
        data.setData(null);
        return data;
    }

    public ReturnPageData<String> failCode() {
        ReturnPageData<String> data = new ReturnPageData<String>();
        data.setCode(ResponseCode.noList);
        data.setMsg("");
        data.setData(null);
        return data;
    }

    public ReturnPageData<String> error(String message) {
        ReturnPageData<String> data = new ReturnPageData<String>();
        data.setCode(ResponseCode.ERROR);
        data.setMsg(message == null ? ResponseCode.ERROR_MSG : message);
        data.setData(null);
        return data;
    }

    public ReturnPageData<String> error() {
        ReturnPageData<String> data = new ReturnPageData<String>();
        data.setCode(ResponseCode.ERROR);
        data.setMsg(ResponseCode.ERROR_MSG);
        data.setData(null);
        return data;
    }

    public ReturnPageData fromResultJson(JSONObject resultObj) {
        ReturnPageData returnData = (ReturnPageData) JSONObject.toBean(resultObj, ReturnPageData.class);
        return returnData;
    }
}
