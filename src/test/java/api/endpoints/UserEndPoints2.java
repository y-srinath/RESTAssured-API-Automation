package api.endpoints;

import static io.restassured.RestAssured.*;

import java.util.ResourceBundle;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import api.payload.User;

public class UserEndPoints2 {

    // Load routes.properties file
    private static final ResourceBundle routes =
            ResourceBundle.getBundle("routes");

    // POST
    public static Response createUser(User payload) {

        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
            .when()
                .post(routes.getString("post_url"));

        return response;
    }

    // GET
    public static Response readUser(String userName) {

        Response response = given()
                .pathParam("username", userName)
            .when()
                .get(routes.getString("get_url"));

        return response;
    }

    // PUT
    public static Response updateUser(String userName, User payload) {

        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username", userName)
                .body(payload)
            .when()
                .put(routes.getString("update_url"));

        return response;
    }

    // DELETE
    public static Response deleteUser(String userName) {

        Response response = given()
                .pathParam("username", userName)
            .when()
                .delete(routes.getString("delete_url"));

        return response; 
    }
}