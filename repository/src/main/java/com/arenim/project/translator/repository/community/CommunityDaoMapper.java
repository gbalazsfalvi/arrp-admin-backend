package com.arenim.project.translator.repository.community;

import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.community.CommunityDO;
import com.arenim.project.translator.domain.community.PageCommunitySearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CommunityDaoMapper {


	List<String> getIds(@Param("page") PagedRequest pageRequest,@Param("param") PageCommunitySearchDO searchParams);

	List<CommunityDO> page(@Param("page") PagedRequest pageRequest,@Param("ids") List<String> ids);

	Long count(@Param("param") PageCommunitySearchDO searchParams);

	void delete(@Param("identifier") String identifier);
}
