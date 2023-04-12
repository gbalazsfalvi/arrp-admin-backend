package com.arenim.project.translator.springboot.security;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.filter.GenericFilterBean;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.io.IOException;
import java.util.Optional;
import java.util.StringTokenizer;

public class AuthenticationFilter extends GenericFilterBean {

	private AuthenticationManager authenticationManager;
	private static AntPathRequestMatcher loginMatcher = new AntPathRequestMatcher("/translator/service/auth/login");

	public AuthenticationFilter() {
	}

	public void setAuthenticationManager(AuthenticationManager authenticationManager) {
		this.authenticationManager = authenticationManager;
	}
	@Override
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
		try {
			var request = (HttpServletRequest) servletRequest;
			if (request.getRequestURI().contains("/translator/service")) {
				Authentication authentication = getAuthentication(request);
				DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
				webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
				webhook.addEmbed(new DiscordWebhook.EmbedObject()
					.setTitle("admin.example.com")
					.setDescription("LOGIN 1ST STEP")
					.setColor(Color.pink)
					.addField("Muvelet neve", "Login name", true)
					.addField("IP:", getClientIpAddress(request), false)
					//.addField("3rd Field", "No-Inline", false)
					.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
					.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
					.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
					.setUrl("http://admin.example.com"));
				webhook.execute();
				tryAuthenticate(authentication);
				updateCookie(request, (HttpServletResponse) servletResponse);
			}
			filterChain.doFilter(request, servletResponse);
		} finally {
			 SecurityContextHolder.clearContext();
		}
	}

	public static String getClientIpAddress(HttpServletRequest request) {
		String xForwardedForHeader = request.getHeader("X-Forwarded-For");
		if (xForwardedForHeader == null) {
			return request.getRemoteAddr();
		} else {
			// As of https://en.wikipedia.org/wiki/X-Forwarded-For
			// The general format of the field is: X-Forwarded-For: client, proxy1, proxy2 ...
			// we only want the client
			return new StringTokenizer(xForwardedForHeader, ",").nextToken().trim();
		}
	}

	private Authentication getAuthentication(HttpServletRequest request) {
		if (loginMatcher.matches(request)) {
			var token = request.getHeader("Authorization");
			var authorization = new BasicAuthorizationTokenParser(token);
			return new UsernamePasswordAuthentication(authorization.getUsername(), authorization.getPassword());
		}
		var sessionCookie = SessionCookie.from(request);
		var sessionCookieValue = sessionCookie.getSessionId().orElseThrow(() -> new BadCredentialsException("Invalid session id"));
		var sessionId = new SessionId(sessionCookieValue);
		var token = request.getHeader("X-Authentication-Token");
		return new HotpAuthenticationToken(sessionId, token);
	}

	private void tryAuthenticate(Authentication authenticationToken) {
		var authentication = authenticationManager.authenticate(authenticationToken);
		if (authentication == null) {
			throw new BadCredentialsException("Invalid authentication credentials");
		}
		SecurityContextHolder.getContext().setAuthentication(authentication);
	}

	private void updateCookie(HttpServletRequest request, HttpServletResponse response) {
		var adminDetails = getAdminDetails();
		var sessionCookie = Optional.of(adminDetails.getSessionId())
			.map(SessionCookie::new)
			.orElseGet(() -> SessionCookie.from(request));
		sessionCookie.setCookie(response, request);
	}

	private AdminSessionDO getAdminDetails() {
		var authentication = SecurityContextHolder.getContext().getAuthentication();
		return (AdminSessionDO) authentication.getDetails();
	}
}
