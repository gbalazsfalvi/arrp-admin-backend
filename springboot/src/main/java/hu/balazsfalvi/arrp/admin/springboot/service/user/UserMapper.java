package hu.balazsfalvi.arrp.admin.springboot.service.user;

import hu.balazsfalvi.arrp.admin.domain.user.*;
import hu.balazsfalvi.arrp.admin.springboot.model.*;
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
