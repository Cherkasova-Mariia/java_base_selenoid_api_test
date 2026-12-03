package tests;

import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.hasKey;
import static org.hamcrest.Matchers.is;

public class WdHubStatusTests extends TestBase {

    private RequestSpecification requestSpec;

    @BeforeEach
    public void setUpRequest() {
        requestSpec = given()
                .log().all()
                .auth().basic("user1", "1234");
    }

    @Test
    public void statusTest() {
        given()
                .spec(requestSpec)
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    public void testMessageFieldContainsExpectedText() {
        given()
                .spec(requestSpec)
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value.message", is("Selenoid HEAD built at unknown"));
    }

    @Test
    public void validationSchemaTest() {
        given()
                .spec(requestSpec)
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/status_response_schemaWd.json"));
    }

    @Test
    public void testReadyKeyIsTru() {
        given()
                .spec(requestSpec)
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value.ready", is(true));
    }

    @Test
    public void testValueHasMessageAndReadyKeys() {
        given()
                .spec(requestSpec)
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value", hasKey("message"))
                .body("value", hasKey("ready"));
    }
}