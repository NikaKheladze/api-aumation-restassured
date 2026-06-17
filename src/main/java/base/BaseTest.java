package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod
    public static void setup() {
        RestAssured.baseURI = "https://reqres.in/api";
        RestAssured.useRelaxedHTTPSValidation();
    }
}
