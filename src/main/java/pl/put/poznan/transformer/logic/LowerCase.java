package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Locale;

public class LowerCase {

    private static final Logger logger = LoggerFactory.getLogger(LowerCase.class);

    public String transform(String text) {
        String result = text.toLowerCase(Locale.ROOT);
        logger.debug("lower: \"{}\" -> \"{}\"", text, result);
        return result;
    }
}
