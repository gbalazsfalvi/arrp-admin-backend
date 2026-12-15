package hu.balazsfalvi.arrp.admin.repository.carshop;

import hu.balazsfalvi.arrp.admin.domain.carshop.CarShopDO;
import hu.balazsfalvi.arrp.admin.domain.carshop.PageCarShopSearchDO;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CarShopDaoMapper {
	List<CarShopDO> page(@Param("page") PagedRequest pagedRequest, @Param("param") PageCarShopSearchDO searchParams);

	Long count(@Param("param") PageCarShopSearchDO searchParams);

}
