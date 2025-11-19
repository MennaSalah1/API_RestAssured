package DOG_API.Tests;

import DOG_API.utils.Environment;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

public class BrowseBreedList extends Environment {

    @Test(description = "Validate status code 200 for /breed/{breed}/list for valid breed")
    public void TC01_validBreed_status200() {
        given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/chow/list")
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
        ;
    }

    @Test(description = "Validate status code 404 for /breed/{breed}/list for invalid breed")
    public void TC02_invalidBreed_404() {

        given()
                .baseUri(baseUrl)
                .when()
                .get("/breed/cat/list")
                .then()
                .statusCode(404)
                .time(lessThan(3000L));
    }
}
