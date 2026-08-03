package smoke;

import base.BaseTest;
import managers.TokenManager;
import models.request.LoginRequest;
import models.response.LoginResponse;
import org.testng.annotations.Test;
import utils.ConfigReader;
import validators.LoginValidator;

public class LoginTest extends BaseTest {
    @Test(description = "Verify user login")
    public void verifyLogin() {
        LoginRequest request = LoginRequest.builder()
                .username(ConfigReader.getProperty("username"))
                .password(ConfigReader.getProperty("password"))
                .expiresInMins(30).build();

        LoginResponse response = authClient.login(request);
        LoginValidator.validate(response, request);
        TokenManager.setToken(response.getAccessToken());
    }
}