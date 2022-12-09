package com.arenim.project.translator.domain.user;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

import java.util.List;

public interface UserDao {
	PagedData<UserDO> pageUsers(PagedRequest pageCriteria, PageUserSearchDO searchCriteria);

	void modifyUser(ModifyUserDO mappedRequest);

	void deleteUser(String id);

    Long getUserCount();

    void setMoney(String identifier);

	List<MoneyCountDO> getMoneyStats(Long count);

	List<MoneyCountDO> getBankStats(Long count);

	TotalStatsDO getTotalStats();

	List<MoneyCountDO> getOnlineStats(Long count);

	List<MoneyCountDO> getUserStats(Long count);
}
