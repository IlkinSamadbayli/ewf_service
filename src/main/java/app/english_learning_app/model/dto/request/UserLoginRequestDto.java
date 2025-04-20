package app.english_learning_app.model.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class UserLoginRequestDto {

    private String username;
    @JsonProperty("pin")
    private String password;

}
