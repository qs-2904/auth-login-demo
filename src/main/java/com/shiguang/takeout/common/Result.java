package com.shiguang.takeout.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一响应结果
 *
 * 全项目使用 ResultCode 中定义的状态码：
 *   code = 200   成功
 *   code = 400   参数错误（例如空用户名）
 *   code = 4001  认证失败（例如密码错误）
 *   code = 401   未登录 / 登录已失效，前端据此跳回登录页
 *
 * 前端只需要判断 code，不用为每个接口写一套错误处理。
 */
@Data
public class Result<T> implements Serializable {

    private Integer code;
    private String msg;
    private T data;

    public static <T> Result<T> success() {
        return success(ResultCode.SUCCESS.getMsg());
    }

    public static <T> Result<T> success(String msg) {
        Result<T> r = new Result<>();
        r.code = ResultCode.SUCCESS.getCode();
        r.msg = msg;
        return r;
    }

    public static <T> Result<T> success(T data) {
        Result<T> r = success(ResultCode.SUCCESS.getMsg());
        r.data = data;
        return r;
    }

    public static <T> Result<T> success(String msg, T data) {
        Result<T> r = success(msg);
        r.data = data;
        return r;
    }

    public static <T> Result<T> error(String msg) {
        return error(ResultCode.PARAM_ERROR, msg);
    }

    public static <T> Result<T> error(ResultCode resultCode) {
        return error(resultCode, resultCode.getMsg());
    }

    public static <T> Result<T> error(ResultCode resultCode, String msg) {
        return error(resultCode.getCode(), msg);
    }

    public static <T> Result<T> error(Integer code, String msg) {
        Result<T> r = new Result<>();
        r.code = code;
        r.msg = msg;
        return r;
    }
}
