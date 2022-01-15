package com.arenim.project.translator.domain.user;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface UserDao {
	PagedData<UserDO> pageUsers(PagedRequest pageCriteria, PageUserSearchDO searchCriteria);

	void modifyUser(ModifyUserDO mappedRequest);

	void deleteUser(String id);

    Long getUserCount();

    void setMoney(String identifier);
}
