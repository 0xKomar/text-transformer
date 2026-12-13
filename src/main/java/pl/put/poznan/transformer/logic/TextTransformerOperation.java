package pl.put.poznan.transformer.logic;

/**
 * An operation that transforms text.
 */
public interface TextTransformerOperation {

    /**
     * Transforms the supplied text.
     *
     * @param text input text
     * @return transformed text
     */
    String transform(String text);
}
