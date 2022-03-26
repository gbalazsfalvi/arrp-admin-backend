package com.arenim.project.translator.springboot.service.carshop;

import com.arenim.project.translator.domain.carshop.CarShopDO;
import com.arenim.project.translator.domain.carshop.PageCarShopSearchDO;
import com.arenim.project.translator.springboot.model.CarShopDTO;
import com.arenim.project.translator.springboot.model.PageCarShopSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CarShopMapper {
	CarShopMapper INSTANCE = Mappers.getMapper(CarShopMapper.class);

	PageCarShopSearchDO map(PageCarShopSearch search);

	CarShopDTO map(CarShopDO carShopDO);
}
