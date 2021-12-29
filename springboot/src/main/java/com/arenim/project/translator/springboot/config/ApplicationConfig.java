package com.arenim.project.translator.springboot.config;

import com.arenim.project.translator.domain.admin.AdminDao;
import com.arenim.project.translator.domain.admin.AdminSecurityManager;
import com.arenim.project.translator.domain.adminsession.AdminSessionDao;
import com.arenim.project.translator.domain.adminsession.ValidateOtpToken;
import com.arenim.project.translator.domain.email.adminpassword.SendAdminPassword;
import com.arenim.project.translator.domain.email.adminverification.SendAdminVerification;
import com.arenim.project.translator.domain.language.LanguageDao;
import com.arenim.project.translator.domain.otp.DefaultOtpService;
import com.arenim.project.translator.domain.otp.OtpConfigParameter;
import com.arenim.project.translator.domain.otp.OtpService;
import com.arenim.project.translator.domain.otp.RandomSource;
import com.arenim.project.translator.domain.project.ProjectDao;
import com.arenim.project.translator.repository.admin.AdminDaoImpl;
import com.arenim.project.translator.repository.admin.AdminDaoMapper;
import com.arenim.project.translator.repository.auth.AdminSessionDaoImpl;
import com.arenim.project.translator.repository.auth.AdminSessionDaoMapper;
import com.arenim.project.translator.repository.language.LanguageDaoImpl;
import com.arenim.project.translator.repository.language.LanguageDaoMapper;
import com.arenim.project.translator.repository.project.*;
import com.arenim.project.translator.springboot.api.*;
import com.arenim.project.translator.springboot.security.AdminAuthenticationManager;
import com.arenim.project.translator.springboot.security.AdminAuthenticationManagerImpl;
import com.arenim.project.translator.springboot.security.AdminSecurityManagerImpl;
import com.arenim.project.translator.springboot.service.admin.AdminService;
import com.arenim.project.translator.springboot.service.auth.AuthenticationService;
import com.arenim.project.translator.springboot.service.clientapi.ClientApiService;
import com.arenim.project.translator.springboot.service.language.LanguageService;
import com.arenim.project.translator.springboot.service.project.ProjectService;
import com.arenim.project.translator.springboot.service.projectdetails.ProjectDetailsService;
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
	public ProjectApiDelegate projectApiDelegate(ProjectDao projectDao) {
		return new ProjectService(projectDao);
	}

	@Bean
	public AdminApiDelegate adminApiDelegate(AdminDao adminDao, AdminAuthenticationManager adminAuthenticationManager, AdminSecurityManager adminSecurityManager, SendAdminPassword sendAdminPassword) {
		return new AdminService(adminDao, adminAuthenticationManager, adminSecurityManager, sendAdminPassword);
	}

	@Bean
	public ProjectDetailsApiDelegate projectDetailsApiDelegate(ProjectDao projectDao, LanguageDao languageDao) {
		return new ProjectDetailsService(projectDao, languageDao);
	}

	@Bean
	public AuthApiDelegate authApiDelegate(AdminDao adminDao, SendAdminVerification sendAdminVerification) {
		return new AuthenticationService(adminDao, sendAdminVerification);
	}

	@Bean
	AdminAuthenticationManager adminAuthenticationManager() {
		return new AdminAuthenticationManagerImpl();
	}

	@Bean
	LanguageApiDelegate languageApiDelegate(LanguageDao languageDao) {
		return new LanguageService(languageDao);
	}

	@Bean
	ClientApiApiDelegate clientApiApiDelegate(ProjectDao projectDao, LanguageDao languageDao) {
		return new ClientApiService(projectDao, languageDao);
	}

	// Dao's
	@Bean

	public ProjectDao projectDao(ProjectDaoMapper projectDaoMapper, ProjectDetailsKeyDaoMapper projectDetailsKeyDaoMapper, ProjectDetailsValueDaoMapper projectDetailsValueDaoMapper) {
		return new ProjectDaoImpl(projectDaoMapper, projectDetailsKeyDaoMapper, projectDetailsValueDaoMapper);
	}

	@Bean
	public LanguageDao languageDao(LanguageDaoMapper languageDaoMapper) {
		return new LanguageDaoImpl(languageDaoMapper);
	}

	@Bean
	public AdminDao adminDao(AdminDaoMapper adminDaoMapper, AdminSecurityManager adminSecurityManager) {
		return new AdminDaoImpl(adminDaoMapper, adminSecurityManager);
	}

	// Security

	@Bean
	public AdminSecurityManager adminSecurityManager() {
		return new AdminSecurityManagerImpl(RandomSource.getRandom());
	}
}
