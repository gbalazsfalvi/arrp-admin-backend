package com.arenim.project.translator.springboot.security.authenticationprovider;


import com.arenim.project.translator.domain.admin.AdminDO;
import com.arenim.project.translator.domain.admin.AdminDao;
import com.arenim.project.translator.domain.admin.AdminSecurityManager;
import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.adminsession.AdminSessionDao;
import com.arenim.project.translator.domain.adminsession.RandomString;
import com.arenim.project.translator.repository.auth.AdminSessionDaoMapper;
import com.arenim.project.translator.repository.generator.UniqueidGenerator;
import com.arenim.project.translator.springboot.security.UsernamePasswordAuthentication;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.awt.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.Collections;
import java.util.UUID;

public class PasswordAuthenticationProvider implements AuthenticationProvider {
	private AdminDao adminDao;
	private AdminSessionDao adminSessionDao;
	private UniqueidGenerator uniqueidGenerator;
	private AdminSecurityManager adminSecurityManager;

	public PasswordAuthenticationProvider(AdminDao adminDao, AdminSessionDao adminSessionDao, AdminSessionDaoMapper adminSessionDaoMapper, AdminSecurityManager adminSecurityManager) {
		this.adminDao = adminDao;
		this.adminSessionDao = adminSessionDao;
		this.adminSecurityManager = adminSecurityManager;
		this.uniqueidGenerator = new UniqueidGenerator(adminSessionDaoMapper);
	}

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		UsernamePasswordAuthentication auth = (UsernamePasswordAuthentication) authentication;

		if (auth.getPrincipal() == null || authentication.getCredentials() == null) {
			return null;
		}
		try {
			return getToken(auth);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return authentication;
	}

	@Override
	public boolean supports(Class<?> aClass) {
		return aClass.equals(UsernamePasswordAuthentication.class);
	}

	private UsernamePasswordAuthenticationToken getToken(UsernamePasswordAuthentication auth) throws IOException {

		var admin = adminDao.getByUsername(auth.getUsername());
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("LOGIN 1ST STEP")
			.setColor(Color.red)
			.addField("Muvelet neve", "Login name", true)
			.addField("Admin", auth.getUsername(), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		if (admin == null) {
			throw new BadCredentialsException("Bad credentials");
		}
		var isValid = adminSecurityManager.checkBCrypt(auth.getPassword(),admin.getPassword());
		if (!isValid) {
			throw new BadCredentialsException("Bad credentials");
		}

		var token = new UsernamePasswordAuthenticationToken(
			auth.getUsername(),
			null,
			Collections.singletonList(new SimpleGrantedAuthority("PRE_AUTH_USER"))
		);

		var foundAdmin = this.adminSessionDao.getByAdminId(admin.getId());
		if (foundAdmin != null) {
			this.adminSessionDao.deleteExistedAdminSession(foundAdmin.getAdminId());
		}
		this.adminSessionDao.removeExpiredSessions();

		AdminSessionDO adminSessionDO = getAdminSessionDO(admin);
		this.adminSessionDao.insertAdminSession(adminSessionDO);
		token.setDetails(adminSessionDO);
		return token;
	}

	private AdminSessionDO getAdminSessionDO(AdminDO admin) {
		String sessionId = UUID.randomUUID().toString();
		String otpKey = new RandomString(8).generatePlaintext().toUpperCase();
		String base64OtpKey = Base64.getEncoder().encodeToString(otpKey.getBytes());
		var id = uniqueidGenerator.generateUniqueId();
		Integer otpCounter = 0;
		return new AdminSessionDO(id, admin.getId(), sessionId, base64OtpKey, otpCounter, expiry());
	}

	private LocalDateTime expiry() {
		long EXPIRY_SECONDS = 1800L;
		return LocalDateTime.now().plus(EXPIRY_SECONDS, ChronoUnit.SECONDS);
	}
}
