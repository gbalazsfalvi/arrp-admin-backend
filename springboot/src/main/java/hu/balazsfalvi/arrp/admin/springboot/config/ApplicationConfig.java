package hu.balazsfalvi.arrp.admin.springboot.config;

import hu.balazsfalvi.arrp.admin.domain.admin.AdminDao;
import hu.balazsfalvi.arrp.admin.domain.admin.AdminSecurityManager;
import hu.balazsfalvi.arrp.admin.domain.adminsession.AdminSessionDao;
import hu.balazsfalvi.arrp.admin.domain.adminsession.ValidateOtpToken;
import hu.balazsfalvi.arrp.admin.domain.bank.BankDao;
import hu.balazsfalvi.arrp.admin.domain.banlist.BanListDao;
import hu.balazsfalvi.arrp.admin.domain.cars.CarDao;
import hu.balazsfalvi.arrp.admin.domain.carshop.CarShopDao;
import hu.balazsfalvi.arrp.admin.domain.community.CommunityDao;
import hu.balazsfalvi.arrp.admin.domain.duty.DutyDao;
import hu.balazsfalvi.arrp.admin.domain.email.adminpassword.SendAdminPassword;
import hu.balazsfalvi.arrp.admin.domain.email.adminverification.SendAdminVerification;
import hu.balazsfalvi.arrp.admin.domain.inventory.InventoryDao;
import hu.balazsfalvi.arrp.admin.domain.jobgrades.JobGradesDao;
import hu.balazsfalvi.arrp.admin.domain.jobs.JobDao;
import hu.balazsfalvi.arrp.admin.domain.otp.DefaultOtpService;
import hu.balazsfalvi.arrp.admin.domain.otp.OtpConfigParameter;
import hu.balazsfalvi.arrp.admin.domain.otp.OtpService;
import hu.balazsfalvi.arrp.admin.domain.otp.RandomSource;
import hu.balazsfalvi.arrp.admin.domain.user.UserDao;
import hu.balazsfalvi.arrp.admin.repository.admin.AdminDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.admin.AdminDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.auth.AdminSessionDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.auth.AdminSessionDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.bank.BankDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.bank.BankDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.banlist.BanListDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.banlist.BanListDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.cars.CarDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.cars.CarDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.carshop.CarShopDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.carshop.CarShopDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.community.CommunityDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.community.CommunityDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.duty.DutyDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.duty.DutyDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.inventory.InventoryDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.inventory.InventoryDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.jobgrades.JobGradesDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.jobgrades.JobGradesDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.jobs.JobDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.jobs.JobDaoMapper;
import hu.balazsfalvi.arrp.admin.repository.user.UserDaoImpl;
import hu.balazsfalvi.arrp.admin.repository.user.UserDaoMapper;
import hu.balazsfalvi.arrp.admin.springboot.api.*;
import hu.balazsfalvi.arrp.admin.springboot.security.AdminAuthenticationManager;
import hu.balazsfalvi.arrp.admin.springboot.security.AdminAuthenticationManagerImpl;
import hu.balazsfalvi.arrp.admin.springboot.security.AdminSecurityManagerImpl;
import hu.balazsfalvi.arrp.admin.springboot.service.admin.AdminService;
import hu.balazsfalvi.arrp.admin.springboot.service.auth.AuthenticationService;
import hu.balazsfalvi.arrp.admin.springboot.service.bank.BankService;
import hu.balazsfalvi.arrp.admin.springboot.service.banlist.BanListService;
import hu.balazsfalvi.arrp.admin.springboot.service.cars.CarsService;
import hu.balazsfalvi.arrp.admin.springboot.service.carshop.CarShopService;
import hu.balazsfalvi.arrp.admin.springboot.service.community.CommunityService;
import hu.balazsfalvi.arrp.admin.springboot.service.duty.DutyService;
import hu.balazsfalvi.arrp.admin.springboot.service.inventory.InventoryService;
import hu.balazsfalvi.arrp.admin.springboot.service.jobgrades.JobGradesService;
import hu.balazsfalvi.arrp.admin.springboot.service.jobs.JobService;
import hu.balazsfalvi.arrp.admin.springboot.service.user.UserService;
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
