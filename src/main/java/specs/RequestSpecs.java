package specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.http.ContentType.JSON;

public class RequestSpecs {

    public static RequestSpecification defaultSpec() {
        return new RequestSpecBuilder()
                .setContentType(JSON)
                .setAccept(JSON)
                .addHeader("x-api-key", System.getProperty("reqres.api.key"))
                .build();
    }
}
