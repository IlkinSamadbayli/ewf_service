package app.english_learning_app.model.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StripePriceResponse {
    @JsonProperty("id")
    private String priceId;
    private Boolean active;



//    {
//        "id": "price_1PzHcxP4YWSk2bpc8WPrkzHs",
//            "object": "price",
//            "active": true,
//            "billing_scheme": "per_unit",
//            "created": 1726403551,
//            "currency": "azn",
//            "custom_unit_amount": null,
//            "livemode": false,
//            "lookup_key": null,
//            "metadata": {},
//        "nickname": null,
//            "product": "prod_QqJYNzeuXUL13M",
//            "recurring": null,
//            "tax_behavior": "unspecified",
//            "tiers_mode": null,
//            "transform_quantity": null,
//            "type": "one_time",
//            "unit_amount": 2000,
//            "unit_amount_decimal": "2000"
//    }
}
