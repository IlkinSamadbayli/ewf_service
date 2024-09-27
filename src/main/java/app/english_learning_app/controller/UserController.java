package app.english_learning_app.controller;

import app.english_learning_app.model.base.GenericResponse;
import app.english_learning_app.model.dto.ChangePasswordDto;
import app.english_learning_app.model.dto.request.*;
import app.english_learning_app.service.IUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class UserController {

    private final IUserService iUserService;

    @Operation(summary = "You can login", description = "This method is used to login to portal.")
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginRequest userLoginRequest) {

        return iUserService.login(userLoginRequest);
    }

    @Operation(summary = "You can register", description = "This method is used to register to portal.")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRegisterByMailRequest userRegisterRequest) {

        return iUserService.registerUser(userRegisterRequest);
    }


    @Operation(summary = "Set pin")
    @PutMapping("/set-pin")
    public ResponseEntity<?> updatePin(@RequestBody UserPinRequest userPinRequest){
        return iUserService.updatePin(userPinRequest);
    }


    @Operation(summary = "This method is used to send otp to the specified mail")
    @PostMapping("/forgetpassword")
    public ResponseEntity<?> forgetPassword(@RequestBody ForgetPasswordRequest forgetPasswordRequest) {

        return iUserService.forgetPassword(forgetPasswordRequest);
    }
    @Operation(summary = "This method is used to change passsword")
    @PostMapping("/change-password")
    public ResponseEntity<?> forgetPassword(@RequestBody ChangePasswordDto changePasswordDto) {

        return iUserService.changePassword(changePasswordDto);
    }



    @Operation(summary = "This method is used to check otp")
    @PostMapping("/checkotp")
    public ResponseEntity<?> checkOtp(@RequestBody CheckOtpRequest checkOtpRequest) {

        return iUserService.checkOtp(checkOtpRequest);
    }

    @PostMapping("/refreshtoken")
    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequest refreshTokenRequest) {
        return iUserService.refreshToken(refreshTokenRequest.getRefreshToken());
    }

    @GetMapping("/validate-mail/{mail}")
    public ResponseEntity<GenericResponse> validateMail(@PathVariable String mail){
        return iUserService.validateMail(mail);
    }
}
