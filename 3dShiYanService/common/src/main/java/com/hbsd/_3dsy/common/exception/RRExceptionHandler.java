package com.hbsd._3dsy.common.exception;

//import org.apache.shiro.authz.AuthorizationException;


import com.hbsd._3dsy.common.r.ReturnData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 异常处理器
 * 
 * @author wwx
 * @email wangweixin@pasq.com
 * @date 2017年11月29日
 */
@RestControllerAdvice
public class RRExceptionHandler {
	private Logger logger = LoggerFactory.getLogger(getClass());

	/**
	 * 自定义异常
	 */
	@ExceptionHandler(RRException.class)
	public ReturnData handleRRException(RRException e){
        ReturnData r = new ReturnData();
		r.setCode(e.getCode());
		r.setMsg(e.getMsg());

		return r;
	}

	@ExceptionHandler(DuplicateKeyException.class)
	public ReturnData<String> handleDuplicateKeyException(DuplicateKeyException e){
		logger.error(e.getMessage(), e);
		return new ReturnData<String>().fail("唯一约束冲突，数据库中已存在该记录");
	}

	/*@ExceptionHandler(AuthorizationException.class)
	public R handleAuthorizationException(AuthorizationException e){
		logger.error(e.getMessage(), e);
		return R.fail("没有权限，请联系管理员授权");
	}*/

	@ExceptionHandler(Exception.class)
	public ReturnData handleException(Exception e){
		logger.error(e.getMessage(), e);
		return new ReturnData<String>().error(e.getMessage());
	}
}
