package data;

import models.request.PostUpdateEventRequest;
import models.request.PutUpdateEventRequest;

public class PutDataFactory {
    PutUpdateEventRequest request;

    public PutDataFactory(PutUpdateEventRequest requestBody){
        request = requestBody;
    }

    public PutDataFactory setImage(String value){
        request.setImage(value);
        return this;
    }

    public PutDataFactory setDate(String value){
        request.setDate(value);
        return this;
    }

    public PutDataFactory setTitle(String value){
        request.setTitle(value);
        return this;
    }

    public PutDataFactory setLocation(String value){
        request.setLocation(value);
        return this;
    }

    public PutDataFactory setDescription(String value){
        request.setDescription(value);
        return this;
    }

    public PutUpdateEventRequest createRequest(){
        return request;
    }
}
