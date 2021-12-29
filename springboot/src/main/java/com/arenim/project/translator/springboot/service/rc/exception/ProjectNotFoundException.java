package com.arenim.project.translator.springboot.service.rc.exception;


import com.arenim.project.translator.springboot.service.rc.ReturnCode;

public class ProjectNotFoundException extends ReturnCodeAwareException {
	private static final long serialVersionUID = -2259723678595464118L;

	public ProjectNotFoundException() {
		super("Project not found");
	}

	public ProjectNotFoundException(String msg) {
		super(msg);
	}

	public ProjectNotFoundException(Throwable t) {
		super(t);
	}

	@Override
	public int getRc() {
		return ReturnCode.PROJECT_NOT_FOUND.getCode();
	}
}
