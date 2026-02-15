package models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import models.response.Event;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import models.response.UpdateEventResponse;
import models.response.Event;

import java.util.HashMap;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateEventResponse {
    private String message;
    private String eventId; // optional if backend returns it
    private Event event;    // optional if backend returns full event
    private HashMap<String, String> errors;

    @Override
    public String toString() {
        return "UpdateEventResponse{" +
                "message='" + message + '\'' +
                ", event=" + event +
                '}';
    }
}

