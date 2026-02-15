package models.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;

public class UpdateEvent {

    @JsonProperty("title")
    private String title;

    @JsonProperty("image")
    private String image;

    @JsonProperty("date")
    private LocalDate date;

    @JsonProperty("location")
    private String location;

    @JsonProperty("description")
    private String description;

    @JsonProperty("message")
    private String message;

    // Default constructor
    public UpdateEvent() {}

    // All-args constructor
    public UpdateEvent(String title, String image, LocalDate date,
                       String location, String description, String message) {
        this.title = title;
        this.image = image;
        this.date = date;
        this.location = location;
        this.description = description;
        this.message = message;
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // Optional: toString for debugging
    @Override
    public String toString() {
        return "UpdateEvent{" +
                "title='" + title + '\'' +
                ", image='" + image + '\'' +
                ", date=" + date +
                ", location='" + location + '\'' +
                ", description='" + description + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
