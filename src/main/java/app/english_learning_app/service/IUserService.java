package app.english_learning_app.service;

import app.english_learning_app.model.base.GenericResponse;
import app.english_learning_app.model.dto.ChangePasswordDto;
import app.english_learning_app.model.dto.request.*;
import org.springframework.http.ResponseEntity;

public interface IUserService {
    ResponseEntity<GenericResponse> registerUser(UserRegisterByMailRequest userRegisterRequest);

    ResponseEntity<GenericResponse> login(UserLoginRequest userLoginRequest);

    // ResponseEntity<GenericResponse> updateUser(int id, UserUpdateRequest userUpdateRequest);
//
//    ResponseEntity<GenericResponse> getUser(int id);
//
//    ResponseEntity<GenericResponse> getUsersAdmin();

    ResponseEntity<GenericResponse> forgetPassword(ForgetPasswordRequest forgetPasswordRequest);

    ResponseEntity<GenericResponse> changePassword(ChangePasswordDto changePasswordDto);
   ResponseEntity<GenericResponse> checkOtp(CheckOtpRequest checkOtpRequest);

    ResponseEntity<GenericResponse> refreshToken(String refreshToken);
    ResponseEntity<GenericResponse> updatePin(UserPinRequest userPinRequest);

    ResponseEntity<GenericResponse> validateMail(String mail);


}
