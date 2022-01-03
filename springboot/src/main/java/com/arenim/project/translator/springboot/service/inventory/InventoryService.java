package com.arenim.project.translator.springboot.service.inventory;

import com.arenim.project.translator.domain.inventory.InventoryDao;
import com.arenim.project.translator.springboot.api.InventoryApiDelegate;
import com.arenim.project.translator.springboot.model.PageCarsResponse;
import com.arenim.project.translator.springboot.model.PageInventoryRequest;
import com.arenim.project.translator.springboot.model.PageInventoryResponse;
import com.arenim.project.translator.springboot.service.cars.CarMapper;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

import java.util.stream.Collectors;

public class InventoryService implements InventoryApiDelegate {

	private InventoryDao inventoryDao;

	public InventoryService(InventoryDao inventoryDao) {
		this.inventoryDao = inventoryDao;
	}

	@Override
	public ResponseEntity<PageInventoryResponse> pageInventory(PageInventoryRequest request) throws Exception {
		var searchCriteria = InventoryMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = inventoryDao.pageInventory(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(InventoryMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageInventoryResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}
}
