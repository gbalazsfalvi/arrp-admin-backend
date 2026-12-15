package hu.balazsfalvi.arrp.admin.springboot.service.rc.exception;

import org.springframework.security.core.AuthenticationException;

public class InvalidAdministratorException extends AuthenticationException {
	public InvalidAdministratorException() {
		super("Invalid administrator");
	}

	public InvalidAdministratorException(String msg) {
		super(msg);
	}
}
