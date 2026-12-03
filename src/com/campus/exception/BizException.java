package com.campus.exception;

// 业务异常：只用于“用户可以修正的输入/状态问题”，
// Servlet 捕获后把 message 回填表单，不打印异常栈、不返回 500。
public class BizException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public BizException(String message) {
        super(message);
    }
}
