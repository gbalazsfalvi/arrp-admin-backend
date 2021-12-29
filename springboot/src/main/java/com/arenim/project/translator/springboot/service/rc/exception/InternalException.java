package com.arenim.project.translator.springboot.service.rc.exception;


import com.arenim.project.translator.springboot.service.rc.ReturnCode;

public class InternalException extends ReturnCodeAwareException {
	private static final long serialVersionUID = -4557224086583927097L;

	public InternalException(Throwable t) {
		super(t);
	}

	public InternalException(String msg) {
		super(msg);
	}

	public InternalException(String msg, Throwable t) {
		super(msg, t);
	}

	@Override
	public int getRc() {
		return ReturnCode.UNKNOWN_ERROR.getCode();
	}
}
