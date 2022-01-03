package com.arenim.project.translator.repository.cars;

import com.arenim.project.translator.domain.cars.CarDao;
import com.arenim.project.translator.domain.cars.CarsDO;
import com.arenim.project.translator.domain.cars.PageCarsSearchDO;
import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

import java.util.List;

public class CarDaoImpl implements CarDao {

	private CarDaoMapper carDaoMapper;

	public CarDaoImpl(CarDaoMapper carDaoMapper) {
		this.carDaoMapper = carDaoMapper;
	}

	@Override
	public PagedData<CarsDO> pageCars(PagedRequest pagedRequest, PageCarsSearchDO searchParams) {
		List<CarsDO> list = carDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = carDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void deleteCars(List<String> ids) {
		carDaoMapper.delete(ids);
	}

	@Override
	public void changePlate(String plate, String newPlate) {
		carDaoMapper.changePlate(plate, newPlate);
	}
}
