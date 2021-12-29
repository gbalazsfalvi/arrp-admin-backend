package com.arenim.project.translator.springboot.service.rc;


import com.arenim.project.translator.springboot.service.rc.exception.*;

public enum ReturnCode {
	OK(0),
	VALIDATION_ERROR(100, ValidationException.class),
	INVALID_ADMINISTRATOR(400, InvalidAdministratorException.class),
	INVALID_ADMINISTRATOR_ALREADY_EXIST(405, AdministratorAlreadyExistException.class),
	PROJECT_NOT_FOUND(604, ProjectNotFoundException.class),
	INVALID_FILE_TYPE(705, ProjectNotFoundException.class),
	INVALID_LANGUAGE(706, InvalidLanguageException.class),
	ALREADY_EXIST_LANGUAGE_IN_PROJECT(605, AlreadyExistLanguageInProjectException.class),
	KEY_ALREADY_EXIST_IN_PROJECT(605, AlreadyExistLanguageInProjectException.class),
	UNKNOWN_ERROR(900, InternalException.class);

	private int code;
	private Class<? extends Exception> wrapper;

	ReturnCode(int code, Class<? extends Exception> wrapper) {
		this.code = code;
		this.wrapper = wrapper;
	}

	ReturnCode(int code) {
		this(code, null);
	}

	public static ReturnCode getReturnCode(int code) {
		ReturnCode result = null;
		for (ReturnCode rc : ReturnCode.values()) {
			if (code == rc.getCode()) {
				result = rc;
				break;
			}
		}

		return result;
	}

	public int getCode() {
		return code;
	}

	public Class<? extends Exception> getWrapper() {
		return wrapper;
	}

	public boolean is(int returnCode) {
		return code == returnCode;
	}
}
