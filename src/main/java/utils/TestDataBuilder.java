package utils;

import models.CreateUserRequest;

public class TestDataBuilder {
    public static CreateUserRequest buildUser() {
        return new CreateUserRequest(
                "Nika",
                "QA Engineer"
        );
    }
}
