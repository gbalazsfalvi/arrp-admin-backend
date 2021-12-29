package com.arenim.project.translator.domain.project;

import java.util.List;

public class ProjectSearchDO {

	private String name;
	private List<Long> ids;

	public ProjectSearchDO(String name, List<Long> ids) {
		if (name != null && !name.isEmpty()) {
			this.name = name;
		}
		if (ids != null) {
			this.ids = ids;
		}
	}

	public String getName() {
		return name;
	}

	public List<Long> getIds() {
		return ids;
	}

}
