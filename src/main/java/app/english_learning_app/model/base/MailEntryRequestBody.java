package app.english_learning_app.model.base;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class MailEntryRequestBody {
    private List<MailBody> entries;
}
