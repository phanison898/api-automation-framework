package managers;

public final class TokenManager {
    private static String accessToken;

    private TokenManager() {
    }

    public static void setToken(String token) {
        accessToken = token;
    }

    public static String getToken() {
        return accessToken;
    }

    public static void clearToken() {
        accessToken = null;
    }

    public static boolean hasToken() {
        return accessToken != null && !accessToken.isBlank();
    }
}