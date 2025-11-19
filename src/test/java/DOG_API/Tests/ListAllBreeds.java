package DOG_API.Tests;

import DOG_API.utils.Environment;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

public class ListAllBreeds extends Environment {

    @Test(description = "Validate that the API returns status code 200 for /breeds/list/all")
    public void TC01_validateStatusCode200_ListAllBreeds() {
        given()
                .baseUri(baseUrl)
                .when()
                .get("/breeds/list/all")
                .then()
                .statusCode(200)
                .time(lessThan(3000L));
    }

    @Test(description = "Verify that the breed 'hound' exists in the list of all breeds")
    public void TC02_verifyHoundExistsInBreedsList() {
        Response res = given()
                .baseUri(baseUrl)
                .when()
                .get("/breeds/list/all")
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
                .extract().response();

        Assert.assertTrue(res.jsonPath().getMap("message").containsKey("hound"),
                "Breed 'hound' should be present in the list of all breeds");
    }

    @Test(description = "Validate that the response status for list all breed is success")
    public void TC03_validateStatusOnly_ListAllBreeds() {
        Response res = given()
                .baseUri(baseUrl)
                .when()
                .get("/breeds/list/all")
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
                .extract().response();

        Assert.assertEquals(res.jsonPath().getString("status"), "success", "Status should be 'success'");
    }

}
