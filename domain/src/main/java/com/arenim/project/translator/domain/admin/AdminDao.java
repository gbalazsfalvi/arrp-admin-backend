package com.arenim.project.translator.domain.admin;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

import java.util.List;

public interface AdminDao {
	String createAdmin(CreateAdminDO createAdminDO, GeneratedAdminPasswordDO adminPassword);

	PagedData<AdminDO> pageAdmins(PagedRequest pagedRequest, PageAdminSearchDO searchParams);

	void deleteAdmins(List<Long> ids);

	void modifyAdmin(ModifyAdminDO mappedRequest);

	Boolean isAdminExist(Long id);

	Boolean checkPassword(Long id, String oldPassword);

	AdminDO getByUsername(String username);

	AdminDO getById(Long id);

	void updatePassword(Long id, String passwordHash);

	void resetPassword(Long id, String passwordHash);

	void updateLanguage(Long adminId, String language);

	void updateTheme(Long adminId, String theme);

	// List<OwnedPermissionDO> getOwnedPermissions(Long id);
}
