package app.english_learning_app.model.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class WordDictionaryDto {
    private String wordEng;
    private String wordAze;

}
