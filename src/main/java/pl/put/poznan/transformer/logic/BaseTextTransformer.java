package pl.put.poznan.transformer.logic;

/**
 * Base operation that leaves text unchanged.
 */
public class BaseTextTransformer implements TextTransformerOperation {

    @Override
    public String transform(String text) {
        return text;
    }
}
