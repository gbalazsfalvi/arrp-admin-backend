package hu.balazsfalvi.arrp.admin.domain.inventory;

import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;

public interface InventoryDao {
	PagedData<InventoryDO> pageInventory(PagedRequest pageCriteria, PageInventorySearchDO searchCriteria);
}
