package com.arenim.project.translator.springboot.service.user;

import com.arenim.project.translator.domain.user.UserDao;
import com.arenim.project.translator.springboot.api.UserApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.http.ResponseEntity;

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
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ModifyUserResponse.class));
	}

	@Override
	public ResponseEntity<SetMoneyResponse> setMoney(SetMoneyRequest request) throws Exception {
		if (request.getSecCode().equals(4321L)) {
			userDao.setMoney(request.getIdentifier());
		}else{
			throw new Exception();
		}
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(SetMoneyResponse.class));
	}

	@Override
	public ResponseEntity<DeleteUserResponse> deleteUser(DeleteUserRequest deleteUserRequest) throws Exception {
		userDao.deleteUser(deleteUserRequest.getId());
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
		response.setCurrentNumber( num.longValue() );
		response.setAllNumber(count);
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	private  String readAll(Reader rd) throws IOException {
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
