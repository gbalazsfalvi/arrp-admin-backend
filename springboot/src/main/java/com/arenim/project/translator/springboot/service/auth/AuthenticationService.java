package com.arenim.project.translator.springboot.service.auth;

import com.arenim.project.translator.domain.admin.AdminDO;
import com.arenim.project.translator.domain.admin.AdminDao;
import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.email.MailLanguage;
import com.arenim.project.translator.domain.email.adminverification.SendAdminVerification;
import com.arenim.project.translator.springboot.api.AuthApiDelegate;
import com.arenim.project.translator.springboot.model.AdminProfile;
import com.arenim.project.translator.springboot.model.UiLanguage;
import com.arenim.project.translator.springboot.model.VerifyResponse;
import com.arenim.project.translator.springboot.service.rc.ReturnCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Base64;
import java.util.stream.Collectors;

public class AuthenticationService implements AuthApiDelegate {

	private AdminDao adminDao;
	private SendAdminVerification sendAdminVerification;

	public AuthenticationService(AdminDao adminDao, SendAdminVerification sendAdminVerification) {
		this.adminDao = adminDao;
		this.sendAdminVerification = sendAdminVerification;
	}

	@Override
	public ResponseEntity<Void> login() throws Exception {
		var adminDetails = getAdminDetails();
		AdminSessionDO adminSessionDO = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var otpToken = new String(Base64.getDecoder().decode(adminSessionDO.getOtpKey()));
		AdminDO admin = adminDao.getById(adminDetails.getAdminId());
		// Email kuldes
//		sendAdminVerification.sendAdminVerification(SendAdminVerification.Credentials.getInstance(
//			admin.getEmail(),
//			adminSessionDO.getOtpKey(),
//			MailLanguage.fromValue(admin.getLanguage()),
//			admin.getTheme()
//		));
		return ResponseEntity.ok().build();
	}

	@Override
	public ResponseEntity<VerifyResponse> verify() throws Exception {
		return ResponseEntity.ok(getVerifyResponse());
	}

	private VerifyResponse getVerifyResponse() {
		var adminDetails = getAdminDetails();
		AdminDO admin = adminDao.getById(adminDetails.getAdminId());
//		var ownedPermissions = this.adminDao.getOwnedPermissions(admin.getId()).stream()
//			.map(AuthMapper.INSTANCE::map)
//			.collect(Collectors.toList());

		var aProfile = new AdminProfile()
			.id(admin.getId())
			.username(admin.getUsername())
			.passwordExpired(admin.getPasswordExpiry() != null)
			.email(admin.getEmail())
			.firstName(admin.getFirstName())
			.lastName(admin.getLastName())
			.role(admin.getRole())
			//.ownedPermissions(ownedPermissions)
			.language(UiLanguage.fromValue(admin.getLanguage()))
			.theme(admin.getTheme());

		return new VerifyResponse()
			.rc(ReturnCode.OK.getCode())
			.adminProfile(aProfile);
	}

	private AdminSessionDO getAdminDetails() {
		var authentication = SecurityContextHolder.getContext().getAuthentication();
		return (AdminSessionDO) authentication.getDetails();
	}

}
