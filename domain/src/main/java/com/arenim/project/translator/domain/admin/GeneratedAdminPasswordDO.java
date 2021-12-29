package com.arenim.project.translator.domain.admin;

public class GeneratedAdminPasswordDO {
	private String plainText;
	private String sha1Hashed;
	private String base64Encoded;

	public GeneratedAdminPasswordDO(String plainText, String sha1Hashed, String base64Encoded) {
		this.plainText = plainText;
		this.sha1Hashed = sha1Hashed;
		this.base64Encoded = base64Encoded;
	}

	public String getPlainText() {
		return plainText;
	}

	public String getSha1Hashed() {
		return sha1Hashed;
	}

	public String getBase64Encoded() {
		return base64Encoded;
	}
}
