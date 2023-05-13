package com.arenim.project.translator.springboot.service.banlist;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.banlist.BanListDao;
import com.arenim.project.translator.springboot.api.BanlistApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.admin.AdminMapper;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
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
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		//DISCORD PUBLIC ////


		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		var szoveg = request.getBan().getId() +" , "+ request.getBan().getReason();

		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Create")
			.setColor(Color.red)
			.addField("Muvelet neve", "Ban hozzaadas", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", szoveg, false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		//////////-------------DISCORD-----------------///////////////

		DiscordWebhook webhook2 = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook2.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook2.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Create")
			.setColor(Color.red)
			.addField("Muvelet neve", "Ban hozzaadas", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook2.execute();
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<DeleteBanListResponse> deleteBanlist(DeleteBanListRequest request) throws Exception {
		banListDao.deleteBan(request.getId());
		var response = new DeleteBanListResponse();
		response.setRc(0);

		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		//////////-------------DISCORD PUBLIC-----------------///////////////
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("UNBAN")
			.setColor(Color.cyan)
			.addField("Muvelet neve", "Unban", true)
			.addField("Admin", adminUsername, false)
			.addField("Banolt license", request.getId().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();

		//////////-------------DISCORD-----------------///////////////
		DiscordWebhook webhook2 = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook2.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook2.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.cyan)
			.addField("Muvelet neve", "deleteBan", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook2.execute();
		return ResponseEntity.ok(response);
	}


}
