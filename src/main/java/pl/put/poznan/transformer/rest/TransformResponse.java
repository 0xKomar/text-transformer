package pl.put.poznan.transformer.rest;

/**
 * JSON response containing the transformed text.
 */
public class TransformResponse {

    private String result;

    public TransformResponse() {
    }

    public TransformResponse(String result) {
        this.result = result;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }
}
