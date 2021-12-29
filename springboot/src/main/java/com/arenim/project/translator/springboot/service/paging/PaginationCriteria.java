package com.arenim.project.translator.springboot.service.paging;


import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.springboot.model.PageData;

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
