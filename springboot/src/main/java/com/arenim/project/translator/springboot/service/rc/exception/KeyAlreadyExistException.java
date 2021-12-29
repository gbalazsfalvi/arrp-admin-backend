package com.arenim.project.translator.springboot.service.rc.exception;


import com.arenim.project.translator.springboot.service.rc.ReturnCode;

public class KeyAlreadyExistException extends ReturnCodeAwareException {
	private static final long serialVersionUID = -2259723678595464118L;

	public KeyAlreadyExistException() {
		super("Key already exist");
	}

	public KeyAlreadyExistException(String msg) {
		super(msg);
	}

	public KeyAlreadyExistException(Throwable t) {
		super(t);
	}

	@Override
	public int getRc() {
		return ReturnCode.KEY_ALREADY_EXIST_IN_PROJECT.getCode();
	}
}
