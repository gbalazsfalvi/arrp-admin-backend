package com.arenim.project.translator.springboot.service.community;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.community.CommunityDao;
import com.arenim.project.translator.springboot.api.CommunityApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.ReturnCode;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import com.arenim.project.translator.springboot.service.rc.exception.InvalidAdministratorException;
import com.arenim.project.translator.springboot.service.rc.exception.KeyAlreadyExistException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import javax.transaction.Transactional;
import java.awt.*;
import java.util.stream.Collectors;

public class CommunityService implements CommunityApiDelegate {

	private CommunityDao communityDao;

	public CommunityService(CommunityDao communityDao) {
		this.communityDao = communityDao;
	}

	@Override
	public ResponseEntity<PageCommunityResponse> pageCommunity(PageCommunityRequest request) throws Exception {
		var searchCriteria = CommunityMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = communityDao.page(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(CommunityMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageCommunityResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	@Transactional
	public ResponseEntity<DeleteCommunityResponse> deleteCommunity(DeleteCommunityRequest request) throws Exception {
		communityDao.delete(request.getIdentifier());
		var response = SuccessReponse.newSuccessResponse(DeleteCommunityResponse.class);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook2 = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook2.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook2.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("TÖRLÉS")
			.setColor(Color.red)
			.addField("Muvelet neve", "KIVÉTEL", true)
			.addField("Admin", adminUsername, false)
			.addField("kiszedte a közmunkáról a következő játékost:", request.getIdentifier().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook2.execute();
		return ResponseEntity.ok(response);
	}


	@Override
	public ResponseEntity<CreateCommunityResponse> createCommunity(CreateCommunityRequest request) throws Exception {
		var isLicenseValid = communityDao.checkLicenseValidOrNot(request.getIdentifier());
		if(!isLicenseValid){
			throw new KeyAlreadyExistException("Nincs ilyen license");
		}
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		communityDao.create(request.getIdentifier(), request.getAmount(), request.getDescription(), adminUsername);
		var response = SuccessReponse.newSuccessResponse(CreateCommunityResponse.class);
		//////////-------------DISCORD-----------------///////////////

		DiscordWebhook webhook2 = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook2.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook2.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("KÖZMUNKA LÉTREHOZVA")
			.setColor(Color.green)
			.addField("Muvelet neve", "KÖZMUNKA OFFLINE", true)
			.addField("Admin", adminUsername, false)
			.addField("közmunkára rakta a következő játékost:", request.getIdentifier().replace("\n", "").replace("\r", ""), false)
			.addField("Mennyiség", request.getAmount().toString(), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook2.execute();
		return ResponseEntity.ok(response);
	}
}
