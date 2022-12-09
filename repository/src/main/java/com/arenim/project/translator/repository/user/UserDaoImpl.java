package com.arenim.project.translator.repository.user;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.user.*;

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

	@Override
	public List<MoneyCountDO> getMoneyStats(Long count) {
		return userDaoMapper.getMoneyStats(count);
	}

	@Override
	public List<MoneyCountDO> getBankStats(Long count) {
		return userDaoMapper.getBankStats(count);
	}

	@Override
	public List<MoneyCountDO> getOnlineStats(Long count) {
		return userDaoMapper.getOnlineStats(count);
	}

	@Override
	public List<MoneyCountDO> getUserStats(Long count) {
		return userDaoMapper.getUserStats(count);
	}

	@Override
	public TotalStatsDO getTotalStats() {
		var totalStatDO = new TotalStatsDO();
		totalStatDO.setTotalBank(userDaoMapper.getTotalBank());
		totalStatDO.setTotalMoney(userDaoMapper.getTotalMoney());
		totalStatDO.setTotalCars(userDaoMapper.getTotalCars());
		totalStatDO.setTotalFemale(userDaoMapper.getTotalFemale());
		totalStatDO.setTotalMale(userDaoMapper.getTotalMale());
		totalStatDO.setTotalUnknown(userDaoMapper.getTotalUnknown());
		totalStatDO.setTotalUsers(userDaoMapper.getTotalUsers());
		totalStatDO.setTotalJobs(userDaoMapper.getTotalJobs());
		totalStatDO.setTotalHouses(userDaoMapper.getTotalHouses());
		totalStatDO.setTotalStored(userDaoMapper.getTotalStored());
		totalStatDO.setTotalUnique(userDaoMapper.getTotalUnique());
		totalStatDO.setTotalUnemployed(userDaoMapper.getTotalUnemployed());

		return totalStatDO;
	}
}
