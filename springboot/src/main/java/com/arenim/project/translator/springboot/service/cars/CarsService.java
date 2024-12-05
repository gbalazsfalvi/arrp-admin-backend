package com.arenim.project.translator.springboot.service.cars;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.cars.CarDao;
import com.arenim.project.translator.springboot.api.CarsApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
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
		var fileNames = GetCarNamesFromFile();
		pageData.getData().forEach((a)->{
			a.setCarname(fileNames.get(a.getCarhash()));
		});
		var data = pageData.getData().stream().map(CarMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageCarsResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<DeleteCarsResponse> deleteCars(DeleteCarsRequest request) throws Exception {
		carDao.deleteCars(request.getIds());
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		//////////-------------DISCORD PUBLIC-----------------///////////////


		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Jarmu torles")
			.setColor(Color.cyan)
			.addField("Muvelet neve", "Jarmu torles", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.getIds().toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();

		//////////-------------DISCORD-----------------///////////////

		DiscordWebhook webhook2 = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook2.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook2.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Delete")
			.setColor(Color.cyan)
			.addField("Muvelet neve", "deleteCar", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook2.execute();
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(DeleteCarsResponse.class));
	}

	@Override
	public ResponseEntity<ChangePlateResponse> changePlate(ChangePlateRequest request) throws Exception {
		carDao.changePlate(request.getPlate(), request.getNewPlate());
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.red)
			.addField("Muvelet neve", "changePlate", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ChangePlateResponse.class));
	}

	private HashMap<String, String> GetCarNamesFromFile() throws IOException {
		InputStream inputStream = new URL("https://media.example.com/benton/carnames.csv").openStream();
		Scanner scanner = new Scanner(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
		HashMap<String, String> map = new HashMap<String, String>();

		while (scanner.hasNextLine()) {
			String[] columns = scanner.nextLine().split(";");

			map.put(columns[0], columns[1]);
		}

//		System.out.println(map.get("689090322"));
		return map;
	}
}
