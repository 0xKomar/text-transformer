package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Locale;

public class UpperCase {

    private static final Logger logger = LoggerFactory.getLogger(UpperCase.class);

    public String transform(String text) {
        String result = text.toUpperCase(Locale.ROOT);
        logger.debug("upper: \"{}\" -> \"{}\"", text, result);
        return result;
    }
}
