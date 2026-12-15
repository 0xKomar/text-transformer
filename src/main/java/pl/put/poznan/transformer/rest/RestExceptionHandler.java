package pl.put.poznan.transformer.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.put.poznan.transformer.logic.UnknownTransformException;

@RestControllerAdvice
public class RestExceptionHandler {

    @NonNull
    private static final MediaType JSON_UTF8 = MediaType.parseMediaType("application/json;charset=UTF-8");

    @ExceptionHandler(InvalidTransformRequestException.class)
    public ResponseEntity<ErrorResponse> handleInvalidRequest(InvalidTransformRequestException exception) {
        return badRequest(exception.getMessage());
    }

    @ExceptionHandler(UnknownTransformException.class)
    public ResponseEntity<ErrorResponse> handleUnknownTransform(UnknownTransformException exception) {
        return badRequest(exception.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleUnreadableMessage(HttpMessageNotReadableException exception) {
        return badRequest("Nieprawidłowy JSON lub typ pola żądania.");
    }

    private ResponseEntity<ErrorResponse> badRequest(String message) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .contentType(JSON_UTF8)
                .body(new ErrorResponse(message));
    }
}
