package pl.put.poznan.transformer.logic;

import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inverse {

    public String transform(String text) {
        List<String> characters = splitCharacters(text);
        Collections.reverse(characters);
        return String.join("", characters);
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
