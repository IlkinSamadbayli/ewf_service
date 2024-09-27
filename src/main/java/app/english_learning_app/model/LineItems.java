package app.english_learning_app.model;

import app.english_learning_app.model.enumclasses.PaymentModeType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LineItems {
    private Price priceItems;
    private Integer quantity;


    @Data
    @Builder
    public static class Price {
        private String id;

    }

}
