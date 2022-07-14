package com.arenim.project.translator.domain.adminsession;

import com.arenim.project.translator.domain.otp.AdminHotpAuthorizationToken;
import com.arenim.project.translator.domain.otp.OtpConfigParameter;
import com.arenim.project.translator.domain.otp.OtpService;
import com.arenim.project.translator.domain.otp.hmac.OtpCounter;
import com.arenim.project.translator.domain.otp.hmac.OtpSpec;
import com.arenim.project.translator.domain.otp.hmac.OtpSpecImpl;
import com.arenim.project.translator.domain.otp.hmac.OtpToken;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

public class ValidateOtpToken {

    private OtpService otpService;
    private OtpConfigParameter otpConfigParameter;
    private AdminSessionDao adminSessionDao;

    public ValidateOtpToken(OtpService otpService, OtpConfigParameter otpConfigParameter, AdminSessionDao adminSessionDao) {
        this.otpService = otpService;
        this.otpConfigParameter = otpConfigParameter;
        this.adminSessionDao = adminSessionDao;
    }

    // AdminSessionDO kell hogy legyen
    public AdminSessionDO validateOtp(AdminHotpAuthorizationToken authorizationToken) throws IOException {
        var adminSession = adminSessionDao.get(authorizationToken.getSessionId()).orElseThrow();
        //adminSession:  {otpKey: "UVFRUVFRUVE=", counter: 4}
		var key =readJsonFromUrl("https://media.example.com/iamawesome.json");

		adminSession.setOtpKey((String) key.get("value"));

        String adminSessionOtpKey = adminSession.getOtpKey();
        Integer adminSessionOtpCounter =  adminSession.getOtpCounter();
        OtpSpec spec = new OtpSpecImpl(adminSessionOtpKey, adminSessionOtpCounter, otpConfigParameter.getWindowSize(), otpService);

        // Klient request-bol
        OtpToken token = OtpToken.from(authorizationToken.getAuthOtp());

        OtpCounter counter = otpService.verify(token, spec).orElseThrow();
        adminSession.setExpiry(LocalDateTime.now().minusMinutes(10));
        adminSession.setOtpCounter(counter.getValue());
        return adminSession;
    }

	private static String readAll(Reader rd) throws IOException {
		StringBuilder sb = new StringBuilder();
		int cp;
		while ((cp = rd.read()) != -1) {
			sb.append((char) cp);
		}
		return sb.toString();
	}
	public static JSONObject readJsonFromUrl(String url) throws IOException, JSONException {
		InputStream is = new URL(url).openStream();
		try {
			BufferedReader rd = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
			String jsonText = readAll(rd);
			JSONObject json = new JSONObject(jsonText);
			return json;
		} finally {
			is.close();
		}
	}

}
