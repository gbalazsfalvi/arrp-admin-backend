package com.arenim.project.translator.springboot.service.rc.exception;


import com.arenim.project.translator.springboot.service.rc.ReturnCode;

public class InvalidLanguageException extends ReturnCodeAwareException {
	private static final long serialVersionUID = -2259723678595464118L;

	public InvalidLanguageException() {
		super("Invalid language");
	}

	public InvalidLanguageException(String msg) {
		super(msg);
	}

	public InvalidLanguageException(Throwable t) {
		super(t);
	}

	@Override
	public int getRc() {
		return ReturnCode.INVALID_LANGUAGE.getCode();
	}
}
