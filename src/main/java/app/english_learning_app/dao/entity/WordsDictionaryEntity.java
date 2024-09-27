package app.english_learning_app.dao.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "words_dictionary")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WordsDictionaryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty(value = "wordEng")
    private String word;
    private String wordTranslationAz;
}
