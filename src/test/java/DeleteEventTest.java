import client.EVPrimeClient;
import data.PostEventDataFactory;
import io.restassured.response.Response;
import models.request.PostUpdateEventRequest;
import models.request.SignUpLoginRequest;
import models.response.DeleteEventResponse;
import models.response.LoginResponse;
import models.response.PostUpdateDeleteEventResponse;
import org.junit.Test;

import static objectBuilder.PostEventObjectBuilder.createBodyForPostEvent;
import static org.junit.Assert.*;

public class DeleteEventTest {

    @Test
    public void deleteEventTest() {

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
                .setTitle("Delete Test Event")
                .setImage("https://example.com/delete-event.jpg")
                .setDate("2025-12-01")
                .setLocation("Test Stadium")
                .setDescription("Event created for delete test")
                .createRequest();

        PostUpdateDeleteEventResponse createResponse =
                client.postEvent(createEventRequest, token)
                        .body()
                        .as(PostUpdateDeleteEventResponse.class);

        assertNotNull(createResponse);
        assertTrue(createResponse.getMessage().toLowerCase().contains("success"));

        String eventId = createResponse.getMessage()
                .substring(createResponse.getMessage().lastIndexOf(":") + 2);

        assertNotNull(eventId);

        PostUpdateDeleteEventResponse deleteEventResponse = client.postEvent(createEventRequest, token)
                .body()
                .as(PostUpdateDeleteEventResponse.class);

        // Delete event
        Response response = client.deleteEvent(eventId, token);

        assertEquals(200, response.statusCode());

        DeleteEventResponse deleteResponse =
                response.as(DeleteEventResponse.class);

        assertNotNull(deleteResponse);
        assertTrue(deleteResponse.getMessage().toLowerCase().contains("success"));
    }
}
