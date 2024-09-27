package app.english_learning_app.repository;

import app.english_learning_app.dao.entity.OtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpEntity,Integer> {

    @Query("select a from OtpEntity a where a.userEntity.id=:userId and a.status=:status")
    Optional<OtpEntity> findByUserIdAndStatus(Long userId, boolean status );


}
