package utils;

import endpoints.ContactEndpoints;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class TokenManager {

    private static String token;

    public static String getToken() {

        if(token==null) {

            token = RestAssured

                    .given()

                    .contentType(ContentType.JSON)

                    .body("""
                            {
                              "email":"tateraog30@gmail.com",
                              "password":"Sg@2025easy@#123456"
                            }
                            """)

                    .when()

                    .post(ContactEndpoints.LOGIN)

                    .jsonPath()

                    .getString("token");

        }

        return token;

    }

}