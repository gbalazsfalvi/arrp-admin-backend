package com.arenim.project.translator.domain.common;

public class PagedRequest {
	private Integer pageNumber;
	private Integer pageSize;
	private SortOrderDO sortOrder;

	public PagedRequest(Integer pageNumber, Integer pageSize, String orderBy, String direction) {
		this.pageNumber = pageNumber;
		this.pageSize = pageSize;
		this.sortOrder = new SortOrderDO(orderBy, direction);
	}

	public Integer getPageNumber() {
		return pageNumber;
	}

	public Integer getPageSize() {
		return pageSize;
	}

	public SortOrderDO getSortOrder() {
		return sortOrder;
	}

	public void setPageSize(Integer pageSize) {
		this.pageSize = pageSize;
	}
}
