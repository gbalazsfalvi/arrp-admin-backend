package com.arenim.project.translator.repository.admin;

import com.arenim.project.translator.domain.admin.*;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.language.LanguageDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AdminDaoMapper {

	void create(@Param("adminDO") CreateAdminDO createAdminDO, @Param("password") String password);

	List<AdminDO> page(@Param("page") PagedRequest pagedRequest, @Param("param") PageAdminSearchDO searchParams);

	AdminDO getById(@Param("id") Long id);

	Long count(@Param("param") PageAdminSearchDO pageAdminSearchDO);

	void delete(@Param("ids") List<Long> ids);

	String checkPassword(@Param("id") Long id, @Param("oldPassword") String oldPassword);

	void modify(@Param("admin") ModifyAdminDO mappedRequest);

	AdminDO getByUsername(@Param("username") String username);

	void updatePassword(@Param("id") Long id, @Param("password") String password);

	void resetPassword(@Param("id") Long id, @Param("password") String password);

	void updateLanguage(@Param("adminId") Long adminId, @Param("language") String language);

	void updateTheme(@Param("adminId") Long adminId, @Param("theme") String theme);

	List<OwnedPermissionDO> getPermissionsById(@Param("adminId") Long id);

	List<LanguageDO> getLanguages(@Param("projectId") Long projectId);


}
