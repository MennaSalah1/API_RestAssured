package DOG_API.Tests;

import DOG_API.utils.Environment;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

public class ByBreed extends Environment {


    @Test(description = "Fetch all images of breed 'hound'")
    public void TC01_listAllImagesByBreed() {
        Response res = given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/hound/images")
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
                .extract().response();

        System.out.println(res.asPrettyString());
    }

    @Test(description = "Fetch a single random image of breed 'hound'")
    public void TC02_randomImageByBreed() {
        Response res = given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/hound/images/random")
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
                .extract().response();

        System.out.println(res.asPrettyString());
    }

    @Test(description = "Fetch 3 random images of breed 'hound'")
    public void TC03_multipleRandomImagesByBreed() {
        Response res = given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/hound/images/random/3" )
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
                .extract().response();

        System.out.println(res.asPrettyString());
    }

    @Test(description = "Fetch images for invalid breed should return 404")
    public void TC04_invalidBreedImagesReturns404() {
        given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/cat/images")
                .then()
                .statusCode(404)
                .time(lessThan(3000L));
    }
}
