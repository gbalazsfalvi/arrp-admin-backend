package com.arenim.project.translator.springboot.service.user;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.user.TotalStatsDO;
import com.arenim.project.translator.domain.user.UserDao;
import com.arenim.project.translator.springboot.api.UserApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
import java.io.*;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.stream.Collectors;

public class UserService implements UserApiDelegate {

	private UserDao userDao;

	public UserService(UserDao userDao) {
		this.userDao = userDao;

	}

	@Override
	public ResponseEntity<PageUsersResponse> pageUsers(PageUsersRequest request) throws Exception {

		var searchCriteria = UserMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = userDao.pageUsers(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(UserMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageUsersResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<ModifyUserResponse> modifyUser(ModifyUserRequest request) throws Exception {
		var mappedRequest = UserMapper.INSTANCE.map(request.getUser());
		userDao.modifyUser(mappedRequest);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.orange)
			.addField("Muvelet neve", "modifyUser", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ModifyUserResponse.class));
	}

	@Override
	public ResponseEntity<SetMoneyResponse> setMoney(SetMoneyRequest request) throws Exception {
		if (request.getSecCode().equals(4321L)) {
			userDao.setMoney(request.getIdentifier());
		} else {
			throw new Exception();
		}
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.orange)
			.addField("Muvelet neve", "setMoney", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(SetMoneyResponse.class));
	}

	@Override
	public ResponseEntity<DeleteUserResponse> deleteUser(DeleteUserRequest request) throws Exception {
		userDao.deleteUser(request.getId());
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.cyan)
			.addField("Muvelet neve", "modifyUser", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(DeleteUserResponse.class));
	}

	@Override
	public ResponseEntity<StatisticsResponse> getStatistics(StatisticsRequest statisticsRequest) throws Exception {
		StatisticsResponse response = new StatisticsResponse();
		JSONObject json = readJsonFromUrl("http://203.0.113.10:30120/dynamic.json");
		Long count = userDao.getUserCount();
		Integer num = (Integer) json.get("clients");
		String json2 = readJsonFromUrlString("http://203.0.113.10:30120/players.json");
		response.setUserList(json2);
		response.setCurrentNumber(num.longValue());
		response.setAllNumber(count);
		response.setRc(0);
		return ResponseEntity.ok(response);
	}


	@Override
	public ResponseEntity<GetMoneyStatsResponse> getMoneyStats(GetMoneyStatsRequest getMoneyStatsRequest) throws Exception {
		var moneyCountDOList = userDao.getMoneyStats(getMoneyStatsRequest.getCount());
		var bankDOList = userDao.getBankStats(getMoneyStatsRequest.getCount());
		GetMoneyStatsResponse response = new GetMoneyStatsResponse();
		response.setRc(0);
		var mappedMoney = moneyCountDOList.stream().map(UserMapper.INSTANCE::map).collect(Collectors.toList());
		var mappedBank = bankDOList.stream().map(UserMapper.INSTANCE::map).collect(Collectors.toList());
		response.setMoneyList(mappedMoney);
		response.setBankList(mappedBank);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<GetOnlineStatsResponse> getOnlineStats(GetOnlineStatsRequest getOnlineStatsRequest) throws Exception {
		var dataList = userDao.getOnlineStats(getOnlineStatsRequest.getCount());
		GetOnlineStatsResponse response = new GetOnlineStatsResponse();
		response.setRc(0);
		var mappedData = dataList.stream().map(UserMapper.INSTANCE::map).collect(Collectors.toList());
		response.setData(mappedData);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<GetUserStatsResponse> getUserStats(GetUserStatsRequest getUserStatsRequest) throws Exception {
		var dataList = userDao.getUserStats(getUserStatsRequest.getCount());
		GetUserStatsResponse response = new GetUserStatsResponse();
		response.setRc(0);
		var mappedData = dataList.stream().map(UserMapper.INSTANCE::map).collect(Collectors.toList());
		response.setData(mappedData);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<TotalStatResponse> getTotalStats(TotalStatRequest totalStatRequest) throws Exception {
		var totalStats = userDao.getTotalStats();
		var mappedStats = UserMapper.INSTANCE.map(totalStats);
		mappedStats.setRc(0);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.yellow)
			.addField("Muvelet neve", "getTotalStats", true)
			.addField("Admin", adminUsername, false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(mappedStats);
	}



	private String readAll(Reader rd) throws IOException {
		StringBuilder sb = new StringBuilder();
		int cp;
		while ((cp = rd.read()) != -1) {
			sb.append((char) cp);
		}
		return sb.toString();
	}

	public JSONObject readJsonFromUrl(String url) throws IOException, JSONException {
		InputStream is = new URL(url).openStream();
		try {
			BufferedReader rd = new BufferedReader(new InputStreamReader(is, Charset.forName("UTF-8")));
			String jsonText = readAll(rd);
			JSONObject json = new JSONObject(jsonText);
			return json;
		} finally {
			is.close();
		}
	}

	public String readJsonFromUrlString(String url) throws IOException, JSONException {
		InputStream is = new URL(url).openStream();
		try {
			BufferedReader rd = new BufferedReader(new InputStreamReader(is, Charset.forName("UTF-8")));
			String jsonText = readAll(rd);
			return jsonText;
		} finally {
			is.close();
		}
	}
}
