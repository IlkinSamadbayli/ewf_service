package app.english_learning_app.repository;

import app.english_learning_app.dao.entity.RefreshTokenEntity;
import app.english_learning_app.dao.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity,Integer> {

    Optional<RefreshTokenEntity> findRefreshTokenByToken(String token);
    Optional<RefreshTokenEntity> findRefreshTokenByUser(UserEntity user);

    @Transactional
    int deleteRefreshTokenByUser(UserEntity user);
}
