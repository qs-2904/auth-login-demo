package com.shiguang.takeout.common;

/**
 * 业务异常
 *
 * 用法：service 层发现业务规则不满足时，直接 throw new BusinessException(...)。
 * 不用写 try-catch —— 由 GlobalExceptionHandler 统一捕获并转成带业务码的 Result。
 *
 * 默认使用 ResultCode.PARAM_ERROR(400)；登录认证失败时显式传
 * ResultCode.AUTH_FAILED(4001)，这样全局处理器能返回课堂要求的状态码。
 */
public class BusinessException extends RuntimeException {

    private final Integer code;

    public BusinessException(String message) {
        this(ResultCode.PARAM_ERROR, message);
    }

    public BusinessException(ResultCode resultCode) {
        this(resultCode, resultCode.getMsg());
    }

    public BusinessException(ResultCode resultCode, String message) {
        super(message);
        this.code = resultCode.getCode();
    }

    public Integer getCode() {
        return code;
    }
}
