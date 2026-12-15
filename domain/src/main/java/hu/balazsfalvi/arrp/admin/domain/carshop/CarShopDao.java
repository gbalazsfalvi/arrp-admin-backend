package hu.balazsfalvi.arrp.admin.domain.carshop;

import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;

public interface CarShopDao {
	PagedData<CarShopDO> pageCarShop(PagedRequest pageCriteria, PageCarShopSearchDO searchCriteria);
}
