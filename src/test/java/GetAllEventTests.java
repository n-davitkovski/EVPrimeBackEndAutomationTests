import client.EVPrimeClient;
import data.PostEventDataFactory;
import io.restassured.response.Response;
import models.request.PostUpdateEventRequest;
import models.request.SignUpLoginRequest;
import models.response.Event;
import models.response.GetEventResponse;
import models.response.LoginResponse;
import models.response.PostUpdateDeleteEventResponse;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static objectBuilder.PostEventObjectBuilder.createBodyForPostEvent;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class GetAllEventTests {

    @Test
    public void getAllEventsTest() {
        EVPrimeClient client = new EVPrimeClient();

        // Step 1: Sign up and login
        SignUpLoginRequest signupRequest = SignUpLoginRequest.builder()
                .email("davitkovskinikola16@gmail.com")
                .password("Developer#1103")
                .build();

        // Create user if it doesn't exist
        client.signUp(signupRequest);

        // Login to get token
        LoginResponse loginResponse = client.login(signupRequest)
                .body().as(LoginResponse.class);
        String token = loginResponse.getToken();

        // Step 2: Post an event
        PostUpdateEventRequest postEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("Mexico - South Africa Football match")
                .setImage("https://images.squarespace-cdn.com/content/v1/6598c8e83ff0af0197ff19f9/a05c7d5e-3711-48bb-a4c8-f3ce0f076355/JCCI-2024-Banner.jpg")
                .setDate("2025-10-12")
                .setLocation("Anfield")
                .setDescription("The match between the biggest rivals")
                .createRequest();

        PostUpdateDeleteEventResponse createdEventResponse = client.postEvent(postEventRequest, token)
                .body().as(PostUpdateDeleteEventResponse.class);

        // Extract event ID from the response message
        String eventId = createdEventResponse.getMessage().substring(39);

        // Step 3: Get all events
        Response getResponse = client.getAllEvents(token);
        assertEquals(200, getResponse.statusCode());

        // Step 4: Deserialize response
        GetEventResponse.GetAllEventsResponse eventsResponse = getResponse.body().as(GetEventResponse.GetAllEventsResponse.class);
        List<Event> events = eventsResponse.getEvents();

        // Step 5: Verify the newly created event exists
        boolean eventExists = events.stream()
                .anyMatch(event -> event.getId().equals(eventId));
        assertTrue(eventExists);
    }

}




