package com.arenim.project.translator.domain.inventory;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface InventoryDao {
	PagedData<InventoryDO> pageInventory(PagedRequest pageCriteria, PageInventorySearchDO searchCriteria);
}
