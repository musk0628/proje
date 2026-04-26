package com.movie.utils;

public class ResponseResult<T> {
    private int code;
    private String msg;
    private T data;

    // 成功：只带提示语（增删改使用）
    public static <T> ResponseResult<T> success(String msg) {
        ResponseResult<T> r = new ResponseResult<>();
        r.setCode(200);
        r.setMsg(msg);
        return r;
    }

    // 成功：带提示语+数据（查询使用）
    public static <T> ResponseResult<T> success(String msg, T data) {
        ResponseResult<T> r = new ResponseResult<>();
        r.setCode(200);
        r.setMsg(msg);
        r.setData(data);
        return r;
    }

    // 失败
    public static <T> ResponseResult<T> fail(String msg) {
        ResponseResult<T> r = new ResponseResult<>();
        r.setCode(500);
        r.setMsg(msg);
        return r;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}