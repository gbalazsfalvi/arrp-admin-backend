package com.arenim.project.translator.springboot.service.inventory;

import com.arenim.project.translator.domain.inventory.InventoryDO;
import com.arenim.project.translator.domain.inventory.PageInventorySearchDO;
import com.arenim.project.translator.springboot.model.InventoryDTO;
import com.arenim.project.translator.springboot.model.PageInventorySearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface InventoryMapper {

	InventoryMapper INSTANCE = Mappers.getMapper(InventoryMapper.class);

	PageInventorySearchDO map(PageInventorySearch search);

	InventoryDTO map(InventoryDO inventoryDO);
}
