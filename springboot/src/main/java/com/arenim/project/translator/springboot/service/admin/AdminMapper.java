package com.arenim.project.translator.springboot.service.admin;

import com.arenim.project.translator.domain.admin.AdminDO;
import com.arenim.project.translator.domain.admin.CreateAdminDO;
import com.arenim.project.translator.domain.admin.ModifyAdminDO;
import com.arenim.project.translator.domain.admin.PageAdminSearchDO;
import com.arenim.project.translator.domain.user.UserDO;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.infra.CreateDevOpsAdminRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AdminMapper {

	AdminMapper INSTANCE = Mappers.getMapper(AdminMapper.class);

	CreateAdminDO map(CreateAdminDTO adminDTO);

	CreateAdminDO map(CreateDevOpsAdminRequest request);

	ModifyAdminDO map(ModifyAdminDTO modifyAdminDTO);

	PageAdminSearchDO map(PageAdminSearch pageAdminSearch);

	ModifyAdminDO map(ChangeAdminPasswordRequest changeAdminPasswordRequest);

	AdminDO map(AdminDTO adminDTO);

	ModifyAdminDO mapToModifyDO(AdminDO adminDo);

	AdminDTO map(AdminDO projectDO);

}
