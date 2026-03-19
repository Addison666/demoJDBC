package com.best.projectB.utils;

public class Result<T> {


    public final static String SUCCESS = "success";
    public final static String ERROR = "error";

    private T data;

    private String message;

    private int code;

    public Result(String message) {
        this.message = message;
        this.code = 200;
    }

    public Result(T data, String message) {
        this.data = data;
        this.message = message;
        this.code = 200;

    }

    public Result(String message, int code) {
        this.message = message;
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
