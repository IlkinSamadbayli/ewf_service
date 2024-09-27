package app.english_learning_app.repository;

import app.english_learning_app.dao.entity.IrregularVerbsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IrregularVerbRepository extends JpaRepository<IrregularVerbsEntity,Integer> {
}
