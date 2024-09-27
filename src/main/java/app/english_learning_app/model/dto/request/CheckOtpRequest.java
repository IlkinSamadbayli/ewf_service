package app.english_learning_app.model.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
public class CheckOtpRequest {

    private String email;
    private String otp;

}
