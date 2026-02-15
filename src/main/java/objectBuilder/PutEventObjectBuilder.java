package objectBuilder;

import models.request.PostUpdateEventRequest;
import models.request.PutUpdateEventRequest;

public class PutEventObjectBuilder {
    public static PutUpdateEventRequest createBodyForPostEvent(){
        return PutUpdateEventRequest.builder()
                .title("default title")
                .image("default image")
                .date("2026-01-01")
                .location("default location")
                .description("default description")
                .build();
    }
}
