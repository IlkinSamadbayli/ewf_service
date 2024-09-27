package app.english_learning_app.repository;

import app.english_learning_app.dao.entity.StripeProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StripeProductRepository extends JpaRepository<StripeProductEntity ,Integer> {

    Optional<StripeProductEntity> findByProductName(String productName);
}
