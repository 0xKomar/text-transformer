package pl.put.poznan.transformer.rest;

/**
 * Indicates that a JSON request is syntactically valid but lacks required data.
 */
public class InvalidTransformRequestException extends RuntimeException {

    public InvalidTransformRequestException(String message) {
        super(message);
    }
}
