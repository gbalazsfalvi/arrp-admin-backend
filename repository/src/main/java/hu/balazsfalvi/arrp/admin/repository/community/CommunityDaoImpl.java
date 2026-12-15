package hu.balazsfalvi.arrp.admin.repository.community;

import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.admin.domain.community.CommunityDO;
import hu.balazsfalvi.arrp.admin.domain.community.CommunityDao;
import hu.balazsfalvi.arrp.admin.domain.community.PageCommunitySearchDO;

import java.util.Collections;

public class CommunityDaoImpl implements CommunityDao {

	private CommunityDaoMapper communityDaoMapper;

	public CommunityDaoImpl(CommunityDaoMapper communityDaoMapper) {
		this.communityDaoMapper = communityDaoMapper;
	}

	@Override
	public PagedData<CommunityDO> page(PagedRequest pageRequest, PageCommunitySearchDO searchParams) {
		var ids = communityDaoMapper.getIds(pageRequest, searchParams);
		if (ids.isEmpty()) {
			return new PagedData<>(Collections.emptyList(), 0L);
		}
		var caseList = communityDaoMapper.page(pageRequest, ids);
		var totalCount = communityDaoMapper.count(searchParams);
		return new PagedData<>(caseList, totalCount);
	}

	@Override
	public void delete(String identifier) {
		communityDaoMapper.delete(identifier);
		communityDaoMapper.updateIdentifierCoords(identifier);
	}

	@Override
	public void create(String identifier, Long amount, String description, String adminnev) {
		var koziszorzo = communityDaoMapper.getKoziSzorzo(identifier);
		var egyseg = amount * koziszorzo;
		var koziActive = communityDaoMapper.isKoziActive(identifier);
		var aranySepruEgysegOsszes = communityDaoMapper.hasAranySepruBejegyzes(identifier);
		if (aranySepruEgysegOsszes == -1) {
			communityDaoMapper.insertAranysepruBejegyzes(identifier, egyseg, description, adminnev);
		} else {
			communityDaoMapper.updateAranySepruBejegyzes(identifier, egyseg + aranySepruEgysegOsszes, description, adminnev);
		}
		if (koziActive) {
			communityDaoMapper.updateCommunityService(identifier, amount);
		} else {
			communityDaoMapper.insertCommunityService(identifier, egyseg);
		}
	}

	@Override
	public Boolean checkLicenseValidOrNot(String identifier) {
		return communityDaoMapper.checkLicenseValidOrNot(identifier);
	}
}
