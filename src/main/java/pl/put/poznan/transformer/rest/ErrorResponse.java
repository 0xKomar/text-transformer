package pl.put.poznan.transformer.rest;

/**
 * JSON error response returned for invalid transformation requests.
 */
public class ErrorResponse {

    private final String error;

    public ErrorResponse(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }
}
