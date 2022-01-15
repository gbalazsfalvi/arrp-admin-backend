package com.arenim.project.translator.repository.user;

import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.user.ModifyUserDO;
import com.arenim.project.translator.domain.user.PageUserSearchDO;
import com.arenim.project.translator.domain.user.UserDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserDaoMapper {
	List<UserDO> page(@Param("page") PagedRequest page, @Param("param") PageUserSearchDO searchParams);

	Long count(@Param("param") PageUserSearchDO searchParams);

	void modify(@Param("user") ModifyUserDO mappedRequest);

	void delete(String id);

	Long getCount();

    void setMoney(@Param("identifier") String identifier);
}
