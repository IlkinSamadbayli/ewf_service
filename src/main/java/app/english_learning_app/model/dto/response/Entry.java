package app.english_learning_app.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Entry {

    private Meta meta;
    private List<EntryData> data;

    @AllArgsConstructor
    @Data
    public class Meta {

    }
}
