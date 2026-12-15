package hu.balazsfalvi.arrp.admin.springboot.service.cars;

import hu.balazsfalvi.arrp.admin.domain.cars.CarsDO;
import hu.balazsfalvi.arrp.admin.domain.cars.PageCarsSearchDO;
import hu.balazsfalvi.arrp.admin.springboot.model.CarsDTO;
import hu.balazsfalvi.arrp.admin.springboot.model.PageCarsSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CarMapper {
	CarMapper INSTANCE = Mappers.getMapper(CarMapper.class);

	PageCarsSearchDO map(PageCarsSearch search);

	CarsDTO map(CarsDO carsDO);

}
