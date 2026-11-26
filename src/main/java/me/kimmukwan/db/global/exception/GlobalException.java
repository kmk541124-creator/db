package me.kimmukwan.db.global.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class GlobalException {

    @ExceptionHandler(CustomException.class)
    public ExceptionResponse handleException(
            CustomException e
    ){
        return ExceptionResponse.from(e.getExceptionMessage(), e.getDetailMessage());
    }
}
