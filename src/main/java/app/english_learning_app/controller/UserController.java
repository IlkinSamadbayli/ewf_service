package app.english_learning_app.controller;

import app.english_learning_app.model.base.GenericResponse;
import app.english_learning_app.model.dto.request.*;
import app.english_learning_app.service.IUserService;
import io.swagger.v3.oas.annotations.Operation;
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
    public ResponseEntity<?> login(@RequestBody UserLoginRequestDto userLoginRequestDto) {

        return iUserService.login(userLoginRequestDto);
    }

    @Operation(summary = "You can register", description = "This method is used to register to portal.")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRegisterRequestDto userRegisterRequestDto) {

        return iUserService.registerUser(userRegisterRequestDto);
    }


    @Operation(summary = "Set pin")
    @PutMapping("/set-pin")
    public ResponseEntity<?> setPin(@RequestBody SetPasswordRequestDto requestDto){
        return iUserService.setPassword(requestDto);
    }


    @Operation(summary = "This method is used to send otp to the specified mail")
    @PostMapping("/forget-password")
    public ResponseEntity<?> forgetPassword(@RequestBody ForgetPasswordRequest forgetPasswordRequest) {

       return  iUserService.forgotPasswordOTP(forgetPasswordRequest.getEmail() ,"Email");

    }

//    @PostMapping("reset-password")
//    public ResponseEntity<GenericResponse> resetPassword(@RequestParam("user-id") Integer userId,
//                                                @RequestParam("token") String token, @RequestBody ResetPasswordRequestParam request) {
//        if ((userId != null ) && (token != null || !token.isEmpty())) {
//            String tokenStatus = iUserService.getVerificationToken(userId, token);
//            if (tokenStatus.equals("Valid")) {
//               // if (request.getPassword().equals(request.getConfirmPassword())) {
//                   return iUserService.resetPassword(userId, request.getPassword());
////                } else {
////
////                 return   ResponseEntity.status(HttpStatus.OK).body(
////                            new GenericResponse(false, "Password mismatch"));
////                }
//            } else {
//                return   ResponseEntity.status(HttpStatus.OK).body(
//                        new GenericResponse(false, tokenStatus));
//            }
//        }
//             return   ResponseEntity.status(HttpStatus.OK).body(
//                new GenericResponse(false, "Failed"));
//    }

//    @Operation(summary = "This method is used to change passsword")
//    @PostMapping("/change-password")
//    public ResponseEntity<?> forgetPassword(@RequestBody ChangePasswordDto changePasswordDto) {
//
//        return iUserService.changePassword(changePasswordDto);
//    }
//
//
//
    @Operation(summary = "This method is used to check otp")
    @GetMapping("/check-token")
    public ResponseEntity<GenericResponse> checkOtp(@RequestParam String email ,@RequestParam String token) {

        return iUserService.confirmToken(email ,token);
    }

    @PutMapping("/invalidate-user")
    public ResponseEntity<GenericResponse> invalidate(@RequestParam String email){
        return iUserService.invalidateUser(email);
    }



    @GetMapping("/validate-mail/{mail}")
    public ResponseEntity<GenericResponse> validateMail(@PathVariable String mail){
        return iUserService.validateMail(mail);
    }


}
