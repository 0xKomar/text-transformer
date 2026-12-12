package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Inverse {

    private static final Logger logger = LoggerFactory.getLogger(Inverse.class);

    public String transform(String text) {
        List<String> characters = splitCharacters(text);
        int size = characters.size();
        StringBuilder result = new StringBuilder(text.length());
        for (int i = 0; i < size; i++) {
            result.append(applyCase(characters.get(size - 1 - i), characters.get(i)));
        }
        logger.debug("inverse: \"{}\" -> \"{}\"", text, result);
        return result.toString();
    }

    private static String applyCase(String character, String pattern) {
        int patternCodePoint = pattern.codePointAt(0);
        if (Character.isUpperCase(patternCodePoint) || Character.isTitleCase(patternCodePoint)) {
            return character.toUpperCase(Locale.ROOT);
        }
        if (Character.isLowerCase(patternCodePoint)) {
            return character.toLowerCase(Locale.ROOT);
        }
        return character;
    }

    private static List<String> splitCharacters(String text) {
        List<String> characters = new ArrayList<>();
        BreakIterator iterator = BreakIterator.getCharacterInstance();
        iterator.setText(text);
        int start = iterator.first();
        for (int end = iterator.next(); end != BreakIterator.DONE; start = end, end = iterator.next()) {
            characters.add(text.substring(start, end));
        }
        return characters;
    }
}
