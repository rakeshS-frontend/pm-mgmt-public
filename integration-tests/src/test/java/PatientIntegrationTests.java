import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.notNullValue;

public class PatientIntegrationTests {

    @BeforeAll
    public static void setup() {
     RestAssured.baseURI = "http://localhost:4004/";
    }


    @Test
    public void shouldResturenAllPatientDetails() {

            String loginPayload = """
                
                {
                  "email": "testuser@test.com",
                  "password": "password123"
                }
                """;
        String token = RestAssured.given()
                    .contentType("application/json")
                    .body(loginPayload)
                    .when()
                    .post("/login")
                    .then()
                    .statusCode(200)
                    .body("token", notNullValue())
                    .extract()
                    .jsonPath()
                    .get("token");



        Response authorization = RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/patients")
                .then()
                .statusCode(200)
                .extract()
                .response();
        assert authorization != null;
//        System.out.println(token.jsonPath().getString("token"));
    }


}
