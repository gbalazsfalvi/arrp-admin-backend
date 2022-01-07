package com.arenim.project.translator.springboot.service.cars;

import com.arenim.project.translator.domain.cars.CarDao;
import com.arenim.project.translator.springboot.api.CarsApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Scanner;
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
		System.out.println(pageData.toString());
		var fileNames = GetCarNamesFromFile();
		System.out.println(fileNames);
		pageData.getData().forEach((a)->{
			a.setCarname(fileNames.get(a.getCarhash()));
		});
		System.out.println("asd");
		var data = pageData.getData().stream().map(CarMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageCarsResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(new PageCarsResponse().rc(0));
	}

	@Override
	public ResponseEntity<DeleteCarsResponse> deleteCars(DeleteCarsRequest request) throws Exception {
		carDao.deleteCars(request.getIds());
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(DeleteCarsResponse.class));
	}

	@Override
	public ResponseEntity<ChangePlateResponse> changePlate(ChangePlateRequest request) throws Exception {
		carDao.changePlate(request.getPlate(), request.getNewPlate());
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ChangePlateResponse.class));
	}

	private HashMap<String, String> GetCarNamesFromFile() throws FileNotFoundException {
		Scanner scanner = new Scanner(new FileReader("/home/webpanel/americanadmin/springboot/src/main/java/com/arenim/project/translator/springboot/carnames.csv"));

		HashMap<String, String> map = new HashMap<String, String>();

		while (scanner.hasNextLine()) {
			String[] columns = scanner.nextLine().split(";");

			map.put(columns[0], columns[1]);
		}

//		System.out.println(map.get("689090322"));
		return map;
	}
}
