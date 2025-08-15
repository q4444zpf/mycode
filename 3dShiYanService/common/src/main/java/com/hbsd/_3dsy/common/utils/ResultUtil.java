package com.hbsd._3dsy.common.utils;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.vo.ResponseCode;

/**
 * @author Exrick
 */
public class ResultUtil<T> {

    private ReturnData<T> result;

    public ResultUtil(){
        result = new ReturnData<>();
        result.setSuccess(true);
        result.setData(null);
        result.setMsg("success");
        result.setCode(ResponseCode.SUCCESS);
    }

    public ReturnData<T> setData(T t){
        this.result.setData(t);
        result.setSuccess(true);
        this.result.setCode(ResponseCode.SUCCESS);
        return this.result;
    }

    public ReturnData<T> setSuccessMsg(String msg){
        this.result.setSuccess(true);
        this.result.setMsg(msg);
        this.result.setCode(ResponseCode.SUCCESS);
        this.result.setData(null);
        return this.result;
    }

    public ReturnData<T> setData(T t, String msg){
        this.result.setData(t);
        this.result.setCode(ResponseCode.SUCCESS);
        this.result.setMsg(msg);
        return this.result;
    }

    public ReturnData<T> setErrorMsg(String msg){
        this.result.setSuccess(false);
        this.result.setMsg(msg);
        this.result.setCode(ResponseCode.ERROR);
        return this.result;
    }

    public ReturnData<T> setErrorMsg(Integer code, String msg){
        this.result.setSuccess(false);
        this.result.setMsg(msg);
        this.result.setCode(code);
        return this.result;
    }

    public static <T> ReturnData<T> data(T t){
        return new ResultUtil<T>().setData(t);
    }

    public static <T> ReturnData<T> data(T t, String msg){
        return new ResultUtil<T>().setData(t, msg);
    }

    public static <T> ReturnData<T> success(String msg){
        return new ResultUtil<T>().setSuccessMsg(msg);
    }

    public static <T> ReturnData<T> error(String msg){
        return new ResultUtil<T>().setErrorMsg(msg);
    }

    public static <T> ReturnData<T> error(Integer code, String msg){
        return new ResultUtil<T>().setErrorMsg(code, msg);
    }
}
