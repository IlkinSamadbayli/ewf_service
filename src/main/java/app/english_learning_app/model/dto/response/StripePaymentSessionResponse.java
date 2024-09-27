package app.english_learning_app.model.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StripePaymentSessionResponse {
    @JsonProperty("id")
    private String sessionId;
    private String url;
    @JsonProperty("status")
    private String paymentStatus;

}
