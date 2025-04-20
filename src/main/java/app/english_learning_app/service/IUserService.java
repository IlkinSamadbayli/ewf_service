package app.english_learning_app.service;

import app.english_learning_app.model.base.GenericResponse;
import app.english_learning_app.model.dto.request.*;
import org.springframework.http.ResponseEntity;

public interface IUserService {
    ResponseEntity<GenericResponse> registerUser(UserRegisterRequestDto userRegisterRequestDto);

    ResponseEntity<GenericResponse> login(UserLoginRequestDto userLoginRequestDto);

     ResponseEntity<GenericResponse> forgotPasswordOTP(String param, String notificationType);

      ResponseEntity<GenericResponse> setPassword(SetPasswordRequestDto setPasswordRequestDto);

     String getVerificationToken(String email, String token);



    ResponseEntity<GenericResponse> confirmToken(String email ,String token);


    ResponseEntity<GenericResponse> invalidateUser(String  email);

    ResponseEntity<GenericResponse> validateMail(String mail);


}
