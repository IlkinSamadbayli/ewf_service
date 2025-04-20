package app.english_learning_app.repository;

import app.english_learning_app.dao.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity ,Integer> {



    Optional<UserEntity> findByUsernameIgnoreCase(String userName);

    Optional<UserEntity> findByUsernameIgnoreCaseOrEmail(String userName, String email);

    Optional<UserEntity> findByEmail(String email);

}
