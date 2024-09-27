package app.english_learning_app.model.dto.response;

import lombok.Data;

@Data
public class Overview {

    private String id;
    private String submittedOn;
    private String completedOn;
    private String owner;
    private String clientIP;
    private String createdOn;
    private String quality;
    private String deduplication;
    private String status;
    private int noOfEntries;
    private String retention;

}
