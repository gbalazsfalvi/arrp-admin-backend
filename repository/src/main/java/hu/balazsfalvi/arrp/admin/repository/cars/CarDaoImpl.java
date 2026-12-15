package hu.balazsfalvi.arrp.admin.repository.cars;

import hu.balazsfalvi.arrp.admin.domain.cars.CarDao;
import hu.balazsfalvi.arrp.admin.domain.cars.CarsDO;
import hu.balazsfalvi.arrp.admin.domain.cars.PageCarsSearchDO;
import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;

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
