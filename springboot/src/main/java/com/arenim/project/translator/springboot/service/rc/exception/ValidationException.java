package com.arenim.project.translator.springboot.service.rc.exception;

import com.arenim.project.translator.springboot.service.rc.ReturnCode;

public class ValidationException extends ReturnCodeAwareException {
    private static final long serialVersionUID = -2259723678595464118L;

    public ValidationException(String msg) {
        super(msg);
    }

    public ValidationException(Throwable t) {
        super(t);
    }

    @Override
    public int getRc() {
        return ReturnCode.VALIDATION_ERROR.getCode();
    }
}
