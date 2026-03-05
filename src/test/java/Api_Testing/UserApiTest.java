package Api_Testing;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;

import java.util.HashMap;

public class UserApiTest {

    public static void main(String[] args) {

        RestAssured.baseURI = "http://localhost:8081/api/users";

        // POST
        HashMap<String, Object> newUser = new HashMap<>();
        newUser.put("name", "Priya M");
        newUser.put("email", "priya.m@gmail.com");
        newUser.put("password", "newpass123");

        Response postRes = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(newUser)
                .post();

        int id = postRes.jsonPath().getInt("id");
        System.out.println("POST Response: " + postRes.asPrettyString());
        System.out.println("Created User ID: " + id);

        // PATCH
        HashMap<String, Object> patchUpdate = new HashMap<>();
        patchUpdate.put("email", "priyadharshini@gmail.com");

        Response patchRes = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(patchUpdate)
                .patch("/" + id);

        System.out.println("PATCH Status Code: " + patchRes.statusCode());
        System.out.println("PATCH Response: " + patchRes.asPrettyString());

        // GET
        Response getRes = RestAssured.get("/" + id);
        System.out.println("GET Response: " + getRes.asPrettyString());

        // PUT
        HashMap<String, Object> putUpdate = new HashMap<>();
        putUpdate.put("name", "Priyadharshini Manikandan");
        putUpdate.put("password", "1234567890");

        Response putRes = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(putUpdate)
                .put("/" + id);

        System.out.println("PUT Response: " + putRes.asPrettyString());

        // DELETE
        Response deleteRes = RestAssured.delete("/" + id);
        System.out.println("DELETE Status: " + deleteRes.statusCode());
    }
}
