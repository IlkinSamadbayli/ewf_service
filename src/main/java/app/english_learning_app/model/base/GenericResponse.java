package app.english_learning_app.model.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Collection;

@Data
@AllArgsConstructor
public class GenericResponse {

    private Boolean success;
    private String message;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Object result;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Collection<?> data;

    public GenericResponse(Boolean success, String message, Object result) {
        this.success = success;
        this.message = message;
        this.result = result;
    }

    public GenericResponse(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public GenericResponse(Boolean success, String message, Collection<?> data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
}
