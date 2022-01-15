package com.arenim.project.translator.repository.user;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.user.ModifyUserDO;
import com.arenim.project.translator.domain.user.PageUserSearchDO;
import com.arenim.project.translator.domain.user.UserDO;
import com.arenim.project.translator.domain.user.UserDao;

import java.util.List;

public class UserDaoImpl implements UserDao {

	private UserDaoMapper userDaoMapper;

	public UserDaoImpl(UserDaoMapper userDaoMapper) {
		this.userDaoMapper = userDaoMapper;
	}

	@Override
	public PagedData<UserDO> pageUsers(PagedRequest pagedRequest, PageUserSearchDO searchParams) {
		List<UserDO> list = userDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = userDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void modifyUser(ModifyUserDO mappedRequest) {
		userDaoMapper.modify(mappedRequest);
	}

	@Override
	public void deleteUser(String id) {
		userDaoMapper.delete(id);

	}

	@Override
	public Long getUserCount() {
		return userDaoMapper.getCount();
	}

	@Override
	public void setMoney(String identifier) {
		 userDaoMapper.setMoney(identifier);
	}
}
