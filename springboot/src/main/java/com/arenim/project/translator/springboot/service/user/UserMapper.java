package com.arenim.project.translator.springboot.service.user;

import com.arenim.project.translator.domain.user.ModifyUserDO;
import com.arenim.project.translator.domain.user.PageUserSearchDO;
import com.arenim.project.translator.domain.user.UserDO;
import com.arenim.project.translator.springboot.model.ModifyUserDTO;
import com.arenim.project.translator.springboot.model.PageUserSearch;
import com.arenim.project.translator.springboot.model.UserDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

	UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

	PageUserSearchDO map(PageUserSearch search);
	UserDTO map(UserDO userDO);

	ModifyUserDO map(ModifyUserDTO dto);
}
