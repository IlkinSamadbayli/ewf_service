package app.english_learning_app.repository;

import app.english_learning_app.dao.entity.StripePaymentOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StripePaymentOrderRepo extends JpaRepository<StripePaymentOrderEntity ,Long> {
}
