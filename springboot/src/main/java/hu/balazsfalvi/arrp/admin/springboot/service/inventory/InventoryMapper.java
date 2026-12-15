package hu.balazsfalvi.arrp.admin.springboot.service.inventory;

import hu.balazsfalvi.arrp.admin.domain.inventory.InventoryDO;
import hu.balazsfalvi.arrp.admin.domain.inventory.PageInventorySearchDO;
import hu.balazsfalvi.arrp.admin.springboot.model.InventoryDTO;
import hu.balazsfalvi.arrp.admin.springboot.model.PageInventorySearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface InventoryMapper {

	InventoryMapper INSTANCE = Mappers.getMapper(InventoryMapper.class);

	PageInventorySearchDO map(PageInventorySearch search);

	InventoryDTO map(InventoryDO inventoryDO);
}
