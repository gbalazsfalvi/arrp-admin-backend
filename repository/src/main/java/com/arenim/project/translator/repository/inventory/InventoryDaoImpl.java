package com.arenim.project.translator.repository.inventory;

import com.arenim.project.translator.domain.cars.CarsDO;
import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.inventory.InventoryDO;
import com.arenim.project.translator.domain.inventory.InventoryDao;
import com.arenim.project.translator.domain.inventory.PageInventorySearchDO;

import java.util.List;

public class InventoryDaoImpl implements InventoryDao {

	private InventoryDaoMapper inventoryDaoMapper;

	public InventoryDaoImpl(InventoryDaoMapper inventoryDaoMapper) {
		this.inventoryDaoMapper = inventoryDaoMapper;
	}

	@Override
	public PagedData<InventoryDO> pageInventory(PagedRequest pagedRequest, PageInventorySearchDO searchParams) {
		List<InventoryDO> list = inventoryDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = inventoryDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}
}
