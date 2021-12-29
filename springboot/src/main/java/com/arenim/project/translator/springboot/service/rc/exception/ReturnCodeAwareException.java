package com.arenim.project.translator.springboot.service.rc.exception;

import java.util.Map;

public abstract class ReturnCodeAwareException extends RuntimeException {
	private static final long serialVersionUID = -8555130305564859830L;
	protected Map<String, Object> props = null;

	public ReturnCodeAwareException() {
	}

	public ReturnCodeAwareException(Throwable t) {
		super(t);
	}

	public ReturnCodeAwareException(String msg) {
		super(msg);
	}

	public ReturnCodeAwareException(String msg, Throwable t) {
		super(msg, t);
	}

	public abstract int getRc();
}
