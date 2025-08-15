package com.hbsd._3dsy.common.r;


import com.hbsd._3dsy.common.vo.ResponseCode;
import com.hbsd._3dsy.st.entity.Term;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import net.sf.json.JSONObject;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;


@ApiModel
public class ReturnData<E> implements Serializable {

    private static final long serialVersionUID = -187570094792271948L;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    /**
     * 成功标志
     */
    @ApiModelProperty(value = "成功标志")
    protected boolean success;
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
    protected E data;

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

    public E getData() {
        return data;
    }

    public void setData(E data) {
        this.data = data;
    }

    /**
     * 有参构造方法
     *
     * @param
     */
    public ReturnData() {

    }

    public ReturnData(int code, String message, E data) {
        this.code = code;
        this.success=this.code == ResponseCode.SUCCESS;
        this.msg = message;
        this.data = data;
    }

    public ReturnData<E> ok(ReturnData<Term> termData) {
        ReturnData<E> data = new ReturnData<E>();
        data.setSuccess(true);
        data.setCode(ResponseCode.SUCCESS);
        data.setMsg(ResponseCode.SUCCESS_MSG);
        data.setData(null);
        return data;
    }
    public ReturnData<E> okSetMsg(String msg) {
        ReturnData<E> data = new ReturnData<E>();
        data.setSuccess(true);
        data.setCode(ResponseCode.SUCCESS);
        data.setMsg(msg);
        data.setData(null);
        return data;
    }
    public ReturnData<E> ok(E obj) {
        ReturnData<E> data = new ReturnData<E>();
        data.setSuccess(true);
        data.setCode(ResponseCode.SUCCESS);
        data.setMsg(ResponseCode.SUCCESS_MSG);
        data.setData(obj);
        return data;
    }

    public ReturnData<E> failToken(String message) {
        ReturnData<E> data = new ReturnData<E>();
        data.setSuccess(false);
        data.setCode(ResponseCode.ERROR_TOKEN);
        data.setMsg(StringUtils.isBlank(message) ? ResponseCode.TOKEN_FALI : message);
        data.setData(null);
        return data;
    }

    public ReturnData<E> fail(String message) {
        ReturnData<E> data = new ReturnData<E>();
        data.setSuccess(false);
        data.setCode(ResponseCode.FAIL);
        data.setMsg(message);
        data.setData(null);
        return data;
    }

    public ReturnData<E> failCode() {
        ReturnData<E> data = new ReturnData<E>();
        data.setSuccess(false);
        data.setCode(ResponseCode.noList);
        data.setMsg("");
        data.setData(null);
        return data;
    }

    public ReturnData<E> error(String message) {
        ReturnData<E> data = new ReturnData<E>();
        data.setCode(ResponseCode.ERROR);
        data.setSuccess(false);
        data.setMsg(message == null ? ResponseCode.ERROR_MSG : message);
        data.setData(null);
        return data;
    }

    public ReturnData<E> error() {
        ReturnData<E> data = new ReturnData<E>();
        data.setCode(ResponseCode.ERROR);
        data.setSuccess(false);
        data.setMsg(ResponseCode.ERROR_MSG);
        data.setData(null);
        return data;
    }

    public ReturnData fromResultJson(JSONObject resultObj) {
        ReturnData returnData = (ReturnData) JSONObject.toBean(resultObj, ReturnData.class);
        return returnData;
    }
}
