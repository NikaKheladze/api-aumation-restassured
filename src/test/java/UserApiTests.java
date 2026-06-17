import base.BaseTest;
import models.CreateUserRequest;
import models.CreateUserResponse;
import org.testng.annotations.Test;
import specs.RequestSpecs;
import utils.TestDataBuilder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class UserApiTests extends BaseTest {

    @Test
    public void shouldGetUsersList() {

        given()
                .spec(RequestSpecs.defaultSpec())
                .when()
                .get("/users?page=2")
                .then()
                .statusCode(200)
                .body("page", equalTo(2))
                .body("data.size()", greaterThan(0))
                .body("data[0].id", notNullValue());
    }

    @Test
    public void shouldCreateUserSuccessfully() {

        CreateUserRequest request = TestDataBuilder.buildUser();

        CreateUserResponse response =
                given()
                        .spec(RequestSpecs.defaultSpec())
                        .body(request)
                        .when()
                        .post("/users")
                        .then()
                        .statusCode(201)
                        .extract()
                        .as(CreateUserResponse.class);

        assertEquals(request.getName(), response.getName());
        assertEquals(request.getJob(), response.getJob());
        assertNotNull(response.getId());
        assertNotNull(response.getCreatedAt());
    }
}
