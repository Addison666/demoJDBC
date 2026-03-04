package com.best.projectB.exception;


import com.best.projectB.utils.Result;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class BaseExceptionHandler {
    //1001 —用户不存在

    @ExceptionHandler(value = RuntimeException.class)
    public ResponseEntity<Result<?>> handleException(RuntimeException e) {
        return ResponseEntity.ok(new Result<>(e.getMessage(), 1001));
    }



    @ExceptionHandler(value = FPVNotFoundException.class)
    public ResponseEntity<Result<?>> handleFPVException(FPVNotFoundException e) {
        return ResponseEntity.ok(new Result<>(e.getMessage(), 2001));
    }

    @ExceptionHandler(value = UserNotFoundException.class)
    public ResponseEntity<Result<?>> handleUserNotFoundException(UserNotFoundException e) {
        return ResponseEntity.ok(new Result<>(e.getMessage(), 1001));
    }


}
