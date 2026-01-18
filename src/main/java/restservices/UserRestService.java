package restservices;

import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;

public class UserRestService {

  private final String baseUrl;

  public UserRestService(String baseUrl) {
    this.baseUrl = baseUrl;
  }

  public ValidatableResponse getUserScore(final int userId) {
    return RestAssured.given()
            .baseUri(baseUrl)
            .when()
            .get("/user/get/" + userId)
            .then()
            .log().all();
  }

  public ValidatableResponse getUsersList() {
    return RestAssured.given()
            .baseUri(baseUrl)
            .when()
            .get("/user/get/all")
            .then()
            .log().all();
  }
}
