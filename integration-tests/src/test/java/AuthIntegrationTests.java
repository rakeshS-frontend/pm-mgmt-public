import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.nullValue;

public class AuthIntegrationTests {

    @BeforeAll
    public static void setup() {
     RestAssured.baseURI = "http://localhost:4004/";
    }

    @Test
    public void shouldReturnOKWithValidToken() {
        String loginPayload = """
                
                {
                  "email": "testuser@test.com",
                  "password": "password123"
                }
                """;
        Response token = RestAssured.given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/login")
                .then()
                .statusCode(200)
                .body("token", notNullValue())
                .extract()
                .response();
        System.out.println(token.jsonPath().getString("token"));
    }

    @Test
    public void shouldReturnUnauthorizedOnInvalidCredentials() {
        String loginPayload = """
                
                {
                  "email": "testuser@test.com",
                  "password": "password123_wrong"
                }
                """;
         RestAssured.given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/login")
                .then()
                .statusCode(401)
                .extract()
                .response();
//        System.out.println(token.jsonPath().getString("token"));
    }


}
