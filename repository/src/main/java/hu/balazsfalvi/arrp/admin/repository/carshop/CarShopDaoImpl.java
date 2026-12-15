package hu.balazsfalvi.arrp.admin.repository.carshop;

import hu.balazsfalvi.arrp.admin.domain.carshop.CarShopDO;
import hu.balazsfalvi.arrp.admin.domain.carshop.CarShopDao;
import hu.balazsfalvi.arrp.admin.domain.carshop.PageCarShopSearchDO;
import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;

import java.util.List;

public class CarShopDaoImpl implements CarShopDao {

	private CarShopDaoMapper carShopDaoMapper;

	public CarShopDaoImpl(CarShopDaoMapper carShopDaoMapper) {
		this.carShopDaoMapper = carShopDaoMapper;
	}

	@Override
	public PagedData<CarShopDO> pageCarShop(PagedRequest pagedRequest, PageCarShopSearchDO searchParams) {
		List<CarShopDO> list = carShopDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = carShopDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}
}
