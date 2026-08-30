package com.zhyp.mall.common.exception;

import com.zhyp.mall.common.response.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e) {
        return Result.error(e.getCode(), e.getMessage());
    }

    /**
     * 参数校验异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValidationException(
            MethodArgumentNotValidException e) {

        String message = e.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        return Result.error(400, message);
    }

    /**
     * 未知系统异常
     */
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {

        // 服务端记录完整异常
        log.error("系统异常", e);

        // 不把数据库、SQL、堆栈等信息暴露给客户端
        return Result.error(500, "系统异常，请稍后再试");
    }
}