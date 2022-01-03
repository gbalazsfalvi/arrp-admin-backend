package com.arenim.project.translator.repository.inventory;

import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.inventory.InventoryDO;
import com.arenim.project.translator.domain.inventory.PageInventorySearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface InventoryDaoMapper {
	List<InventoryDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageInventorySearchDO searchParams);

	Long count(@Param("param") PageInventorySearchDO searchParams);
}
