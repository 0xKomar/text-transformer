package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Capitalize extends TextTransformerDecorator {

    private static final Logger logger = LoggerFactory.getLogger(Capitalize.class);

    public Capitalize() {
        this(new BaseTextTransformer());
    }

    public Capitalize(TextTransformerOperation decoratedTransformer) {
        super(decoratedTransformer);
    }

    @Override
    public String transform(String text) {
        String input = decoratedTransformer.transform(text);
        StringBuilder result = new StringBuilder(input.length());
        boolean wordStart = true;
        int i = 0;
        while (i < input.length()) {
            int codePoint = input.codePointAt(i);
            if (Character.isWhitespace(codePoint)) {
                wordStart = true;
                result.appendCodePoint(codePoint);
            } else if (wordStart && Character.isLetterOrDigit(codePoint)) {
                wordStart = false;
                result.appendCodePoint(Character.toTitleCase(codePoint));
            } else {
                result.appendCodePoint(codePoint);
            }
            i += Character.charCount(codePoint);
        }
        logger.debug("capitalize: \"{}\" -> \"{}\"", input, result);
        return result.toString();
    }
}
