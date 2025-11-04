
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

class IPVerifyTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://api.ipify.org";
    }
    @Test
    public void testStatusCode() {
        given()
                .queryParam("format", "json")
                .when()
                .get()
                .then()
                .statusCode(200);
    }
    @Test
    public void testResponseContainsIpKey() {
        given()
                .queryParam("format", "json")
                .when()
                .get()
                .then()
                .body("$", hasKey("ip"));
    }

    @Test
    public void testIpIsValidFormat() {
        given()
                .queryParam("format", "json")
                .when()
                .get()
                .then()
                .body("ip", matchesPattern("^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)(\\.|$)){4}$"));
    }
    @Test
    public void testResponseTimeUnder2Seconds() {
        given()
                .queryParam("format", "json")
                .when()
                .get()
                .then()
                .time(lessThan(2000L));
    }

    @Test
    public void testContentTypeIsJson() {
        given()
                .queryParam("format", "json")
                .when()
                .get()
                .then()
                .header("Content-Type", containsString("application/json"));
    }
    @Test
    public void testDefaultFormatIsPlainText() {
        String response = when()
                .get()
                .then()
                .statusCode(200)
                .extract().asString();

        System.out.println("Returned IP: " + response);
        assert response.matches("^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)(\\.|$)){4}$");
    }
}
