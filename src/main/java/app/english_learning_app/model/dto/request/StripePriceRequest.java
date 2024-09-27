package app.english_learning_app.model.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StripePriceRequest {
    @JsonIgnore
    private String currency;
    private Integer amount;
    @JsonIgnore
    private String product;
}
