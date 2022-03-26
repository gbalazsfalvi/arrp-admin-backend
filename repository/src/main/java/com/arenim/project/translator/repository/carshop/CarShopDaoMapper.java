package com.arenim.project.translator.repository.carshop;

import com.arenim.project.translator.domain.carshop.CarShopDO;
import com.arenim.project.translator.domain.carshop.PageCarShopSearchDO;
import com.arenim.project.translator.domain.common.PagedRequest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CarShopDaoMapper {
	List<CarShopDO> page(@Param("page") PagedRequest pagedRequest, @Param("param") PageCarShopSearchDO searchParams);

	Long count(@Param("param") PageCarShopSearchDO searchParams);

}
