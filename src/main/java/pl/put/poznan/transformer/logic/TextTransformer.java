package pl.put.poznan.transformer.logic;

import java.util.Arrays;

/**
 * Backward-compatible facade that applies the requested transformation chain.
 */
public class TextTransformer implements TextTransformerOperation {

    private final TextTransformerOperation chain;

    /**
     * Creates a transformer configured with operation names in execution order.
     *
     * @param transforms names of transformations
     */
    public TextTransformer(String[] transforms) {
        this.chain = new TextTransformerFactory().create(Arrays.asList(transforms));
    }

    @Override
    public String transform(String text) {
        return chain.transform(text);
    }
}
