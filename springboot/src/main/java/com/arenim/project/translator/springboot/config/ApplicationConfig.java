package com.arenim.project.translator.springboot.config;

import com.arenim.project.translator.domain.admin.AdminDao;
import com.arenim.project.translator.domain.admin.AdminSecurityManager;
import com.arenim.project.translator.domain.adminsession.AdminSessionDao;
import com.arenim.project.translator.domain.adminsession.ValidateOtpToken;
import com.arenim.project.translator.domain.email.adminpassword.SendAdminPassword;
import com.arenim.project.translator.domain.email.adminverification.SendAdminVerification;
import com.arenim.project.translator.domain.otp.DefaultOtpService;
import com.arenim.project.translator.domain.otp.OtpConfigParameter;
import com.arenim.project.translator.domain.otp.OtpService;
import com.arenim.project.translator.domain.otp.RandomSource;
import com.arenim.project.translator.domain.user.UserDao;
import com.arenim.project.translator.repository.admin.AdminDaoImpl;
import com.arenim.project.translator.repository.admin.AdminDaoMapper;
import com.arenim.project.translator.repository.auth.AdminSessionDaoImpl;
import com.arenim.project.translator.repository.auth.AdminSessionDaoMapper;
import com.arenim.project.translator.repository.user.UserDaoImpl;
import com.arenim.project.translator.repository.user.UserDaoMapper;
import com.arenim.project.translator.springboot.api.AdminApiDelegate;
import com.arenim.project.translator.springboot.api.AuthApiDelegate;
import com.arenim.project.translator.springboot.api.UserApiDelegate;
import com.arenim.project.translator.springboot.security.AdminAuthenticationManager;
import com.arenim.project.translator.springboot.security.AdminAuthenticationManagerImpl;
import com.arenim.project.translator.springboot.security.AdminSecurityManagerImpl;
import com.arenim.project.translator.springboot.service.admin.AdminService;
import com.arenim.project.translator.springboot.service.auth.AuthenticationService;
import com.arenim.project.translator.springboot.service.user.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.AuthenticationEntryPoint;

@Configuration
public class ApplicationConfig {

	@Bean
	OtpService otpService(OtpConfigParameter otpConfigParameter) {
		return new DefaultOtpService(otpConfigParameter);
	}

	@Bean
	ValidateOtpToken validateOtpToken(OtpService otpService,
									  OtpConfigParameter otpConfigParameter,
									  AdminSessionDao adminSessionDao) {
		return new ValidateOtpToken(otpService, otpConfigParameter, adminSessionDao);
	}

	@Bean
	public AdminSessionDao adminSessionDao(AdminSessionDaoMapper adminSessionDaoMapper) {
		return new AdminSessionDaoImpl(adminSessionDaoMapper);
	}

	@Bean
	OtpConfigParameter otpConfigParameter() {
		return new OtpConfigParameter()
			.withAlgorithm("HmacSHA1")
			.withLength(8)
			.withWindowSize(10);
	}

	@Bean
	public AuthenticationEntryPoint authenticationEntryPoint() {
		return new DefaultUnauthorizedEntryPoint();
	}

	// Services

	@Bean
	public AdminApiDelegate adminApiDelegate(AdminDao adminDao, AdminAuthenticationManager adminAuthenticationManager, AdminSecurityManager adminSecurityManager, SendAdminPassword sendAdminPassword) {
		return new AdminService(adminDao, adminAuthenticationManager, adminSecurityManager, sendAdminPassword);
	}

	@Bean
	public UserApiDelegate userApiDelegate(UserDao userDao) {
		return new UserService(userDao);
	}

	@Bean
	public AuthApiDelegate authApiDelegate(AdminDao adminDao, SendAdminVerification sendAdminVerification) {
		return new AuthenticationService(adminDao, sendAdminVerification);
	}

	@Bean
	AdminAuthenticationManager adminAuthenticationManager() {
		return new AdminAuthenticationManagerImpl();
	}


	// Dao's


	@Bean
	public AdminDao adminDao(AdminDaoMapper adminDaoMapper, AdminSecurityManager adminSecurityManager) {
		return new AdminDaoImpl(adminDaoMapper, adminSecurityManager);
	}

	@Bean
	public UserDao userDao(UserDaoMapper userDaoMapper) {
		return new UserDaoImpl(userDaoMapper);
	}

	// Security

	@Bean
	public AdminSecurityManager adminSecurityManager() {
		return new AdminSecurityManagerImpl(RandomSource.getRandom());
	}
}
