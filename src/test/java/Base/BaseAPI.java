package Base;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class BaseAPI {

    public Response get(String endpoint, String token) {

        return given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
               .when()
                .get(endpoint);
    }

    public Response post(
            String endpoint,
            String body,
            String token) {

        return given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .body(body)
               .when()
                .post(endpoint);
    }

    public Response put(
            String endpoint,
            String id,
            String body,
            String token) {

        return given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .pathParam("id", id)
                .body(body)
               .when()
                .put(endpoint);
    }

    public Response patch(
            String endpoint,
            String id,
            String body,
            String token) {

        return given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .pathParam("id", id)
                .body(body)
               .when()
                .patch(endpoint);
    }

    public Response delete(
            String endpoint,
            String id,
            String token) {

        return given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .pathParam("id", id)
               .when()
                .delete(endpoint);
    }
}