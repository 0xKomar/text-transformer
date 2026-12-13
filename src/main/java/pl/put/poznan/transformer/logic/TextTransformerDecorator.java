package pl.put.poznan.transformer.logic;

import java.util.Objects;

/**
 * Base class for an operation that decorates another text transformation.
 */
public abstract class TextTransformerDecorator implements TextTransformerOperation {

    protected final TextTransformerOperation decoratedTransformer;

    protected TextTransformerDecorator(TextTransformerOperation decoratedTransformer) {
        this.decoratedTransformer = Objects.requireNonNull(decoratedTransformer, "decoratedTransformer");
    }
}
