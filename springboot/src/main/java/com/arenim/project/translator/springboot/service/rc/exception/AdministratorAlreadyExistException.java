package com.arenim.project.translator.springboot.service.rc.exception;


import com.arenim.project.translator.springboot.service.rc.ReturnCode;

public class AdministratorAlreadyExistException extends ReturnCodeAwareException {
	private static final long serialVersionUID = -2259723678595464118L;

	public AdministratorAlreadyExistException() {
		super("Administrator already exist");
	}

	public AdministratorAlreadyExistException(String msg) {
		super(msg);
	}

	public AdministratorAlreadyExistException(Throwable t) {
		super(t);
	}

	@Override
	public int getRc() {
		return ReturnCode.INVALID_ADMINISTRATOR_ALREADY_EXIST.getCode();
	}
}
