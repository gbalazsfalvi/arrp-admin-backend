package com.arenim.project.translator.springboot.service.rc.exception;


import com.arenim.project.translator.springboot.service.rc.ReturnCode;

public class InvalidFileTypeException extends ReturnCodeAwareException {
	private static final long serialVersionUID = -2259723678595464118L;

	public InvalidFileTypeException() {
		super("Invalid file type");
	}

	public InvalidFileTypeException(String msg) {
		super(msg);
	}

	public InvalidFileTypeException(Throwable t) {
		super(t);
	}

	@Override
	public int getRc() {
		return ReturnCode.INVALID_FILE_TYPE.getCode();
	}
}
