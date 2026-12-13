package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Locale;

public class LowerCase extends TextTransformerDecorator {

    private static final Logger logger = LoggerFactory.getLogger(LowerCase.class);

    public LowerCase() {
        this(new BaseTextTransformer());
    }

    public LowerCase(TextTransformerOperation decoratedTransformer) {
        super(decoratedTransformer);
    }

    @Override
    public String transform(String text) {
        String input = decoratedTransformer.transform(text);
        String result = input.toLowerCase(Locale.ROOT);
        logger.debug("lower: \"{}\" -> \"{}\"", input, result);
        return result;
    }
}
