import client.EVPrimeClient;
import data.PostEventDataFactory;
import io.restassured.response.Response;
import models.request.PostUpdateEventRequest;
import models.request.SignUpLoginRequest;
import models.response.*;
import org.junit.Test;

import static objectBuilder.PostEventObjectBuilder.createBodyForPostEvent;
import static org.junit.Assert.*;


public class UpdateEventTest {

    @Test
    public void updateEventTest() {
        EVPrimeClient client = new EVPrimeClient();

        // Login
        SignUpLoginRequest signupRequest = SignUpLoginRequest.builder()
                .email("davitkovskinikola16@gmail.com")
                .password("Developer#1103")
                .build();

        client.signUp(signupRequest);

        String token = client.login(signupRequest)
                .body()
                .as(LoginResponse.class)
                .getToken();

        assertNotNull(token);

        // Create event
        PostUpdateEventRequest createEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("Brazil - Argentina Football match")
                .setImage("https://example.com/event.jpg")
                .setDate("2025-11-20")
                .setLocation("Maracanã Stadium")
                .setDescription("A legendary football rivalry")
                .createRequest();

        String eventId = client.postEvent(createEventRequest, token)
                .body()
                .as(PostUpdateDeleteEventResponse.class)
                .getMessage()
                .substring(createEventRequest.getMessage().lastIndexOf(":") + 2);

        PostUpdateDeleteEventResponse createResponse = client.postEvent(createEventRequest, token)
                .body()
                .as(PostUpdateDeleteEventResponse.class);



        // Update event
        PostUpdateEventRequest updateEventRequest = new PostEventDataFactory(createBodyForPostEvent())
                .setTitle("Brazil vs Argentina - World Cup Qualifier")
                .setImage("https://example.com/updated-event.jpg")
                .setDate("2025-11-22")
                .setLocation("Updated Maracanã Stadium")
                .setDescription("Updated description for the biggest football rivalry")
                .createRequest();

        Response response =
                client.updateEvent(eventId, updateEventRequest, token);

        assertEquals(201, response.statusCode());

        UpdateEventResponse updateResponse =
                response.as(UpdateEventResponse.class);

        assertNotNull(updateResponse);
        assertTrue(updateResponse.getMessage().toLowerCase().contains("success"));

    }
}
