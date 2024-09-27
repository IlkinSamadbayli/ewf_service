package app.english_learning_app.model.dto.request;


import lombok.Data;

@Data
public class UserRegisterByMailRequest {

    private String userName;
    private String email;
    private String password;

}
