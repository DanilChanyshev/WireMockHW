package restservices;

import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;

public class CatalogCoursesRestService {

  private final String baseUrl;

  public CatalogCoursesRestService(String baseUrl) {
    this.baseUrl = baseUrl;
  }

  public ValidatableResponse getCoursesList() {
    return RestAssured.given()
            .baseUri(baseUrl)
            .when()
            .get("/cource/get/all")
            .then()
            .log().all();
  }
}
