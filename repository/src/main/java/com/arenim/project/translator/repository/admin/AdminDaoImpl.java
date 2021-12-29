package com.arenim.project.translator.repository.admin;

import com.arenim.project.translator.domain.admin.*;
import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.repository.generator.UniqueidGenerator;

import java.util.List;
import java.util.stream.Collectors;

public class AdminDaoImpl implements AdminDao {

	private AdminDaoMapper adminDaoMapper;
	private AdminSecurityManager adminSecurityManager;

	public AdminDaoImpl(AdminDaoMapper adminDaoMapper, AdminSecurityManager adminSecurityManager) {
		this.adminDaoMapper = adminDaoMapper;
		this.adminSecurityManager = adminSecurityManager;

	}

	@Override
	public String createAdmin(CreateAdminDO createAdminDO, GeneratedAdminPasswordDO adminPassword) {
		var hashedPw = adminSecurityManager.hashPassword(adminPassword.getSha1Hashed());
		adminDaoMapper.create(createAdminDO, hashedPw);
		return adminPassword.getPlainText();
	}

	@Override
	public PagedData<AdminDO> pageAdmins(PagedRequest pagedRequest, PageAdminSearchDO searchParams) {
		List<AdminDO> list = adminDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = adminDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void deleteAdmins(List<Long> ids) {
		adminDaoMapper.delete(ids);
	}

	@Override
	public void modifyAdmin(ModifyAdminDO modifyAdminDO) {
		adminDaoMapper.modify(modifyAdminDO);
		if (modifyAdminDO.getPermissionIds() != null && modifyAdminDO.getPermissionIds().size() > 0) {
			var currentAdmin = adminDaoMapper.getById(modifyAdminDO.getId());

		}
	}

	@Override
	public Boolean isAdminExist(Long id) {
		var adminDO = adminDaoMapper.getById(id);
		return (adminDO != null);
	}

	@Override
	public Boolean checkPassword(Long id, String oldPassword) {
		var oldPw = adminDaoMapper.checkPassword(id, oldPassword);
		return oldPassword.equals(oldPw);
	}

	@Override
	public AdminDO getByUsername(String username) {
		return adminDaoMapper.getByUsername(username);
	}

	@Override
	public AdminDO getById(Long id) {
		return adminDaoMapper.getById(id);
	}

	@Override
	public void updatePassword(Long id, String password) {
		adminDaoMapper.updatePassword(id, password);
	}

	@Override
	public void resetPassword(Long id, String passwordHash) {
		adminDaoMapper.resetPassword(id, passwordHash);

	}

	@Override
	public void updateLanguage(Long adminId, String language) {
		adminDaoMapper.updateLanguage(adminId, language);
	}

	@Override
	public void updateTheme(Long adminId, String theme) {
		adminDaoMapper.updateTheme(adminId, theme);
	}


}
