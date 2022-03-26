package com.arenim.project.translator.repository.carshop;

import com.arenim.project.translator.domain.carshop.CarShopDO;
import com.arenim.project.translator.domain.carshop.CarShopDao;
import com.arenim.project.translator.domain.carshop.PageCarShopSearchDO;
import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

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
