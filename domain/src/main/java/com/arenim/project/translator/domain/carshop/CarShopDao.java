package com.arenim.project.translator.domain.carshop;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface CarShopDao {
	PagedData<CarShopDO> pageCarShop(PagedRequest pageCriteria, PageCarShopSearchDO searchCriteria);
}
