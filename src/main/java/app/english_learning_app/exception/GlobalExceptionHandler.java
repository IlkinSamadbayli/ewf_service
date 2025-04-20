package app.english_learning_app.exception;

import app.english_learning_app.model.base.GenericResponse;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {


    @ExceptionHandler({Exception.class})
    public ResponseEntity<GenericResponse> handleGeneralException(DatabaseException ex) {
        log.error("GlobalExceptionHandler catched internal exception: ", ex);
        return ResponseEntity.status(HttpStatus.OK).body(
                new GenericResponse(false, "Error happened during internal processing", ex.getMessage()));

    }

    @ExceptionHandler(UnrecognizedPropertyException.class)
    public ResponseEntity<String> handleUnrecognizedPropertyException(UnrecognizedPropertyException ex) {
        String errorMessage = "Invalid JSON field: " + ex.getPropertyName();
        log.error("GlobalExceptionHandler catched internal exception: ", ex);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }
}
