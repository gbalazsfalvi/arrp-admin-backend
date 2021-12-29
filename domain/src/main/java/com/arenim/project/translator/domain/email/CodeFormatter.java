package com.arenim.project.translator.domain.email;

public class CodeFormatter {
	public static String activationCode(String code) {
		return code.substring(0, 4) + " " + code.substring(4, 8) + " " + code.substring(8, 12) + " "
			+ code.substring(12);
	}

	public  static  String adminActivationCode(String code) {
		return code.substring(0, 2) + " " + code.substring(2, 4) + " " + code.substring(4, 6) + " "
			+ code.substring(6);
	}
}
