package client;

import data.PutDataFactory;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.request.DeleteEventRequest;
import models.request.PostUpdateEventRequest;
import models.request.SignUpLoginRequest;
import util.Configuration;

import static io.restassured.RestAssured.given;
import static util.Configuration.BASE_URL;

public class EVPrimeClient {
    public Response signUp(SignUpLoginRequest requestBody) {
        return given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .post(Configuration.SIGN_UP)
                .thenReturn();
    }

    public Response login(SignUpLoginRequest requestBody) {
        return given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .post(Configuration.LOGIN)
                .thenReturn();
    }

    public Response postEvent(PostUpdateEventRequest requestBody, String token) {
        return given()
                .header("Authorization", "bearer " + token)
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .post(Configuration.EVENTS)
                .thenReturn();
    }


    public Response putEvent(PutDataFactory requestBody, String token) {
        return given()
                .header("Authorization", "bearer " + token)
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .post(Configuration.EVENTS)
                .thenReturn();
    }

    public void signup(SignUpLoginRequest signupRequest) {
    }

//    public Response getAllEvents(SignUpLoginRequest requestBody, String token) {
//        return RestAssured
//                .given()
//                .header("Authorization","bearer " + token)
//                .contentType(ContentType.JSON)
//                .when().log().all()
//                .body(requestBody)
//                .post(Configuration.EVENTS)
//                .thenReturn();
//    }

    public Response getAllEvents(String token) {
        return given()
                .header("Authorization", "bearer " + token)
                .contentType(ContentType.JSON)
                .when().log().all()
                .get(Configuration.EVENTS) // use GET instead of POST
                .thenReturn();
    }

    public Response getEventById(String id, String token) {
        return given()
                .header("Authorization", "bearer " + token)
                .contentType(ContentType.JSON)
                .when().log().all()
                .get(Configuration.EVENTS) // use GET instead of POST
                .thenReturn();
    }

    public Response updateEvent(String eventId,
                                PostUpdateEventRequest request,
                                String token) {

        return given()
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .put("/events/" + eventId);
    }
    public Response deleteEvent(String eventId, String token) {
        return given()
                .header("Authorization", "Bearer " + token)
                .pathParam("id", eventId)
                .when()
                .delete("/events/{id}")
                .then()
                .extract()
                .response();
    }

    public Response login(String eventId,SignUpLoginRequest request) {
        return given()
                .contentType("application/json")
                .body(request)
                .when()
                .post("/login");
    }
}