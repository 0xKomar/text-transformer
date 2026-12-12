package pl.put.poznan.transformer.logic;

import java.util.Locale;

public class LowerCase {

    public String transform(String text) {
        return text.toLowerCase(Locale.ROOT);
    }
}
