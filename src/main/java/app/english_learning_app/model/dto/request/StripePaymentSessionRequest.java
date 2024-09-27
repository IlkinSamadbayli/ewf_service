package app.english_learning_app.model.dto.request;

import app.english_learning_app.model.LineItems;
import app.english_learning_app.model.enumclasses.PaymentModeType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StripePaymentSessionRequest {
    private LineItems items;
    private PaymentModeType mode;
    private String successUrl;
    private String cancelUrl;
}
