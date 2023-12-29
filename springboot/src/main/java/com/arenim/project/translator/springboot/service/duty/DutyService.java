package com.arenim.project.translator.springboot.service.duty;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.duty.DutyDao;
import com.arenim.project.translator.domain.duty.DutyStatDO;
import com.arenim.project.translator.domain.duty.ReportsStatDO;
import com.arenim.project.translator.springboot.api.DutyApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DutyService implements DutyApiDelegate {

	private DutyDao dutyDao;

	public DutyService(DutyDao dutyDao) {
		this.dutyDao = dutyDao;
	}


	@Override
	public ResponseEntity<GetAllReportsResponse> getAllReports(GetAllReportsRequest request) throws Exception {
		List<ReportsStatDO> data = new ArrayList<>();
		if (request.getSecCode().equals(1234L)) {
			data = dutyDao.getAllReports();
		}
		List<ReportsStatDTO> respData = data.stream().map(DutyMapper.INSTANCE::map).collect(Collectors.toList());
		var response = new GetAllReportsResponse();
		response.setData(respData);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Request")
			.setColor(Color.green)
			.addField("Muvelet neve", "getAllReports", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<PageReportsResponse> pageReports(PageReportsRequest request) throws Exception {
		var searchCriteria = DutyMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = dutyDao.pageReports(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(DutyMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageReportsResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<PageDutyResponse> pageDuty(PageDutyRequest request) throws Exception {
		var searchCriteria = DutyMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = dutyDao.pageDuty(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(DutyMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageDutyResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<GetAllDutyResponse> getAllDuty(GetAllDutyRequest request) throws Exception {
		List<DutyStatDO> data = new ArrayList<>();
		if (request.getSecCode().equals(1234L)) {
			data = dutyDao.getAllDuty();
		}
		List<DutyStatDTO> respData = data.stream().map(DutyMapper.INSTANCE::map).collect(Collectors.toList());
		var response = new GetAllDutyResponse();
		response.setData(respData);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Request")
			.setColor(Color.green)
			.addField("Muvelet neve", "getAllDuty", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<CreateDutyResponse> createDuty(CreateDutyRequest request) throws Exception {
		dutyDao.create(DutyMapper.INSTANCE.map(request.getDuty()));
		var resp = new CreateDutyResponse();
		resp.setRc(0);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Request")
			.setColor(Color.red)
			.addField("Muvelet neve", "createDuty", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(resp);
	}
}
