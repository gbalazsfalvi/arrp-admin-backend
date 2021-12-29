package com.arenim.project.translator.springboot.service.infra;

import com.arenim.project.translator.domain.admin.AdminDao;
import com.arenim.project.translator.domain.admin.CreateAdminDO;
import com.arenim.project.translator.domain.admin.GeneratedAdminPasswordDO;
import com.arenim.project.translator.springboot.security.AdminAuthenticationManager;
import com.arenim.project.translator.springboot.service.admin.AdminMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.net.InetAddress;
import java.net.UnknownHostException;

@RestController
@RequestMapping(
	path = "/devops",
	consumes = MediaType.APPLICATION_JSON_VALUE,
	produces = MediaType.APPLICATION_JSON_VALUE
)
public class DevOpsController {

	private static final Logger logger = LoggerFactory.getLogger(DevOpsController.class);

	private final AdminDao adminDao;
	private final AdminAuthenticationManager adminAuthenticationManager;

	private final JdbcTemplate jdbcTemplate;

	public DevOpsController(AdminDao adminDao, AdminAuthenticationManager adminAuthenticationManager, JdbcTemplate jdbcTemplate) {
		this.adminDao = adminDao;
		this.adminAuthenticationManager = adminAuthenticationManager;
		this.jdbcTemplate = jdbcTemplate;
	}

	@RequestMapping(path = "/createadmin")
	public ResponseEntity<String> createAdmin(@Valid @RequestBody CreateDevOpsAdminRequest request, HttpServletRequest httpServletRequest) {
		if (isLocal(httpServletRequest) && !isAnyAdminExists()) {
			logger.debug("Not creating admin");
			CreateAdminDO createAdminDO = AdminMapper.INSTANCE.map(request);
			createAdminDO.setRole(1L);
			var generatedAdminPassword = generateRandomPassword(request.getPassword());
			adminDao.createAdmin(createAdminDO, generatedAdminPassword);
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}

		return ResponseEntity.ok().build();
	}

	private GeneratedAdminPasswordDO generateRandomPassword(String password) {
		var sha1Hashed = adminAuthenticationManager.generateSha1Hash(password);
		var base64Encoded = adminAuthenticationManager.encodeBase64(password);
		return new GeneratedAdminPasswordDO(password, sha1Hashed, base64Encoded);
	}


	private boolean isLocal(HttpServletRequest request) {
		try {
			var address = InetAddress.getByName(request.getRemoteAddr());
			var isLocal = address.isLoopbackAddress();
			logger.debug("Request from {} is local: {}", request.getRemoteAddr(), isLocal);
			return isLocal;
		} catch (UnknownHostException e) {
			throw new RuntimeException(e);
		}
	}

	private boolean isAnyAdminExists() {
		var adminCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM TRANSLATOR_ADMIN", Long.class);
		logger.debug("Admin count: {}", adminCount);
		return adminCount != null && adminCount > 0;
	}
}
