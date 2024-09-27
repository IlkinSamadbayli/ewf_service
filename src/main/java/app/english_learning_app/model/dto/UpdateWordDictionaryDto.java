package app.english_learning_app.model.dto;

import lombok.Data;

@Data
public class UpdateWordDictionaryDto {
    private Long id;
    private String wordEng;
    private String wordAze;
}
