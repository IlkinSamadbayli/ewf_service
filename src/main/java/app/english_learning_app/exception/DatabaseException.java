package app.english_learning_app.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class DatabaseException extends RuntimeException{

    String errCode;
    private String errMessage;

    public DatabaseException(String message,String errCode, String errMessage) {
        super(message);
        this.errCode = errCode;
        this.errMessage = errMessage;
    }
}
