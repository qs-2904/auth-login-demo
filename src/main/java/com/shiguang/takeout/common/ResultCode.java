package com.shiguang.takeout.common;

/**
 * 统一响应状态码
 *
 * 课堂上约定的三个登录相关状态码：
 *   200   —— 成功
 *   400   —— 参数错误（例如空用户名）
 *   4001  —— 认证失败（例如密码错误）
 *
 * 其余状态码用于保持项目原有接口的语义完整。
 */
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    PARAM_ERROR(400, "参数错误"),
    AUTH_FAILED(4001, "账号或密码错误"),
    UNAUTHORIZED(401, "登录已失效，请重新登录"),
    CONFLICT(4002, "资源冲突"),
    SERVER_ERROR(500, "服务器内部错误");

    private final int code;
    private final String msg;

    ResultCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
