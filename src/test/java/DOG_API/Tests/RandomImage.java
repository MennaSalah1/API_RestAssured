package DOG_API.Tests;

import DOG_API.utils.Environment;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

public class RandomImage extends Environment {



        @Test(description = "Validate that the API returns status code 200 for Single randomImage")
        public void TC01_validateStatusCode200_RandomImage() {
            given()
                    .baseUri(baseUrl)
                    .when()
                    .get("/breeds/image/random")
                    .then()
                    .statusCode(200)
                    .time(lessThan(3000L));
        }

        @Test(description = "Verify that the random image URL is not null or empty")
        public void TC02_validateRandomImageUrl_NotNull() {
            Response res = given()
                    .baseUri(baseUrl)
                    .when()
                    .get("/breeds/image/random")
                    .then()
                    .time(lessThan(3000L))
                    .extract().response();

            String imageUrl = res.jsonPath().getString("message");
            Assert.assertNotNull(imageUrl, "Random image URL should not be null");
        }
    @Test(description = "Get 3 random images from all dogs collection")
    public void TC03_GetThreeRandomImages() {

        given()
                .baseUri(baseUrl)
                .when()
                .get("/breeds/image/random/3" )
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
                .log().body();
    }
}




