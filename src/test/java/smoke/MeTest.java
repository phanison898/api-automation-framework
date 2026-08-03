package smoke;

import base.BaseTest;
import client.AuthClient;
import managers.TokenManager;
import models.request.LoginRequest;
import models.response.LoginResponse;
import models.response.MeResponse;
import org.testng.annotations.Test;
import utils.ConfigReader;

public class MeTest extends BaseTest {
    private final AuthClient authClient = new AuthClient();

    @Test(description = "Verify logged-in user details")
    public void verifyLoggedInUser() {
        LoginRequest request =
                LoginRequest.builder()
                        .username(ConfigReader.getProperty("username"))
                        .password(ConfigReader.getProperty("password"))
                        .expiresInMins(30)
                        .build();
        LoginResponse loginResponse = authClient.login(request);
        TokenManager.setToken(loginResponse.getAccessToken());
        MeResponse meResponse = authClient.me();
    }
}