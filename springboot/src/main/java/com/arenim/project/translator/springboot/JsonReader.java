package com.arenim.project.translator.springboot;

import java.io.*;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Scanner;

import org.json.JSONException;
import org.json.JSONObject;

public class JsonReader {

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
			BufferedReader rd = new BufferedReader(new InputStreamReader(is, Charset.forName("UTF-8")));
			String jsonText = readAll(rd);
			JSONObject json = new JSONObject(jsonText);
			return json;
		} finally {
			is.close();
		}
	}

	public static void main(String[] args) throws IOException, JSONException {
		InputStream inputStream = new URL("https://media.example.com/benton/carnames.csv").openStream();
		Scanner scanner = new Scanner(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
		HashMap<String, String> map = new HashMap<>();

		while (scanner.hasNextLine()) {
			String[] columns = scanner.nextLine().split(";");
			map.put(columns[0], columns[1]);
		}

		System.out.println(map.get("689090322"));
	}

}