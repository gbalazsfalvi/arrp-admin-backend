package com.arenim.project.translator.springboot.service.admin;

import com.arenim.project.translator.domain.admin.AdminDO;
import com.arenim.project.translator.domain.admin.AdminDao;
import com.arenim.project.translator.domain.admin.AdminSecurityManager;
import com.arenim.project.translator.domain.admin.GeneratedAdminPasswordDO;
import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.email.adminpassword.SendAdminPassword;
import com.arenim.project.translator.springboot.api.AdminApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.security.AdminAuthenticationManager;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import com.arenim.project.translator.springboot.service.rc.exception.AdministratorAlreadyExistException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.stream.Collectors;

public class AdminService implements AdminApiDelegate {

	private AdminDao adminDao;
	private AdminAuthenticationManager adminAuthenticationManager;
	private AdminSecurityManager adminSecurityManager;
	private SendAdminPassword sendAdminPassword;

	public AdminService(AdminDao adminDao, AdminAuthenticationManager adminAuthenticationManager, AdminSecurityManager adminSecurityManager, SendAdminPassword sendAdminPassword) {
		this.adminDao = adminDao;
		this.adminAuthenticationManager = adminAuthenticationManager;
		this.adminSecurityManager = adminSecurityManager;
		this.sendAdminPassword = sendAdminPassword;
	}

	@Override
	public ResponseEntity<CreateAdminResponse> createAdmin(CreateAdminRequest createAdminRequest) throws IOException {
		var generatedPassword = generateRandomPassword();

		var request = AdminMapper.INSTANCE.map(createAdminRequest.getAdmin());
		var generatedPw = adminDao.createAdmin(request, generatedPassword);
//		sendAdminPassword.sendAdminPassword(SendAdminPassword.Credentials.getInstance(
//			request.getEmail(),
//			request.getUsername(),
//			generatedPw,
//			MailLanguage.fromValue("HU"),
//			"purple")
//
//		);
		var response = new CreateAdminResponse();
		response.setRc(0);
		response.setGeneratedPassword(generatedPw);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.RED)
			.addField("Művelet neve", "createAdmin", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<PageAdminsResponse> pageAdmins(PageAdminsRequest request) {
		var searchCriteria = AdminMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = adminDao.pageAdmins(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(AdminMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageAdminsResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}


	@Override
	public ResponseEntity<DeleteAdminsResponse> deleteAdmins(DeleteAdminsRequest request) throws IOException {
		adminDao.deleteAdmins(request.getIds());
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Delete")
			.setColor(Color.CYAN)
			.addField("Művelet neve", "deleteAdmins", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(DeleteAdminsResponse.class));
	}

	@Override
	public ResponseEntity<ModifyAdminResponse> modifyAdmin(ModifyAdminRequest request) throws IOException {
		var mappedRequest = AdminMapper.INSTANCE.map(request.getAdmin());
		Boolean adminExist = adminDao.isAdminExist(mappedRequest.getId());
		if (!adminExist) {
			throw new AdministratorAlreadyExistException();
		}
		if (request.getAdmin().getOldPassword() != null) {
			Boolean valid = adminDao.checkPassword(mappedRequest.getId(), mappedRequest.getOldPassword());
			if (!valid) {
				throw new AdministratorAlreadyExistException();
			}
		}

		adminDao.modifyAdmin(mappedRequest);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.ORANGE)
			.addField("Művelet neve", "modifyAdmin", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ModifyAdminResponse.class));
	}

	@Override
	public ResponseEntity<ResponseBase> changeExpiredPassword(ChangeExpiredPasswordRequest request) throws Exception {
		var adminSession = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var admin = adminDao.getById(adminSession.getAdminId());
		admin.setPasswordExpiry(null);
		//String newPassword = new String(Base64.getDecoder().decode(request.getNewPassword()));
		String passwordHash = adminAuthenticationManager.generateSha1Hash(request.getNewPassword());
		String hashedPw = adminSecurityManager.hashPassword(passwordHash);
		adminDao.updatePassword(admin.getId(), hashedPw);
		// adminDao.modifyAdmin(AdminMapper.INSTANCE.mapToModifyDO(admin));
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}

	@Override
	public ResponseEntity<ResponseBase> changeAdminPassword(ChangeAdminPasswordRequest request) throws Exception {
		var adminSession = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var admin = adminDao.getById(adminSession.getAdminId());
		admin.setPasswordExpiry(null);
		String currentPassword = new String(Base64.getDecoder().decode(request.getOldPassword()));
		String storedPassword = admin.getPassword();
		if (!adminSecurityManager.checkBCrypt(currentPassword, storedPassword)) {
			throw new Exception("Invalid password");
		}
		String newPassword = new String(Base64.getDecoder().decode(request.getNewPassword()));
		String passwordHash = adminSecurityManager.hashPassword(newPassword);
		adminDao.updatePassword(admin.getId(), passwordHash);
		adminDao.modifyAdmin(AdminMapper.INSTANCE.mapToModifyDO(admin));

		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}

	private GeneratedAdminPasswordDO generateRandomPassword() {
		var password = adminAuthenticationManager.generateRandomPassword();
		var sha1Hashed = adminAuthenticationManager.generateSha1Hash(password);
		var base64Encoded = adminAuthenticationManager.encodeBase64(password);
		return new GeneratedAdminPasswordDO(password, sha1Hashed, base64Encoded);
	}

	@Override
	public ResponseEntity<CreateAdminResponse> resetAdminValidity(ResetAdminPasswordRequest request) throws Exception {
		AdminDO adminDO = adminDao.getById(request.getId());
		adminDO.setPasswordExpiry(LocalDateTime.now());
		var generatedPassword = generateRandomPassword();
		//String hashedPassword = adminSecurityManager.hashPassword(passwordSha1);
		var hashedPw = adminSecurityManager.hashPassword(generatedPassword.getSha1Hashed());
		adminDao.resetPassword(adminDO.getId(), hashedPw);
//		sendAdminPassword.sendAdminPassword(SendAdminPassword.Credentials.getInstance(
//			adminDO.getEmail(),
//			adminDO.getUsername(),
//			generatedPassword.getPlainText(),
//			MailLanguage.fromValue(adminDO.getLanguage()),
//			adminDO.getTheme()
//		));
		var response = new CreateAdminResponse();
		response.setRc(0);
		response.setGeneratedPassword(generatedPassword.getPlainText());
		return ResponseEntity.ok(response);
	}



	@Override
	public ResponseEntity<ResponseBase> updateLanguage(UpdateAdminLanguageRequest request) throws Exception {
		adminDao.updateLanguage(request.getId(), request.getLanguage().getValue());
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}

	@Override
	public ResponseEntity<ResponseBase> updateTheme(UpdateAdminThemeRequest request) throws Exception {
		adminDao.updateTheme(request.getId(), request.getTheme());
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}
}
