package pl.put.poznan.transformer.rest;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.util.List;

/**
 * JSON request containing input text and its ordered transformations.
 */
public class TransformRequest {

    @JsonDeserialize(using = StrictStringDeserializer.class)
    private String text;

    @JsonDeserialize(using = StrictStringListDeserializer.class)
    private List<String> transforms;

    public TransformRequest() {
    }

    public TransformRequest(String text, List<String> transforms) {
        this.text = text;
        this.transforms = transforms;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<String> getTransforms() {
        return transforms;
    }

    public void setTransforms(List<String> transforms) {
        this.transforms = transforms;
    }
}
