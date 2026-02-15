package data;

import models.request.DeleteEventRequest;
import models.request.PostUpdateEventRequest;

public class DeleteEventDataFactory {
    DeleteEventRequest request;

    public DeleteEventDataFactory(DeleteEventRequest requestBody){
        request = requestBody;
    }

    public DeleteEventDataFactory setImage(String value){
        request.setImage(value);
        return this;
    }

    public DeleteEventDataFactory setDate(String value){
        request.setDate(value);
        return this;
    }

    public DeleteEventDataFactory setTitle(String value){
        request.setTitle(value);
        return this;
    }

    public DeleteEventDataFactory setLocation(String value){
        request.setLocation(value);
        return this;
    }

    public DeleteEventDataFactory setDescription(String value){
        request.setDescription(value);
        return this;
    }

    public DeleteEventRequest createRequest(){
        return request;
    }
}
