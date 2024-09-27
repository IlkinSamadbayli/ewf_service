package app.english_learning_app.repository;

import app.english_learning_app.dao.entity.WordsDictionaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WordDictionaryRepository extends JpaRepository<WordsDictionaryEntity,Long> {
}
