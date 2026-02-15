package models.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

public class GetEventResponse {

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class GetAllEventsResponse {
        private List<Event> events;
    }
}
