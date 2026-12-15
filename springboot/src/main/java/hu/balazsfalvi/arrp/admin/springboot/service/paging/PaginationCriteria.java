package hu.balazsfalvi.arrp.admin.springboot.service.paging;


import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.admin.springboot.model.PageData;

public class PaginationCriteria {

	public static PagedRequest getPaginationCriteria(PageData data) {
		return new PagedRequest(
			data.getPageNumber(),
			data.getPageSize(),
			data.getSortOrder().getOrderBy(),
			data.getSortOrder().getDirection().getValue()
		);
	}
}
