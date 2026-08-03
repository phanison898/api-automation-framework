package validators;

import models.request.LoginRequest;
import models.response.LoginResponse;
import org.testng.Assert;

public final class LoginValidator {
    private LoginValidator() {
    }

    public static void validate(LoginResponse response, LoginRequest request) {
        validateMandatoryFields(response);
        validateBusinessRules(response, request);
        validateJWT(response);
        validateEmail(response);
    }

    private static void validateMandatoryFields(LoginResponse response) {
        Assert.assertNotNull(response.getAccessToken(), "Access Token is null");
        Assert.assertNotNull(response.getRefreshToken(), "Refresh Token is null");
        Assert.assertTrue(response.getId() > 0, "Invalid User Id");
        Assert.assertNotNull(response.getUsername());
        Assert.assertNotNull(response.getEmail());
        Assert.assertNotNull(response.getFirstName());
        Assert.assertNotNull(response.getLastName());
        Assert.assertNotNull(response.getGender());
        Assert.assertNotNull(response.getImage());
    }

    private static void validateBusinessRules(LoginResponse response, LoginRequest request) {
        Assert.assertEquals(response.getUsername(), request.getUsername(), "Username mismatch");
    }

    private static void validateJWT(LoginResponse response) {
        Assert.assertEquals(response.getAccessToken().split("\\.").length, 3, "Invalid Access Token");
        Assert.assertEquals(response.getRefreshToken().split("\\.").length, 3, "Invalid Refresh Token");
    }

    private static void validateEmail(LoginResponse response) {
        Assert.assertTrue(response.getEmail().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"), "Invalid Email");
    }

}