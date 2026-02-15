package objectBuilder;

import models.request.PostUpdateEventRequest;

public class PostEventObjectBuilder {
    public static PostUpdateEventRequest createBodyForPostEvent(){
        return PostUpdateEventRequest.builder()
                .title("default title")
                .image("default image")
                .date("2026-01-01")
                .location("default location")
                .description("default description")
                .build();
    }
}
