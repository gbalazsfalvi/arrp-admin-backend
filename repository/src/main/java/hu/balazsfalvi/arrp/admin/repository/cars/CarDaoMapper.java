package hu.balazsfalvi.arrp.admin.repository.cars;

import hu.balazsfalvi.arrp.admin.domain.cars.CarsDO;
import hu.balazsfalvi.arrp.admin.domain.cars.PageCarsSearchDO;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CarDaoMapper {
	List<CarsDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageCarsSearchDO searchParams);

	Long count(@Param("param") PageCarsSearchDO searchParams);

	void delete(@Param("ids")  List<String> ids);

	void changePlate(@Param("plate")String plate,@Param("newPlate") String newPlate);
}
