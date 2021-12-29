package com.arenim.project.translator.springboot.service.rc.exception;


import com.arenim.project.translator.springboot.service.rc.ReturnCode;

public class AlreadyExistLanguageInProjectException extends ReturnCodeAwareException {
	private static final long serialVersionUID = -2259723678595464118L;

	public AlreadyExistLanguageInProjectException() {
		super("Already exist language in project");
	}

	public AlreadyExistLanguageInProjectException(String msg) {
		super(msg);
	}

	public AlreadyExistLanguageInProjectException(Throwable t) {
		super(t);
	}

	@Override
	public int getRc() {
		return ReturnCode.ALREADY_EXIST_LANGUAGE_IN_PROJECT.getCode();
	}
}
