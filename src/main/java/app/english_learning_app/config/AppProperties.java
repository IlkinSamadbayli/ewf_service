package app.english_learning_app.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

//@PropertySource(value = {"file:/D:/eng-app-config.properties"})
@PropertySource(value = {"file:/Users/ilkin/Development/learnengwithfarid/eng-app-config.properties"} ,ignoreResourceNotFound = true)
@Component
@Getter
@Setter
public class AppProperties {
    @Value("${application.security.authentication.jwt.secret}")
    private String jwtSecret;

    @Value("${application.security.authentication.jwt.access-token-validity-in-milliseconds}")
    private Long jwtAccessTokenValidity;
//    @Value("${application.security.authentication.jwt.refresh-token-validity-in-milliseconds}")
//    private Long jwtRefreshTokenValidity;
    @Value("${spring.mail.host}")
    private String hostMail;



    @Value("${spring.mail.port}")
    private String mailPort;
    @Value("${spring.mail.username}")
    private String mailUsername;
    @Value("${spring.mail.password}")
    private String mailPassword;

    @Value("${stripe.api.key}")
    private String stripeApiKey ;
    @Value("${verifalia.base.url}")
    private String verifyMailBaseUrl;

    @Value("${payment.url}")
    private String paymentUrl;



}
