package app.english_learning_app.service;

import app.english_learning_app.config.AppProperties;
import app.english_learning_app.dao.entity.OtpEntity;
import app.english_learning_app.dao.entity.RefreshTokenEntity;
import app.english_learning_app.dao.entity.UserEntity;
import app.english_learning_app.model.base.GenericResponse;
import app.english_learning_app.model.dto.ChangePasswordDto;
import app.english_learning_app.model.dto.request.*;
import app.english_learning_app.model.dto.response.ValidateMailResponse;
import app.english_learning_app.model.enumclasses.UserRole;
import app.english_learning_app.repository.OtpRepository;
import app.english_learning_app.repository.RefreshTokenRepository;
import app.english_learning_app.repository.UserRepository;
import app.english_learning_app.security.JwtUtil;
import app.english_learning_app.security.SecurityService;
import app.english_learning_app.security.UserPrincipal;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cglib.core.Local;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService implements IUserService {

    @Autowired
    private AuthorizationService service;

    @Autowired
    private AppProperties appProperties
            ;

    //@Value("${application.security.authentication.jwt.refresh-token-validity-in-milliseconds}")
  //  private Long refreshTokenValidity;
    public final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final SecurityService securityService;
    private final OtpRepository otpRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final MailService mailService;


    @Override
    public ResponseEntity<GenericResponse> registerUser(UserRegisterByMailRequest userRegisterRequest) {
        try {



            /* eger musterinin pin-siz setiri varsa hemin setir silinir cunki ugurlu qeydiiyyat sayilmir*/


            if (!service.mailValidatorMethod(userRegisterRequest.getEmail()).getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Invalid mail address");
            }
            log.info(userRegisterRequest.toString());
            Optional<UserEntity> user = userRepository
                    .findByUsernameIgnoreCaseOrEmail(userRegisterRequest.getUserName(), userRegisterRequest.getEmail());
            if (user.isPresent())
                return ResponseEntity.status(HttpStatus.OK)
                        .body(new GenericResponse(false, "Bu %s istifadəçi adı və ya %s mail artıq istifadə edilmişdir!!!"
                                .formatted(userRegisterRequest.getUserName(), userRegisterRequest.getEmail())));

            UserEntity userEntity = userRepository.save(UserEntity.builder()
                    .fullName(userRegisterRequest.getUserName())
                    .username(userRegisterRequest.getUserName())
                    .password(passwordEncoder.encode(userRegisterRequest.getPassword()))
                    .phone(null)
                    .email(userRegisterRequest.getEmail())
                    .role(UserRole.ROLE_USER)
                    .isActive(true)
                    .isFirstTimeRegister(true)
                    .build());


            otpRepository.findByUserIdAndStatus(userEntity.getId(), true).ifPresent(it -> {
                it.setStatus(false);
                otpRepository.save(it);
            });


            Random random = new Random();
            String otp = String.format("%06d", random.nextInt(10000));
            mailService.sendEmail(userRegisterRequest.getEmail(), "Registry Otp", otp);

            otpRepository.save(OtpEntity.builder().code(otp).insert_date(LocalDateTime.now())
                    .status(true).userEntity(userEntity).build());
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(true, "SUCCESS"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(false, e.getMessage()));
        }
    }

    @Override
    public ResponseEntity<GenericResponse> checkOtp(CheckOtpRequest checkOtpRequest) {
        try {

            UserEntity user = userRepository.findByEmail(checkOtpRequest.getEmail()).get();
            OtpEntity otpEntity = otpRepository.findByUserIdAndStatus(user.getId(), true).get();

            otpEntity.setRetryCount(otpEntity.getRetryCount() + 1);
            otpRepository.save(otpEntity);

            if (!otpEntity.getCode().equals(checkOtpRequest.getOtp())) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST).body
                                (new GenericResponse(false, "Yanlş kod daxil edilib"));
            }


            return ResponseEntity
                    .status(HttpStatus.OK).body
                            (new GenericResponse(true, "SUCCESS"));

        } catch (Exception e) {
            log.info(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new GenericResponse(false, "Xəta baş verdi !!!"));
        }
    }

    @Override
    public ResponseEntity<GenericResponse> login(UserLoginRequest userLoginRequest) {
        try {
            Optional<UserEntity> user = userRepository.findByUsernameIgnoreCaseOrEmail(userLoginRequest.getUsername()
                    , userLoginRequest.getUsername());
            if (user.isPresent()) {
                if (!user.get().isActive())
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                            new GenericResponse(false, "Istifadəçi aktiv deyil !!!"));

                if (user.get().getPin()==null) {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                            new GenericResponse(false, "Pin set olunmayib !!!"));
                }

                boolean iscorrect = passwordEncoder.matches(userLoginRequest.getPassword(), user.get().getPassword());
                if (iscorrect) {
                    HashMap<String, String> resp = new HashMap<>();
                    String newToken = jwtUtil.generateToken(user.get());
                    resp.put("token", newToken);
                    Optional<RefreshTokenEntity> refreshTokenOpt = refreshTokenRepository.findRefreshTokenByUser(user.get());
                    if (refreshTokenOpt.isPresent()) {
                        updateToken(refreshTokenOpt.get());
                        resp.put("refreshtoken", refreshTokenOpt.get().getToken());
                    } else {
                        var refreshToken = refreshTokenRepository.save(
                                RefreshTokenEntity.builder()
                                        .token(UUID.randomUUID().toString())
                                        .user(user.get())
                                        .expiration(ZonedDateTime.now().plusMinutes(appProperties.getJwtRefreshTokenValidity()))
                                        .build());
                        resp.put("refreshtoken", refreshToken.getToken());
                    }
                    return ResponseEntity.status(HttpStatus.OK).body(
                            new GenericResponse(true, "SUCCESS", resp));
                }

            }
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(false, "Istifadəçi adı və ya parol səhvdir !!!"));
        } catch (Exception e) {
            log.info(e.getMessage());
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(false, "Xəta baş verdi !!!"));
        }
    }


    @Override
    public ResponseEntity<GenericResponse> forgetPassword(ForgetPasswordRequest forgetPasswordRequest) {
        try {
            if (!service.mailValidatorMethod(forgetPasswordRequest.getEmail()).getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Invalid mail address");
            }
            Optional<UserEntity> userEntityOptional = userRepository.findByEmail(forgetPasswordRequest.getEmail());
            if (userEntityOptional.isEmpty())
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new GenericResponse(false, "İstifadəçi adı mövcud deyil!"));



            userEntityOptional.ifPresent(user -> {
                user.setPin(null);
                user.setIsFirstTimeRegister(false);
                userRepository.save(user);
            });

            otpRepository.findByUserIdAndStatus(userEntityOptional.get().getId(), true).ifPresent(it -> {
                it.setStatus(false);
                otpRepository.save(it);
            });

            Random random = new Random();
            String otp = String.format("%06d", random.nextInt(10000));
            OtpEntity otpEntity = new OtpEntity();
            otpEntity.setUserEntity(userEntityOptional.get());
            otpEntity.setCode(otp);
            otpEntity.setInsert_date(LocalDateTime.now());
            otpEntity.setStatus(true);
            otpRepository.save(otpEntity);

            HashMap<String, String> resp = new LinkedHashMap<>();
            String email = userEntityOptional.get().getEmail();
            resp.put("email", email);
            resp.put("otp", otp);
            mailService.sendEmail(email, "English Learning with Farid şifrə yeniləmə", "Sizin otp şifrəniz : " + otp);

            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(true, "SUCCESS", resp));
        } catch (Exception e) {
            log.info(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new GenericResponse(false, "Xəta baş verdi !!!"));
        }

    }

    @Override
    public ResponseEntity<GenericResponse> changePassword(ChangePasswordDto changePasswordDto) {
        Optional<UserEntity> userEntity = userRepository.findByEmail(changePasswordDto.getEmail());
        if (userEntity.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new GenericResponse(false, "İstifadəçi adı mövcud deyil!"));


        userEntity.ifPresent(user -> {user.setPassword(passwordEncoder.encode(changePasswordDto.getPassword()));
        userRepository.save(user);});

        return ResponseEntity.status(HttpStatus.OK).body(
                new GenericResponse(true ,"SUCCESS"));
    }

    @Override
    public ResponseEntity<GenericResponse> refreshToken(String refreshtoken) {
        try {
            Optional<RefreshTokenEntity> refreshTokenOpt = refreshTokenRepository.findRefreshTokenByToken(refreshtoken.strip());
            if (!refreshTokenOpt.isPresent())
                return ResponseEntity.status(HttpStatus.OK).body(
                        new GenericResponse(false, "Refresh token %s tapılmadı".formatted(refreshtoken)));
            if (refreshTokenOpt.get().getExpiration().isBefore(ZonedDateTime.now(ZoneId.systemDefault()))) {
                refreshTokenRepository.deleteRefreshTokenByUser(refreshTokenOpt.get().getUser());
                return ResponseEntity.status(HttpStatus.OK).body(
                        new GenericResponse(false, "Refresh token %s  is expired ".formatted(refreshtoken)));
            }

            HashMap<String, String> resp = new HashMap<>();
            String newtoken = jwtUtil.generateToken(refreshTokenOpt.get().getUser());
            resp.put("token", newtoken);
            resp.put("refreshtoken", refreshtoken);
            updateToken(refreshTokenOpt.get());
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(true, "SUCCESS", resp));
        } catch (Exception e) {
            log.info(e.getMessage());
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(false, "Xəta baş verdi !!!"));
        }
    }

    @Override
    public ResponseEntity<GenericResponse> updatePin(UserPinRequest userPinRequest) {

        try {
            UserEntity user = userRepository.findByEmail(userPinRequest.getEmail()).get();
            user.setPin(userPinRequest.getPin());
            userRepository.save(user);


            if (user.getIsFirstTimeRegister()){
                mailService.sendEmail(userPinRequest.getEmail(), "Successful Register", "Tebrikler! Siz ugurla qeydiyyatdan kecdiniz");
            }
            else {
                mailService.sendEmail(userPinRequest.getEmail(), "Password successfully changed", "Sifrenin yenilenmesi ugurla basa catdi");
            }


            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(true, "Pin ugurla set olundu"));


        } catch (Exception e) {
            log.info(e.getMessage());
            return ResponseEntity.status(HttpStatus.OK).body(
                    new GenericResponse(false, "Xəta baş verdi !!!"));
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
                throw new RuntimeException("Invalid mail");
            }
        } catch (Exception exception) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new GenericResponse(false, exception.getMessage()));
        }


    }

    private void updateToken(RefreshTokenEntity refreshToken) {
        refreshToken.setExpiration(ZonedDateTime.now(ZoneId.systemDefault()).plusMinutes(appProperties.getJwtRefreshTokenValidity()));
        refreshTokenRepository.save(refreshToken);
    }
}
