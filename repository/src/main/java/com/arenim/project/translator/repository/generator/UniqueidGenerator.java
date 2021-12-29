package com.arenim.project.translator.repository.generator;


public class UniqueidGenerator {
	private static final Long ID_MIN = 1L;
	private static final Long ID_MAX = 9999999999L;
	private UniqueIdExist uniqueIdExist;

	public UniqueidGenerator(UniqueIdExist uniqueIdExist) {
		this.uniqueIdExist = uniqueIdExist;
	}

	public Long generateUniqueId() {
		for (int i = 0; i < ID_MAX; i++) {
			Long randomId = (long) (Math.random() * (ID_MAX - ID_MIN + 1) + ID_MIN);
			if (!uniqueIdExist.existById(randomId)) {
				return randomId;
			}
		}
		throw new RuntimeException("Couldn't generate id");
	}
}
