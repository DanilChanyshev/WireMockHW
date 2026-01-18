import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import jsonutils.JsonUtils;
import jsonutils.JsonValidatorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import restservices.CatalogCoursesRestService;
import restservices.UserRestService;

public class WireMockTest {

  @RegisterExtension
  private static final WireMockExtension WIRE_MOCK = WireMockExtension.newInstance()
          .options(wireMockConfig()
                  .dynamicPort()).build();
  private static final String BASE_URL = "http://localhost:";

  @Test
  public void validateUserScoreTest() {

    String scoreBody = JsonUtils.loadJsonWithPath("fixtures/user-score.json");
    WIRE_MOCK.stubFor(get(urlPathMatching("/user/get/[0-9]+"))
            .willReturn(aResponse()
                    .withStatus(200)
                    .withHeader("Content-Type", "application/json")
                    .withBody(scoreBody)
            )
    );
    UserRestService service = new UserRestService(BASE_URL + WIRE_MOCK.getPort());
    var response = service.getUserScore(78);
    response.statusCode(200);
    JsonValidatorService.validateJsonSchema(
            response.extract().asString(),
            "schemas/user-score-schema.json");
  }

  @Test
  public void validateUserListTest() {
    String userBody = JsonUtils.loadJsonWithPath("fixtures/users.json");
    WIRE_MOCK.stubFor(get(urlEqualTo("/user/get/all"))
            .willReturn(aResponse()
                    .withStatus(200)
                    .withHeader("Content-Type", "application/json")
                    .withBody(userBody)
            )
    );
    UserRestService service = new UserRestService(BASE_URL + WIRE_MOCK.getPort());
    var response = service.getUsersList();
    response.statusCode(200);
    JsonValidatorService.validateJsonSchema(
            response.extract().asString(),
            "schemas/user-schemas.json"
    );
  }

  @Test
  public void validateCatalogCoursesTest() {
    String catalogBody = JsonUtils.loadJsonWithPath("fixtures/courses.json");
    WIRE_MOCK.stubFor(get(urlEqualTo("/cource/get/all"))
            .willReturn(aResponse()
                    .withStatus(200)
                    .withHeader("Content-Type", "application/json")
                    .withBody(catalogBody)
            )
    );
    CatalogCoursesRestService service = new CatalogCoursesRestService(BASE_URL + WIRE_MOCK.getPort());
    var response = service.getCoursesList();
    response.statusCode(200);
    JsonValidatorService.validateJsonSchema(
            response.extract().asString(),
            "schemas/courses-schema.json"
    );
  }
}
