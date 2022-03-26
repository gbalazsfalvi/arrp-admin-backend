package com.arenim.project.translator.springboot.service.carshop;

import com.arenim.project.translator.domain.carshop.CarShopDao;
import com.arenim.project.translator.springboot.api.CarshopApiDelegate;
import com.arenim.project.translator.springboot.model.PageCarShopRequest;
import com.arenim.project.translator.springboot.model.PageCarShopResponse;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CarShopService implements CarshopApiDelegate {

	private CarShopDao carShopDao;

	public CarShopService(CarShopDao carShopDao) {
		this.carShopDao = carShopDao;
	}

	@Override
	public ResponseEntity<PageCarShopResponse> pageCarshop(PageCarShopRequest request) throws Exception {
		var searchCriteria = CarShopMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = carShopDao.pageCarShop(pageCriteria, searchCriteria);
		var fileNames = GetCarNamesFromFile();
		pageData.getData().forEach((a) -> {
//			System.out.println(fileNames.get(a.getModel()));
			a.setCarname(fileNames.get(a.getModel()));
		});

		var data = pageData.getData().stream().map(CarShopMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageCarShopResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	private HashMap<String, String> GetCarNamesFromFile() throws FileNotFoundException {
		Scanner scanner = new Scanner(new FileReader("/home/webpanel/americanadmin/springboot/src/main/java/com/arenim/project/translator/springboot/carnames.csv"));
		//Scanner scanner = new Scanner(new FileReader("E:\\artest\\translator-backend\\springboot\\src\\main\\java\\com\\arenim\\project\\translator\\springboot\\carnames.csv"));

		HashMap<String, String> map = new HashMap<String, String>();

		while (scanner.hasNextLine()) {
			String[] columns = scanner.nextLine().split(";");

			map.put(columns[0], columns[1]);
		}

		return map;
	}
}
