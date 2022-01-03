package com.arenim.project.translator.repository.banlist;

import com.arenim.project.translator.domain.banlist.BanListDO;
import com.arenim.project.translator.domain.banlist.PageBanListSearchDO;
import com.arenim.project.translator.domain.common.PagedRequest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BanListDaoMapper {
	List<BanListDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageBanListSearchDO searchParams);

	Long count(@Param("param") PageBanListSearchDO searchParams);

	void create(@Param("id") String id,@Param("reason") String reason);

	void delete(@Param("id")String id);
}
