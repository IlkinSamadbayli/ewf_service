package app.english_learning_app.model.dto.request;

import lombok.Data;

@Data
public class CheckOtpRequestDto {

    private String email;
    private String otp;

}
