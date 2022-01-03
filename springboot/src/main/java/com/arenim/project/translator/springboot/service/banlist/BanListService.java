package com.arenim.project.translator.springboot.service.banlist;

import com.arenim.project.translator.domain.banlist.BanListDao;
import com.arenim.project.translator.springboot.api.BanlistApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.admin.AdminMapper;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

import java.util.stream.Collectors;

public class BanListService implements BanlistApiDelegate {

	private BanListDao banListDao;

	public BanListService(BanListDao banListDao) {
		this.banListDao = banListDao;
	}

	@Override
	public ResponseEntity<PageBanListResponse> pageBanlist(PageBanListRequest request) throws Exception {
		var searchCriteria = BanListMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = banListDao.pageBanList(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(BanListMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageBanListResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<CreateBanListResponse> createBanlist(CreateBanListRequest request) throws Exception {
		banListDao.createBan(request.getBan().getId(),request.getBan().getReason());
		var response = new CreateBanListResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<DeleteBanListResponse> deleteBanlist(DeleteBanListRequest request) throws Exception {
		banListDao.deleteBan(request.getId());
		var response = new DeleteBanListResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}


}
