package pl.put.poznan.transformer.logic;

public class Capitalize {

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
        return result.toString();
    }
}
