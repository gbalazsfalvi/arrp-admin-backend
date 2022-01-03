package com.arenim.project.translator.repository.cars;

import com.arenim.project.translator.domain.cars.CarsDO;
import com.arenim.project.translator.domain.cars.PageCarsSearchDO;
import com.arenim.project.translator.domain.common.PagedRequest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CarDaoMapper {
	List<CarsDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageCarsSearchDO searchParams);

	Long count(@Param("param") PageCarsSearchDO searchParams);

	void delete(@Param("ids")  List<String> ids);

	void changePlate(@Param("plate")String plate,@Param("newPlate") String newPlate);
}
