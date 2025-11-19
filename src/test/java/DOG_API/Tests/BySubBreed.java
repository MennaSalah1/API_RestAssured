package DOG_API.Tests;

import DOG_API.utils.Environment;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

public class  BySubBreed extends Environment {

    @Test(description = "Fetch all sub-breeds of 'hound' breed")
    public void TC01_listAllSubBreeds() {
        given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/hound/list")
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
                .log().body();
    }
    @Test(description = "Verify known sub-breed 'afghan' exists in 'hound'")
    public void TC02_verifySubBreedExists() {
        Response res = given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/hound/list")
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
                .extract().response();

        Assert.assertTrue(res.jsonPath().getList("message").contains("afghan"),
                "Sub-breed 'afghan' should exist in 'hound'");
    }


    @Test(description = " Fetch subbreeds for invalid breed should return 404")
    public void TC03_invalidBreedReturns404() {
        given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/qwerty/list")
                .then()
                .statusCode(404)
                .time(lessThan(3000L));
    }


    @Test(description = "Fetch all images of sub-breed 'afghan' under 'hound'")
    public void TC04_listAllSubBreedImages() {
        given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/hound/afghan/images")
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
                .log().body();
    }
    @Test(description = "Fetch images for invalid sub-breed should return 404")
    public void TC06_invalidSubBreedReturns404() {
        given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/hound/cat/images")
                .then()
                .statusCode(404)
                .time(lessThan(3000L));
    }
}
