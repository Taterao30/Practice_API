package Base;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.testng.annotations.BeforeSuite;

import io.restassured.RestAssured;

public class BaseTest {

    @BeforeSuite
    public void setUp() {

        Properties properties = new Properties();

        try (InputStream inputStream =
                     getClass()
                         .getClassLoader()
                         .getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException(
                        "config.properties not found under src/test/resources");
            }

            properties.load(inputStream);

            String baseUrl =
                    properties.getProperty("base.url");

            if (baseUrl == null || baseUrl.isBlank()) {
                throw new RuntimeException(
                        "base.url is missing in config.properties");
            }

            RestAssured.baseURI = baseUrl.trim();

            System.out.println(
                    "Base URL configured: "
                            + RestAssured.baseURI);

        } catch (IOException exception) {

            throw new RuntimeException(
                    "Unable to read config.properties",
                    exception);
        }
    }
}