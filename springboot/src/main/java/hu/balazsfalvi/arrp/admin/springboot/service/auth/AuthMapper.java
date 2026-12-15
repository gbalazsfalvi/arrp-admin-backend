package hu.balazsfalvi.arrp.admin.springboot.service.auth;


import hu.balazsfalvi.arrp.admin.domain.admin.OwnedPermissionDO;
import hu.balazsfalvi.arrp.admin.springboot.model.OwnedPermission;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthMapper {

	AuthMapper INSTANCE = Mappers.getMapper(AuthMapper.class);

	OwnedPermission map(OwnedPermissionDO ownedPermissionDO);

}
