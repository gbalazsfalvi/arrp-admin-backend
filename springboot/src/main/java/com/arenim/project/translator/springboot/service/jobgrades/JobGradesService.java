package com.arenim.project.translator.springboot.service.jobgrades;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.jobgrades.JobGradesDao;
import com.arenim.project.translator.springboot.api.JobgradesApiDelegate;
import com.arenim.project.translator.springboot.model.EditJobGradesRequest;
import com.arenim.project.translator.springboot.model.EditJobGradesResponse;
import com.arenim.project.translator.springboot.model.PageJobGradesRequest;
import com.arenim.project.translator.springboot.model.PageJobGradesResponse;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
import java.util.stream.Collectors;

public class JobGradesService implements JobgradesApiDelegate {

	private JobGradesDao jobGradesDao;

	public JobGradesService(JobGradesDao jobGradesDao) {
		this.jobGradesDao = jobGradesDao;
	}

	@Override
	public ResponseEntity<PageJobGradesResponse> pageJobGrades(PageJobGradesRequest request) throws Exception {
		var searchCriteria = JobGradesMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = jobGradesDao.pageJobGrades(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(JobGradesMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageJobGradesResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<EditJobGradesResponse> editJobGrades(EditJobGradesRequest request) throws Exception {
		var mappedRequest = JobGradesMapper.INSTANCE.map(request);
		jobGradesDao.editJobGrades(mappedRequest);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.orange)
			.addField("Muvelet neve", "editJobGrades", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(EditJobGradesResponse.class));
	}


}
