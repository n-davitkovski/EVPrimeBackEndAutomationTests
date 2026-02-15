package models.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostUpdateDeleteEventResponse {

    private String message;
    private Event event;
    private Map<String, String> errors;

    public String getEventId() {
        return getEventId();
    }

    public String getTitle(){
        return getTitle();
    }
}




