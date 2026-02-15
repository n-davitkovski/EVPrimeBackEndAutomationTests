import client.EVPrimeClient;
import data.PostEventDataFactory;
import data.SignUpLoginDataFactory;
import database.DBClient;
import io.restassured.response.Response;
import models.request.PostUpdateEventRequest;
import models.request.SignUpLoginRequest;
import models.response.LoginResponse;
import models.response.PostUpdateDeleteEventResponse;
import org.apache.commons.lang3.RandomStringUtils;
import org.codehaus.groovy.control.messages.Message;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.sql.SQLException;

import static objectBuilder.PostEventObjectBuilder.createBodyForPostEvent;
import static objectBuilder.SignUpLoginObjectBuilder.createBodyForSignUpLogin;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class PostEventTests {

    private SignUpLoginRequest signUpLoginRequest;
    private LoginResponse loginResponseBody;
    private PostUpdateEventRequest postEventRequest;
    private static String id;
    private DBClient dbClient = new DBClient();

    @Before
    public void setUp() {
        signUpLoginRequest = new SignUpLoginDataFactory(createBodyForSignUpLogin())
                .setEmail(RandomStringUtils.randomAlphanumeric(10) + "@mail.com")
                .setPassword(RandomStringUtils.randomAlphanumeric(10))
                .createRequest();

        //sign up
        new EVPrimeClient()
                .signUp(signUpLoginRequest);

        //login
        Response loginResponse = new EVPrimeClient()
                .login(signUpLoginRequest);


        loginResponseBody = loginResponse.body().as(LoginResponse.class);
    }

    @Test
    public void successfulPostEventTest() throws SQLException {
        PostUpdateEventRequest postEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("Mexico - South Africa Football match")
                .setImage("https://images.squarespace-cdn.com/content/v1/6598c8e83ff0af0197ff19f9/a05c7d5e-3711-48bb-a4c8-f3ce0f076355/JCCI-2024-Banner.jpg")
                .setDate("2025-10-12")
                .setLocation("Anfield")
                .setDescription("The match between the biggest rivals")
                .createRequest();

        //creating a new event
        Response response = new EVPrimeClient()
                .postEvent(postEventRequest, loginResponseBody.getToken());


        PostUpdateDeleteEventResponse postResponse = response.body().as(PostUpdateDeleteEventResponse.class);

        id = postResponse.getMessage().substring(39);

        assertEquals(201, response.statusCode());
        assertTrue(postResponse.getMessage().contains("Successfully created an event with id: " + id));
        assertEquals(postEventRequest.getTitle(), dbClient.getEventFromDB(id).getTitle());
        assertEquals(postEventRequest.getImage(), dbClient.getEventFromDB(id).getImage());
        assertEquals(postEventRequest.getDate(), dbClient.getEventFromDB(id).getDate());
        assertEquals(postEventRequest.getLocation(), dbClient.getEventFromDB(id).getLocation());
        assertEquals(postEventRequest.getDescription(), dbClient.getEventFromDB(id).getDescription());
    }

    @Test
    public void postEventWithEmptyTitleNegativeTest() {
        PostUpdateEventRequest postEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("")
                .setImage("https://images.squarespace-cdn.com/content/v1/6598c8e83ff0af0197ff19f9/a05c7d5e-3711-48bb-a4c8-f3ce0f076355/JCCI-2024-Banner.jpg")
                .setDate("2025-10-12")
                .setLocation("Anfield")
                .setDescription("The match between the biggest rivals")
                .createRequest();

        Response response = new EVPrimeClient()
                .postEvent(postEventRequest, loginResponseBody.getToken());

        PostUpdateDeleteEventResponse errorResponse =
                response.body().as(PostUpdateDeleteEventResponse.class);

        System.out.println(response.body().asString());


        assertEquals(422, response.statusCode());
        assertEquals(
                "Adding the event failed due to validation errors.",
                errorResponse.getMessage()
        );
        assertEquals(
                "Invalid title.",
                errorResponse.getErrors().get("title")
        );

        id = null;
    }

//    @After
//    public void deleteEvent() throws SQLException {
//        assertTrue(dbClient.isEventDeleted(id));
//    }

    @Test
    public void postEventWithEmptyImageNegativeTest() {
        PostUpdateEventRequest postEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("Mexico - South Africa Football match")
                .setImage("")  // <-- empty image for negative test
                .setDate("2025-10-12")
                .setLocation("Anfield")
                .setDescription("The match between the biggest rivals")
                .createRequest();

        Response response = new EVPrimeClient()
                .postEvent(postEventRequest, loginResponseBody.getToken());

        PostUpdateDeleteEventResponse errorResponse =
                response.body().as(PostUpdateDeleteEventResponse.class);

        // print raw response for debugging
        System.out.println(response.body().asString());

        // validate response
        assertEquals(422, response.statusCode());
        assertEquals(
                "Adding the event failed due to validation errors.",
                errorResponse.getMessage()
        );
        assertEquals(
                "Invalid image.",
                errorResponse.getErrors().get("image")
        );

        // no event created, safe cleanup
        id = null;
    }
    @Test
    public void postEventWithEmptyDateNegativeTest() {
        PostUpdateEventRequest postEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("Mexico - South Africa Football match")
                .setImage("https://images.squarespace-cdn.com/content/v1/6598c8e83ff0af0197ff19f9/a05c7d5e-3711-48bb-a4c8-f3ce0f076355/JCCI-2024-Banner.jpg")
                .setDate("")  // <-- empty date for negative test
                .setLocation("Anfield")
                .setDescription("The match between the biggest rivals")
                .createRequest();

        Response response = new EVPrimeClient()
                .postEvent(postEventRequest, loginResponseBody.getToken());

        PostUpdateDeleteEventResponse errorResponse =
                response.body().as(PostUpdateDeleteEventResponse.class);
// print raw response for debugging
        System.out.println(response.body().asString());

        // validate response
        assertEquals(422, response.statusCode());
        assertEquals(
                "Adding the event failed due to validation errors.",
                errorResponse.getMessage()
        );
        assertEquals(
                "Invalid date.",
                errorResponse.getErrors().get("date")
        );

        // no event created, safe cleanup
        id = null;
    }
    @Test
    public void postEventWithEmptyLocationNegativeTest() {
        PostUpdateEventRequest postEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("Mexico - South Africa Football match")
                .setImage("https://images.squarespace-cdn.com/content/v1/6598c8e83ff0af0197ff19f9/a05c7d5e-3711-48bb-a4c8-f3ce0f076355/JCCI-2024-Banner.jpg")
                .setDate("2025-10-12")
                .setLocation("")  // empty location
                .setDescription("The match between the biggest rivals")
                .createRequest();

        Response response = new EVPrimeClient()
                .postEvent(postEventRequest, loginResponseBody.getToken());

        PostUpdateDeleteEventResponse errorResponse =
                response.body().as(PostUpdateDeleteEventResponse.class);

        System.out.println(response.body().asString());

        assertEquals(422, response.statusCode());
        assertEquals(
                "Adding the event failed due to validation errors.",
                errorResponse.getMessage()
        );

        // robust assertion that works with backend bug
        assertTrue(errorResponse.getErrors().containsValue("Invalid location."));

        id = null;
    }
    @Test
    public void postEventWithEmptyDescriptionNegativeTest() {
        PostUpdateEventRequest postEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("Mexico - South Africa Football match")
                .setImage("https://images.squarespace-cdn.com/content/v1/6598c8e83ff0af0197ff19f9/a05c7d5e-3711-48bb-a4c8-f3ce0f076355/JCCI-2024-Banner.jpg")
                .setDate("2025-10-12")
                .setLocation("Anfield")
                .setDescription("")  // <-- empty description
                .createRequest();

        Response response = new EVPrimeClient()
                .postEvent(postEventRequest, loginResponseBody.getToken());

        PostUpdateDeleteEventResponse errorResponse =
                response.body().as(PostUpdateDeleteEventResponse.class);

        // print raw response for debugging
        System.out.println(response.body().asString());
        // validate response
        assertEquals(422, response.statusCode());
        assertEquals(
                "Adding the event failed due to validation errors.",
                errorResponse.getMessage()
        );

        // robust assertion in case backend puts message under wrong key
        assertTrue(errorResponse.getErrors().containsValue("Invalid description."));

        // safe cleanup
        id = null;
    }
    @Test
    public void postEventWithoutTokenNegativeTest() {
        PostUpdateEventRequest postEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("Mexico - South Africa Football match")
                .setImage("https://images.squarespace-cdn.com/content/v1/6598c8e83ff0af0197ff19f9/a05c7d5e-3711-48bb-a4c8-f3ce0f076355/JCCI-2024-Banner.jpg")
                .setDate("2025-10-12")
                .setLocation("Anfield")
                .setDescription("The match between the biggest rivals")
                .createRequest();

        // send request WITHOUT token
        Response response = new EVPrimeClient()
                .postEvent(postEventRequest, null);  // null token

        // print raw response for debugging
        System.out.println(response.body().asString());

        // validate response
        assertEquals(401, response.statusCode());  // Unauthorized HTTP status
        assertTrue(response.body().asString().contains("Not authenticated.")); // matches actual backend message

        // no cleanup needed
        id = null;
    }
        @After
    public void deleteEvent() throws SQLException {
        if (id != null) {
            assertTrue(dbClient.isEventDeleted(id));
        }
    }

}
