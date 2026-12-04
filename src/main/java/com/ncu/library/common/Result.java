package com.ncu.library.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 * 全局统一响应结果类，所有接口都返回这个格式
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {
    private Integer code; // 响应码：200=成功，500=失败
    private String msg;   // 响应提示信息
    private Object data;  // 返回的业务数据

    // 成功响应（带数据）
    public static Result success(Object data) {
        return new Result(200, "操作成功", data);
    }

    // 成功响应（无数据，比如添加、修改、删除）
    public static Result success() {
        return new Result(200, "操作成功", null);
    }

    // 失败响应
    public static Result error(String msg) {
        return new Result(500, msg, null);
    }
}