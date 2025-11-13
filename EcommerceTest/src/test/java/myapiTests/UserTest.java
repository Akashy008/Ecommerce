package myapiTests;

import mybase.BaseTest;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UserTest extends BaseTest {

    @Test(groups = "API")
    public void createUserTest() {

        JSONObject body = new JSONObject();
        body.put("name", "Alex Fletcher");
        body.put("job", "QA Lead");

        Response res = given()
                .header("Content-Type", "application/json")
                .body(body.toString())
            .when()
                .post("/api/users")
            .then()
                .statusCode(201)
                .extract().response();

        System.out.println("POST RESPONSE: " + res.asString());

        Assert.assertEquals(res.jsonPath().getString("name"), "Alex Fletcher");
        Assert.assertEquals(res.jsonPath().getString("job"), "QA Lead");
        Assert.assertNotNull(res.jsonPath().getString("id"));
        Assert.assertNotNull(res.jsonPath().getString("createdAt"));
    }
}