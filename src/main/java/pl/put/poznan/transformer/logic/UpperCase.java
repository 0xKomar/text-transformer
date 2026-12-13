package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Locale;

public class UpperCase extends TextTransformerDecorator {

    private static final Logger logger = LoggerFactory.getLogger(UpperCase.class);

    public UpperCase() {
        this(new BaseTextTransformer());
    }

    public UpperCase(TextTransformerOperation decoratedTransformer) {
        super(decoratedTransformer);
    }

    @Override
    public String transform(String text) {
        String input = decoratedTransformer.transform(text);
        String result = input.toUpperCase(Locale.ROOT);
        logger.debug("upper: \"{}\" -> \"{}\"", input, result);
        return result;
    }
}
