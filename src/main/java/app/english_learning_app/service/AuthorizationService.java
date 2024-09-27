package app.english_learning_app.service;

import app.english_learning_app.model.base.MailBody;
import app.english_learning_app.model.base.MailEntryRequestBody;
import app.english_learning_app.model.dto.response.AccessToken;
import app.english_learning_app.model.base.GenericResponse;
import app.english_learning_app.model.dto.request.LoginRequest;
import app.english_learning_app.model.dto.response.ValidateMailResponse;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class AuthorizationService {

    @Autowired
    private RestClient restClientBean;

    private String username;
    private String password;


    public  String login() {
        LoginRequest loginRequest = new LoginRequest("99eb9f29a5074d2f8fe3b0ce87338f85" ,"tgdsSQ6HkKr@2Zi");


        ResponseEntity<AccessToken> response = restClientBean.post().uri("/auth/tokens").contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .body(loginRequest)
                .retrieve()
                .toEntity(AccessToken.class);

        return response.getBody().getAccessToken();
    }

    public ResponseEntity<GenericResponse> mailValidatorMethod (String mail) {
        String uri = "/email-validations";
        ResponseEntity<ValidateMailResponse> response = restClientBean.post().uri(uri)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + login())
                .body(new MailEntryRequestBody(List.of(new MailBody(mail))))
                .retrieve()
                .toEntity(ValidateMailResponse.class);
        return ResponseEntity.status(HttpStatus.OK).body(
                new GenericResponse(true, "OK", response.getBody()));

    }
}
