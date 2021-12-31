package com.arenim.project.translator.springboot.service.user;

import com.arenim.project.translator.domain.user.UserDao;
import com.arenim.project.translator.springboot.api.UserApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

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
	public ResponseEntity<DeleteUserResponse> deleteUser(DeleteUserRequest deleteUserRequest) throws Exception {
		userDao.deleteUser(deleteUserRequest.getId());
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(DeleteUserResponse.class));
	}
}
