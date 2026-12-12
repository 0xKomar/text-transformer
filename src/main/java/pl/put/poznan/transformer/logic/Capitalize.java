package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Capitalize {

    private static final Logger logger = LoggerFactory.getLogger(Capitalize.class);

    public String transform(String text) {
        StringBuilder result = new StringBuilder(text.length());
        boolean wordStart = true;
        int i = 0;
        while (i < text.length()) {
            int codePoint = text.codePointAt(i);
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
        logger.debug("capitalize: \"{}\" -> \"{}\"", text, result);
        return result.toString();
    }
}
