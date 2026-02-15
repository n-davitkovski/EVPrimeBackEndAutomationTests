import client.EVPrimeClient;
import data.PostEventDataFactory;
import models.request.PostUpdateEventRequest;
import models.request.SignUpLoginRequest;
import models.response.Event;
import models.response.GetSingleEventResponse;
import models.response.LoginResponse;
import models.response.PostUpdateDeleteEventResponse;
import org.junit.Test;

import static objectBuilder.PostEventObjectBuilder.createBodyForPostEvent;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class GetSingleEventTest {

    @Test
    public void getSingleEventTest() {
        EVPrimeClient client = new EVPrimeClient();

        // Step 1: Sign up & login
        SignUpLoginRequest signupRequest = SignUpLoginRequest.builder()
                .email("davitkovskinikola16@gmail.com")
                .password("Developer#1103")
                .build();

        client.signUp(signupRequest);

        LoginResponse loginResponse = client.login(signupRequest)
                .body().as(LoginResponse.class);
        String token = loginResponse.getToken();

        // Step 2: Create event
        PostUpdateEventRequest postEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("Brazil - Argentina Football match")
                .setImage("https://example.com/event.jpg")
                .setDate("2025-11-20")
                .setLocation("Maracanã Stadium")
                .setDescription("A legendary football rivalry")
                .createRequest();

        PostUpdateDeleteEventResponse postResponse = client
                .postEvent(postEventRequest, token)
                .body().as(PostUpdateDeleteEventResponse.class);

        // Step 2a: Extract eventId from message safely
        // Example message: "Event created successfully with ID: 64783739-2cd1-4340-ace8-e028b6ccde15"
        String message = postResponse.getMessage();
        String eventId = message.substring(message.lastIndexOf(":") + 2); // gets the UUID at the end

        // Step 3: Get single event by ID
        GetSingleEventResponse response = client.getEventById(eventId, token)
                .body().as(GetSingleEventResponse.class);

        // Step 3a: Find the correct event (in case API returns a list)
        Event event = response.getEvents().stream()
                .filter(e -> e.getId().equals(eventId))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Event not found"));

        // Step 4: Assertions
        assertNotNull(event);
        assertEquals(eventId, event.getId());
        assertEquals("Brazil - Argentina Football match", event.getTitle());
        assertEquals("Maracanã Stadium", event.getLocation());
        assertEquals("A legendary football rivalry", event.getDescription());
    }
}
