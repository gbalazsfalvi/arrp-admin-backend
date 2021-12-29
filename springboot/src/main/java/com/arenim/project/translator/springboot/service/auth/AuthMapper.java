package com.arenim.project.translator.springboot.service.auth;


import com.arenim.project.translator.domain.admin.OwnedPermissionDO;
import com.arenim.project.translator.springboot.model.OwnedPermission;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthMapper {

	AuthMapper INSTANCE = Mappers.getMapper(AuthMapper.class);

	OwnedPermission map(OwnedPermissionDO ownedPermissionDO);

}
