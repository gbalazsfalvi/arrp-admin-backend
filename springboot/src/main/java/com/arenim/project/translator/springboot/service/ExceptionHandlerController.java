package com.arenim.project.translator.springboot.service;


import com.arenim.project.translator.springboot.model.ResponseBase;
import com.arenim.project.translator.springboot.service.rc.ReturnCode;
import com.arenim.project.translator.springboot.service.rc.exception.ReturnCodeAwareException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import javax.validation.ConstraintViolationException;

@ControllerAdvice(basePackages = "com.arenim.project.translator.springboot.api")
public class ExceptionHandlerController {

	private static final Logger LOG = LoggerFactory.getLogger(ExceptionHandlerController.class);

	@ExceptionHandler({
		InvalidFormatException.class,
		IllegalStateException.class,
		MethodArgumentNotValidException.class,
		MethodArgumentTypeMismatchException.class,
		ConstraintViolationException.class,
		HttpMessageNotReadableException.class,
		MissingServletRequestParameterException.class,
		IllegalArgumentException.class
	})
	public ResponseEntity<ResponseBase> handleException(Exception exception) {
		var errorCode = ReturnCode.VALIDATION_ERROR.getCode();
		LOG.debug("Validation error (Rc=" + errorCode + ")", exception);
		return ResponseEntity.ok(new ResponseBase().rc(errorCode));
	}

	@ExceptionHandler({
		BadCredentialsException.class,
		AuthenticationException.class
	})
	public ResponseEntity<ResponseBase> handleAuthorizationException() {
		var errorCode = ReturnCode.INVALID_ADMINISTRATOR.getCode();
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
			.body(new ResponseBase().rc(errorCode));
	}

	@ExceptionHandler
	public ResponseEntity<ResponseBase> handleCustomException(Exception exception) {
		if (exception instanceof ReturnCodeAwareException) {
			var rc =((ReturnCodeAwareException) exception).getRc();
			LOG.debug(exception.getMessage() + " (Rc=" + rc + ")", exception);
			return ResponseEntity.ok(new ResponseBase().rc(rc));
		}
		var errorCode = ReturnCode.UNKNOWN_ERROR.getCode();
		LOG.debug(exception.getMessage() + " (Rc=" + errorCode + ")", exception);
		return ResponseEntity.ok(new ResponseBase().rc(errorCode));
	}
}
