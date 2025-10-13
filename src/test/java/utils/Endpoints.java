package utils;

public class Endpoints {
    public static final String BASE_URL = "https://stellarburgers.education-services.ru";
    public static final String MAIN_PAGE = BASE_URL;
    public static final String REGISTER_PAGE = BASE_URL + "/register";
    public static final String LOGIN_PAGE = BASE_URL + "/login";
    public static final String FORGOT_PASSWORD_PAGE = BASE_URL + "/forgot-password";

    // API endpoints
    public static final String API_BASE = BASE_URL + "/api";
    public static final String API_REGISTER = API_BASE + "/auth/register";
    public static final String API_LOGIN = API_BASE + "/auth/login";
    public static final String API_USER = API_BASE + "/auth/user";
    public static final String API_DELETE_USER = API_BASE + "/auth/user";
}