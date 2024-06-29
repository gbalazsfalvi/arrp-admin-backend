package com.arenim.project.translator.springboot.config;

import com.arenim.project.translator.domain.admin.AdminDao;
import com.arenim.project.translator.domain.admin.AdminSecurityManager;
import com.arenim.project.translator.domain.adminsession.AdminSessionDao;
import com.arenim.project.translator.domain.adminsession.ValidateOtpToken;
import com.arenim.project.translator.domain.bank.BankDao;
import com.arenim.project.translator.domain.banlist.BanListDao;
import com.arenim.project.translator.domain.cars.CarDao;
import com.arenim.project.translator.domain.carshop.CarShopDao;
import com.arenim.project.translator.domain.community.CommunityDao;
import com.arenim.project.translator.domain.duty.DutyDao;
import com.arenim.project.translator.domain.email.adminpassword.SendAdminPassword;
import com.arenim.project.translator.domain.email.adminverification.SendAdminVerification;
import com.arenim.project.translator.domain.inventory.InventoryDao;
import com.arenim.project.translator.domain.jobgrades.JobGradesDao;
import com.arenim.project.translator.domain.jobs.JobDao;
import com.arenim.project.translator.domain.otp.DefaultOtpService;
import com.arenim.project.translator.domain.otp.OtpConfigParameter;
import com.arenim.project.translator.domain.otp.OtpService;
import com.arenim.project.translator.domain.otp.RandomSource;
import com.arenim.project.translator.domain.user.UserDao;
import com.arenim.project.translator.repository.admin.AdminDaoImpl;
import com.arenim.project.translator.repository.admin.AdminDaoMapper;
import com.arenim.project.translator.repository.auth.AdminSessionDaoImpl;
import com.arenim.project.translator.repository.auth.AdminSessionDaoMapper;
import com.arenim.project.translator.repository.bank.BankDaoImpl;
import com.arenim.project.translator.repository.bank.BankDaoMapper;
import com.arenim.project.translator.repository.banlist.BanListDaoImpl;
import com.arenim.project.translator.repository.banlist.BanListDaoMapper;
import com.arenim.project.translator.repository.cars.CarDaoImpl;
import com.arenim.project.translator.repository.cars.CarDaoMapper;
import com.arenim.project.translator.repository.carshop.CarShopDaoImpl;
import com.arenim.project.translator.repository.carshop.CarShopDaoMapper;
import com.arenim.project.translator.repository.community.CommunityDaoImpl;
import com.arenim.project.translator.repository.community.CommunityDaoMapper;
import com.arenim.project.translator.repository.duty.DutyDaoImpl;
import com.arenim.project.translator.repository.duty.DutyDaoMapper;
import com.arenim.project.translator.repository.inventory.InventoryDaoImpl;
import com.arenim.project.translator.repository.inventory.InventoryDaoMapper;
import com.arenim.project.translator.repository.jobgrades.JobGradesDaoImpl;
import com.arenim.project.translator.repository.jobgrades.JobGradesDaoMapper;
import com.arenim.project.translator.repository.jobs.JobDaoImpl;
import com.arenim.project.translator.repository.jobs.JobDaoMapper;
import com.arenim.project.translator.repository.user.UserDaoImpl;
import com.arenim.project.translator.repository.user.UserDaoMapper;
import com.arenim.project.translator.springboot.api.*;
import com.arenim.project.translator.springboot.security.AdminAuthenticationManager;
import com.arenim.project.translator.springboot.security.AdminAuthenticationManagerImpl;
import com.arenim.project.translator.springboot.security.AdminSecurityManagerImpl;
import com.arenim.project.translator.springboot.service.admin.AdminService;
import com.arenim.project.translator.springboot.service.auth.AuthenticationService;
import com.arenim.project.translator.springboot.service.bank.BankService;
import com.arenim.project.translator.springboot.service.banlist.BanListService;
import com.arenim.project.translator.springboot.service.cars.CarsService;
import com.arenim.project.translator.springboot.service.carshop.CarShopService;
import com.arenim.project.translator.springboot.service.community.CommunityService;
import com.arenim.project.translator.springboot.service.duty.DutyService;
import com.arenim.project.translator.springboot.service.inventory.InventoryService;
import com.arenim.project.translator.springboot.service.jobgrades.JobGradesService;
import com.arenim.project.translator.springboot.service.jobs.JobService;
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
	public BanlistApiDelegate banlistApiDelegate(BanListDao banListDao) {
		return new BanListService(banListDao);
	}

	@Bean
	public JobsApiDelegate jobsApiDelegate(JobDao jobDao) {
		return new JobService(jobDao);
	}

	@Bean
	public AuthApiDelegate authApiDelegate(AdminDao adminDao, SendAdminVerification sendAdminVerification) {
		return new AuthenticationService(adminDao, sendAdminVerification);
	}

	@Bean
	public JobgradesApiDelegate jobgradesApiDelegate(JobGradesDao jobGradesDao) {
		return new JobGradesService(jobGradesDao);
	}

	@Bean
	public CarsApiDelegate carsApiDelegate(CarDao carDao) {
		return new CarsService(carDao);
	}

	@Bean
	public BankApiDelegate bankApiDelegate(BankDao bankDao) {
		return new BankService(bankDao);
	}

	@Bean
	public InventoryApiDelegate inventoryApiDelegate(InventoryDao inventoryDao) {
		return new InventoryService(inventoryDao);
	}

	@Bean
	public CarshopApiDelegate carshopApiDelegate(CarShopDao carShopDao) {
		return new CarShopService(carShopDao);
	}

	@Bean
	public DutyApiDelegate dutyApiDelegate(DutyDao dutyDao) {
		return new DutyService(dutyDao);
	}

	@Bean
	public CommunityApiDelegate communityApiDelegate(CommunityDao communityDao) {
		return new CommunityService(communityDao);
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

	@Bean
	public JobDao jobDao(JobDaoMapper jobDaoMapper) {
		return new JobDaoImpl(jobDaoMapper);
	}

	@Bean
	public BanListDao banListDao(BanListDaoMapper banListDaoMapper) {
		return new BanListDaoImpl(banListDaoMapper);
	}

	@Bean
	public JobGradesDao jobGradesDao(JobGradesDaoMapper jobGradesDaoMapper) {
		return new JobGradesDaoImpl(jobGradesDaoMapper);
	}

	@Bean
	public BankDao bankDao(BankDaoMapper bankDaoMapper) {
		return new BankDaoImpl(bankDaoMapper);
	}

	@Bean
	public CarDao carDao(CarDaoMapper carDaoMapper) {
		return new CarDaoImpl(carDaoMapper);
	}

	@Bean
	public InventoryDao inventoryDao(InventoryDaoMapper inventoryDaoMapper) {
		return new InventoryDaoImpl(inventoryDaoMapper);
	}

	@Bean
	public CarShopDao carShopDao(CarShopDaoMapper carShopDaoMapper) {
		return new CarShopDaoImpl(carShopDaoMapper);
	}

	@Bean
	public DutyDao dutyDao(DutyDaoMapper dutyDaoMapper) {
		return new DutyDaoImpl(dutyDaoMapper);
	}

	@Bean
	public CommunityDao communityDao(CommunityDaoMapper communityDaoMapper) {
		return new CommunityDaoImpl(communityDaoMapper);
	}

	// Security

	@Bean
	public AdminSecurityManager adminSecurityManager() {
		return new AdminSecurityManagerImpl(RandomSource.getRandom());
	}
}
