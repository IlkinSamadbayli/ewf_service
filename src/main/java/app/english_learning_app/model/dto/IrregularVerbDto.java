package app.english_learning_app.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class IrregularVerbDto {
    private String verbEng;
    private String pastSimple;
    private String pastParticiple;
    private String verbTranslationAz;
}
