package com.arenim.project.translator.springboot.service.jobs;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.jobs.JobDao;
import com.arenim.project.translator.springboot.api.JobsApiDelegate;
import com.arenim.project.translator.springboot.model.EditJobsRequest;
import com.arenim.project.translator.springboot.model.EditJobsResponse;
import com.arenim.project.translator.springboot.model.PageJobsRequest;
import com.arenim.project.translator.springboot.model.PageJobsResponse;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
import java.util.stream.Collectors;

public class JobService implements JobsApiDelegate {

	private JobDao jobDao;

	public JobService(JobDao jobsDao) {
		this.jobDao = jobsDao;
	}

	@Override
	public ResponseEntity<PageJobsResponse> pageJobs(PageJobsRequest request) throws Exception {
		var searchCriteria = JobMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = jobDao.pageJobs(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(JobMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageJobsResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<EditJobsResponse> editJobs(EditJobsRequest request) throws Exception {
		var mappedRequest = JobMapper.INSTANCE.map(request);
		jobDao.editJob(mappedRequest);
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		System.out.println(request.toString());
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.ORANGE)
			.addField("Muvelet neve", "editJobs", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com"));
		webhook.execute();
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(EditJobsResponse.class));
	}

}
