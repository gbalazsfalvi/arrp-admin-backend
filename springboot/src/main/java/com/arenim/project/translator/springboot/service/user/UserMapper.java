package com.arenim.project.translator.springboot.service.user;

import com.arenim.project.translator.domain.user.*;
import com.arenim.project.translator.springboot.model.*;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

	UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

	PageUserSearchDO map(PageUserSearch search);
	UserDTO map(UserDO userDO);

	ModifyUserDO map(ModifyUserDTO dto);

	MoneyCountDTO map(MoneyCountDO moneyCountDO);

	TotalStatResponse map(TotalStatsDO totalStatsDO);
}
