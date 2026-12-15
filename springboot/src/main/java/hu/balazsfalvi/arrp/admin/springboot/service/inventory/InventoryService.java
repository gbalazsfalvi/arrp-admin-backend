package hu.balazsfalvi.arrp.admin.springboot.service.inventory;

import hu.balazsfalvi.arrp.admin.domain.inventory.InventoryDao;
import hu.balazsfalvi.arrp.admin.springboot.api.InventoryApiDelegate;
import hu.balazsfalvi.arrp.admin.springboot.model.PageCarsResponse;
import hu.balazsfalvi.arrp.admin.springboot.model.PageInventoryRequest;
import hu.balazsfalvi.arrp.admin.springboot.model.PageInventoryResponse;
import hu.balazsfalvi.arrp.admin.springboot.service.cars.CarMapper;
import hu.balazsfalvi.arrp.admin.springboot.service.paging.PaginationCriteria;
import hu.balazsfalvi.arrp.admin.springboot.service.rc.SuccessReponse;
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
