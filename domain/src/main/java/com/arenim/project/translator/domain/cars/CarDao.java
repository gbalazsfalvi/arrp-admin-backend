package com.arenim.project.translator.domain.cars;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

import java.util.List;

public interface CarDao {
	PagedData<CarsDO> pageCars(PagedRequest pageCriteria, PageCarsSearchDO searchCriteria);

	void deleteCars(List<String> ids);

    void changePlate(String plate, String newPlate);
}
