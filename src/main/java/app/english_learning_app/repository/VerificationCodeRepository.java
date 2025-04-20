package app.english_learning_app.repository;

import app.english_learning_app.dao.entity.VerificationCodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface VerificationCodeRepository extends JpaRepository <VerificationCodeEntity,Long>{



    Optional<VerificationCodeEntity> findByEmailAndCode(String email, String token );

    @Query("select a from VerificationCodeEntity a where a.userEntity.id=:userId and a.code=:token")
    Optional<VerificationCodeEntity> findByUserIdAndCode(Integer userId, String token );

    VerificationCodeEntity findByCode(String token);

}
