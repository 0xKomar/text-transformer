package pl.put.poznan.transformer.logic;

import java.util.Locale;

public class UpperCase {

    public String transform(String text) {
        return text.toUpperCase(Locale.ROOT);
    }
}
