package com.arenim.project.translator.springboot.service.cars;

import com.arenim.project.translator.domain.cars.CarDao;
import com.arenim.project.translator.springboot.api.CarsApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.jobs.JobMapper;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

import java.util.stream.Collectors;

public class CarsService implements CarsApiDelegate {

	private CarDao carDao;

	public CarsService(CarDao carDao) {
		this.carDao = carDao;
	}

	@Override
	public ResponseEntity<PageCarsResponse> pageCars(PageCarsRequest request) throws Exception {
		var searchCriteria = CarMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = carDao.pageCars(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(CarMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageCarsResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<DeleteCarsResponse> deleteCars(DeleteCarsRequest request) throws Exception {
		carDao.deleteCars(request.getIds());
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(DeleteCarsResponse.class));
	}

	@Override
	public ResponseEntity<ChangePlateResponse> changePlate(ChangePlateRequest request) throws Exception {
		carDao.changePlate(request.getPlate(),request.getNewPlate());
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ChangePlateResponse.class));
	}
}
