package hu.balazsfalvi.arrp.admin.springboot.service.carshop;

import hu.balazsfalvi.arrp.admin.domain.carshop.CarShopDO;
import hu.balazsfalvi.arrp.admin.domain.carshop.PageCarShopSearchDO;
import hu.balazsfalvi.arrp.admin.springboot.model.CarShopDTO;
import hu.balazsfalvi.arrp.admin.springboot.model.PageCarShopSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CarShopMapper {
	CarShopMapper INSTANCE = Mappers.getMapper(CarShopMapper.class);

	PageCarShopSearchDO map(PageCarShopSearch search);

	CarShopDTO map(CarShopDO carShopDO);
}
