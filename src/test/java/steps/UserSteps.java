package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.User;
import utils.Endpoints;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserSteps {

    @Step("Создание пользователя")
    public Response createUser(User user) {
        return given()
                .baseUri(Endpoints.BASE_URL)
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(Endpoints.API_REGISTER);
    }

    @Step("Удаление пользователя")
    public Response deleteUser(String accessToken) {
        return given()
                .baseUri(Endpoints.BASE_URL)
                .header("Authorization", accessToken)
                .when()
                .delete(Endpoints.API_DELETE_USER);
    }

    @Step("Логин пользователя")
    public Response loginUser(User user) {
        return given()
                .baseUri(Endpoints.BASE_URL)
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(Endpoints.API_LOGIN);
    }

    @Step("Получение accessToken из ответа")
    public String getAccessToken(Response response) {
        return response.then().extract().path("accessToken");
    }

    @Step("Проверка успешного удаления пользователя")
    public void checkUserDeletedSuccessfully(Response response) {
        response.then()
                .statusCode(202)
                .body("success", equalTo(true))
                .body("message", equalTo("User successfully removed"));
    }

    @Step("Проверка успешного логина")
    public void checkLoginSuccess(Response response, User user) {
        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue())
                .body("user.email", equalTo(user.getEmail().toLowerCase()))
                .body("user.name", equalTo(user.getName()));
    }
}