package app.english_learning_app.service;

import app.english_learning_app.dao.entity.VerificationCodeEntity;
import app.english_learning_app.dao.entity.UserEntity;
import app.english_learning_app.model.base.GenericResponse;
import app.english_learning_app.model.dto.request.*;
import app.english_learning_app.model.dto.response.ValidateMailResponse;
import app.english_learning_app.model.enumclasses.UserRole;
import app.english_learning_app.repository.UserRepository;
import app.english_learning_app.repository.VerificationCodeRepository;
import app.english_learning_app.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService implements IUserService {


    @Autowired
    private AuthorizationService service;
    @Autowired
    public final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final VerificationCodeRepository verificationCodeRepository;
    private final MailService mailService;


    @Override
    public ResponseEntity<GenericResponse> registerUser(UserRegisterRequestDto userRegisterRequest) {
        try {


//            if (!validateMail(userRegisterRequest.getEmail()).getBody().getSuccess()) {
//                throw new RuntimeException("Invalid mail address");
//            }
            Optional<UserEntity> user = userRepository
                    .findByUsernameIgnoreCaseOrEmail(userRegisterRequest.getUserName(), userRegisterRequest.getEmail());
            if(user.isPresent()) {
                log.info("user register " , user);
                if (user.get().getIsValid()) {
                    return ResponseEntity.status(HttpStatus.OK)
                            .body(new GenericResponse(false, "This %s username or %s email has  already been used"
                                    .formatted(userRegisterRequest.getUserName(), userRegisterRequest.getEmail())));
                } else {
                    userRepository.delete(user.get());
                }
            }

            UserEntity userEntity  = UserEntity.builder()
                    .fullName(userRegisterRequest.getUserName())
                    .username(userRegisterRequest.getUserName())
                    .email(userRegisterRequest.getEmail())
                    .role(UserRole.ROLE_USER)
                    .isActive(false)
                    .isFirstTimeRegister(true)
                    .deviceId(userRegisterRequest.getDeviceId())
                    .isValid(false)
                    .build();


            userRepository.save(userEntity);
          //  String code = UUID.randomUUID().toString();

            Random random = new Random();
            String code = String.format("%06d", random.nextInt(10000));

            VerificationCodeEntity request =  VerificationCodeEntity.builder()
                    .createDate(Calendar.getInstance().getTime())
                    .duration(120)
                    .code(code)
                    .email(userRegisterRequest.getEmail())
                    .build();


            verificationCodeRepository.save(request);
//            mailService.sendEmail(request.getEmail(), "Registration" ,
//                    baseUrl + "/confirmToken?email=" +userRegisterRequest.getEmail() + "&token=" + code);
            mailService.sendEmail(request.getEmail() ,"Registration" ,"Your registration otp :" + code);
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(true, "SUCCESS"));
        } catch (Exception e) {
            log.error("error" + e);
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(false, e.getMessage()));
        }
    }


    @Override
    public ResponseEntity<GenericResponse> login(UserLoginRequestDto userLoginRequestDto) {
        try {
            Optional<UserEntity> user = userRepository.findByUsernameIgnoreCaseOrEmail(userLoginRequestDto.getUsername()
                    , userLoginRequestDto.getUsername());
            if (user.isPresent()) {
                if (!user.get().isActive() || !user.get().getIsValid() )
                    return ResponseEntity.status(HttpStatus.OK).body(
                            new GenericResponse(false, "User is not active"));


                boolean iscorrect = passwordEncoder.matches(userLoginRequestDto.getPassword(), user.get().getPassword());
                if (iscorrect) {
                    HashMap<String, String> resp = new HashMap<>();
                    String newToken = jwtUtil.generateToken(user.get());
                    resp.put("token", newToken);
                    resp.put("email" ,user.get().getEmail());
                    resp.put("username" ,user.get().getUsername());


                  //  Optional<RefreshTokenEntity> refreshTokenOpt = refreshTokenRepository.findRefreshTokenByUser(user.get());
//                    if (refreshTokenOpt.isPresent()) {
//                        updateToken(refreshTokenOpt.get());
//                        resp.put("refreshtoken", refreshTokenOpt.get().getToken());
//                    } else {
//                        var refreshToken = refreshTokenRepository.save(
//                                RefreshTokenEntity.builder()
//                                        .token(UUID.randomUUID().toString())
//                                        .user(user.get())
//                                        .expiration(ZonedDateTime.now().plusMinutes(appProperties.getJwtRefreshTokenValidity()))
//                                        .build());
//                        resp.put("refreshtoken", refreshToken.getToken());
//                    }
                    return ResponseEntity.status(HttpStatus.OK).body(
                            new GenericResponse(true, "SUCCESS", resp));
                }

            }
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(false, "Username or pin is wrong !!!"));
        } catch (Exception e) {
            log.info(e.getMessage());
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(false, "INTERNAL ERROR"));
        }
    }


    @Override
    public ResponseEntity<GenericResponse> validateMail(String mail) {
        try {
            ValidateMailResponse response = (ValidateMailResponse) service.mailValidatorMethod(mail).getBody().getResult();
            String status = response.getEntries().getData().get(0).getStatus();
            if (status.equals("Success")) {
                return ResponseEntity.status(HttpStatus.OK).body(
                        new GenericResponse(true, "Valid mail"));
            } else {
                return ResponseEntity.status(HttpStatus.OK).body(
                        new GenericResponse(false, "Invalid mail"));
            }
        } catch (Exception exception) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new GenericResponse(false, exception.getMessage()));
        }


    }



    @Override
    public ResponseEntity<GenericResponse> forgotPasswordOTP(String param, String notificationType) {
        try {
            VerificationCodeEntity request = new VerificationCodeEntity();
            request.setCreateDate(Calendar.getInstance().getTime());
            request.setDuration(120);

            if (notificationType.equalsIgnoreCase("Email")) {
                //  String code = UUID.randomUUID().toString();
                Random random = new Random();
                String code = String.format("%06d", random.nextInt(10000));
                request.setCode(code);
                request.setEmail(param);
                UserEntity userEntity = userRepository.findByEmail(param).get();
                if (userEntity != null) {
                    request.setUserEntity(userEntity);

                    verificationCodeRepository.save(request);
//               mailService.sendEmail(request.getEmail(), "Forget Password" ,baseUrl + "/resetPassword?email="
//                       + param + "&token=" + code);

                    mailService.sendEmail(request.getEmail(), "Forget Password", "Your otp code:" + code);
                }
            }


            return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(true, "SUCCESS"));
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(false,"INTERNAL ERROR" ));

        }
    }


    @Override
    public ResponseEntity<GenericResponse> setPassword(SetPasswordRequestDto setPasswordRequestDto) {

        Optional<UserEntity> user = userRepository.findByEmail(setPasswordRequestDto.getEmail());
        if (user.isPresent()) {
            UserEntity userEntity = user.get();
          //  if(userEntity.getIsValid()) {////bura duzgun deyil
                userEntity.setPassword(passwordEncoder.encode(setPasswordRequestDto.getPassword()));
                userEntity.setActive(true);
                userEntity.setIsValid(true);
                userRepository.save(userEntity);
                return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(true, "OK"));
//            }else{
//                return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(false,
//                        "User set pin wasn't completed"));
//
//            }
        }

       return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(false ,"Password could not be set"));
    }





    @Override
    public String getVerificationToken(String email, String token) {
        Optional<VerificationCodeEntity> response = verificationCodeRepository.findByEmailAndCode(email, token);
        if (response.isPresent()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(response.get().getCreateDate());
            calendar.add(Calendar.SECOND, response.get().getDuration());
            Date currentTime = Calendar.getInstance().getTime();
            if (currentTime.after(calendar.getTime())) {
                return "Expired";
            }
            return "Valid";
        }

        return "Invalid";
    }

    @Override
    public ResponseEntity<GenericResponse> confirmToken(String email, String token) {
        if( getVerificationToken(email ,token).equals("Valid")){

           return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(true ,"OK"));
       };
        return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(false ,"Token is not valid"));
    }

    @Override
    public ResponseEntity<GenericResponse> invalidateUser(String email) {

        Optional<UserEntity> user = userRepository.findByEmail(email);


        if (user.isPresent()){
            UserEntity userEntity = user.get();
            userEntity.setIsValid(false);
            userRepository.save(userEntity);
            return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(true ,"OK"));

        }

        return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(false ,"INTERNAL ERROR"));

    }
}
