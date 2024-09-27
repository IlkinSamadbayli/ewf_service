package app.english_learning_app.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "stripe_payment_orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StripePaymentOrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String currency;
    private Integer amount;
    private String priceId;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id" ,referencedColumnName = "id")
    private StripeProductEntity productEntity;


}
