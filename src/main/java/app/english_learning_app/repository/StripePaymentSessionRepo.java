package app.english_learning_app.repository;

import app.english_learning_app.dao.entity.StripePaymentSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StripePaymentSessionRepo extends JpaRepository<StripePaymentSessionEntity,Long> {
}
