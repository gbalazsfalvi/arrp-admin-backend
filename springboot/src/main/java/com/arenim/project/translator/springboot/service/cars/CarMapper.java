package com.arenim.project.translator.springboot.service.cars;

import com.arenim.project.translator.domain.cars.CarsDO;
import com.arenim.project.translator.domain.cars.PageCarsSearchDO;
import com.arenim.project.translator.springboot.model.CarsDTO;
import com.arenim.project.translator.springboot.model.PageCarsSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CarMapper {
	CarMapper INSTANCE = Mappers.getMapper(CarMapper.class);

	PageCarsSearchDO map(PageCarsSearch search);

	CarsDTO map(CarsDO carsDO);

}
