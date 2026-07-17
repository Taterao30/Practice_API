package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import endpoints.ContactEndpoints;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class TokenManager {

	private static String token;

	public static String getToken() {

		if (token == null) {

			// Create Properties object
			Properties properties = new Properties();

			try (InputStream input = TokenManager.class.getClassLoader().getResourceAsStream("config.properties")) {

				if (input == null) {
					throw new RuntimeException("config.properties file not found.");
				}

				properties.load(input);

			} catch (IOException e) {
				throw new RuntimeException("Unable to read config.properties", e);
			}

			// Read username & password
			String username = properties.getProperty("username");
			String password = properties.getProperty("password");

			// Create Login Payload
			Map<String, String> loginBody = new HashMap<>();

			loginBody.put("email", username);
			loginBody.put("password", password);

			// Generate Token
			Response response = RestAssured

					.given()

					.contentType(ContentType.JSON)

					.body(loginBody)

					.when()

					.post(ContactEndpoints.LOGIN);

			// Print response for debugging
			response.then().log().all();

			// Validate Login
			if (response.statusCode() != 200) {

				throw new RuntimeException("Token Generation Failed.\nStatus Code : " + response.statusCode()
						+ "\nResponse : " + response.asString());
			}

			// Extract Token
			token = response.jsonPath().getString("token");
		}

		return token;
	}
}