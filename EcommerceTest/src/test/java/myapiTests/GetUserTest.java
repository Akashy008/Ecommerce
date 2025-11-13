package myapiTests;

import mybase.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GetUserTest extends BaseTest {

    @Test(groups = "API")
    public void getUserTest() {

        Response res = given()
            .when()
                .get("/api/users/2")
            .then()
                .statusCode(200)
                .extract().response();

        System.out.println("GET RESPONSE: " + res.asString());

        Assert.assertEquals(res.jsonPath().getInt("data.id"), 2);
        Assert.assertEquals(res.jsonPath().getString("data.first_name"), "Janet");
    }
}