package hu.balazsfalvi.arrp.admin.repository.inventory;

import hu.balazsfalvi.arrp.admin.domain.cars.CarsDO;
import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.admin.domain.inventory.InventoryDO;
import hu.balazsfalvi.arrp.admin.domain.inventory.InventoryDao;
import hu.balazsfalvi.arrp.admin.domain.inventory.PageInventorySearchDO;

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
