package hu.balazsfalvi.arrp.admin.repository.banlist;

import hu.balazsfalvi.arrp.admin.domain.banlist.BanListDO;
import hu.balazsfalvi.arrp.admin.domain.banlist.PageBanListSearchDO;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BanListDaoMapper {
	List<BanListDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageBanListSearchDO searchParams);

	Long count(@Param("param") PageBanListSearchDO searchParams);

	void create(@Param("id") String id,@Param("reason") String reason);

	void delete(@Param("id")String id);
}
