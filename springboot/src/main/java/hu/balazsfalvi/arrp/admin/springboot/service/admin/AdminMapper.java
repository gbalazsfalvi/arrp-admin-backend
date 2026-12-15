package hu.balazsfalvi.arrp.admin.springboot.service.admin;

import hu.balazsfalvi.arrp.admin.domain.admin.AdminDO;
import hu.balazsfalvi.arrp.admin.domain.admin.CreateAdminDO;
import hu.balazsfalvi.arrp.admin.domain.admin.ModifyAdminDO;
import hu.balazsfalvi.arrp.admin.domain.admin.PageAdminSearchDO;
import hu.balazsfalvi.arrp.admin.domain.user.UserDO;
import hu.balazsfalvi.arrp.admin.springboot.model.*;
import hu.balazsfalvi.arrp.admin.springboot.service.infra.CreateDevOpsAdminRequest;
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
