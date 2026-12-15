package hu.balazsfalvi.arrp.admin.repository.inventory;

import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.admin.domain.inventory.InventoryDO;
import hu.balazsfalvi.arrp.admin.domain.inventory.PageInventorySearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface InventoryDaoMapper {
	List<InventoryDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageInventorySearchDO searchParams);

	Long count(@Param("param") PageInventorySearchDO searchParams);
}
