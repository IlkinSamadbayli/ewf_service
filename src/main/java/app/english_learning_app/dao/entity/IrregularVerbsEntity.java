package app.english_learning_app.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name =  "irregular_verbs")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IrregularVerbsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String verbEng;
    private String pastSimple;
    private String pastParticiple;
    private String verbTranslationAz;
}
