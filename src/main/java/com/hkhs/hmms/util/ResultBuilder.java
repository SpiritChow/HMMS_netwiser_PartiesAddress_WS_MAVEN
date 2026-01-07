package com.hkhs.hmms.util;

/**
 * @author tw
 */
public class ResultBuilder {

	public static Result buildResult() {
		Result result = new Result();
		return result;
	}

	public static Result buildResult(Result result) {
		return result;
	}

	public static Result buildResult(String msg) {
		Result result = new Result();
		result.setMsg(msg);
		return result;
	}
	public static Result buildResult(int code,String msg) {
		Result result = new Result();
		result.setErrorCode(code);
		result.setMsg(msg);
		return result;
	}
	
	public static Result buildSuccessResult() {
		Result result = new Result();
		result.setErrorCode(Result.ERROR_CODE_SUCCESS);
		return result;
	}

	public static Result buildSuccessResult(Object data) {
		Result result = new Result();
		result.setErrorCode(Result.ERROR_CODE_SUCCESS).setResult(data);
		return result;
	}

	public static Result buildSuccessResult(Object data, int total) {
		Result result = new Result();
		result.setErrorCode(Result.ERROR_CODE_SUCCESS).setResult(data).setTotal(total);
		return result;
	}

	public static Result buildServerFailResult(String msg) {
		Result result = new Result();
		result.setErrorCode(Result.ERROR_CODE_FAIL).setMsg(msg);
		return result;
	}
}
