package app.english_learning_app.model.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserRegisterRequest {


    private String fullName;
    private String username;
    private String password;
    @NotNull
    private String email;
    private String phone;

    private String deviceId;
    private boolean userProOrNot;
}
