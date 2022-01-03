package com.arenim.project.translator.repository.banlist;

import com.arenim.project.translator.domain.banlist.BanListDO;
import com.arenim.project.translator.domain.banlist.BanListDao;
import com.arenim.project.translator.domain.banlist.PageBanListSearchDO;
import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

import java.util.List;

public class BanListDaoImpl implements BanListDao {

	private BanListDaoMapper banListDaoMapper;

	public BanListDaoImpl(BanListDaoMapper banListDaoMapper) {
		this.banListDaoMapper = banListDaoMapper;
	}

	@Override
	public PagedData<BanListDO> pageBanList(PagedRequest pagedRequest, PageBanListSearchDO searchParams) {
		List<BanListDO> list = banListDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = banListDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void createBan(String id, String reason) {
		banListDaoMapper.create(id, reason);
	}

	@Override
	public void deleteBan(String id) {
		banListDaoMapper.delete(id);
	}
}
