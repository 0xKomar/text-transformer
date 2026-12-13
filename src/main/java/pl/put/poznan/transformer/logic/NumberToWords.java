package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Zamienia liczby całkowite z zakresu od 0 do 1000 na ich zapis słowny w języku polskim.
 */
public class NumberToWords extends TextTransformerDecorator {

    private static final Logger logger = LoggerFactory.getLogger(NumberToWords.class);
    private static final Pattern INTEGER_PATTERN = Pattern.compile("\\b\\d+\\b");

    private static final String[] UNITS = {
            "zero", "jeden", "dwa", "trzy", "cztery",
            "pięć", "sześć", "siedem", "osiem", "dziewięć"
    };

    private static final String[] TEENS = {
            "dziesięć", "jedenaście", "dwanaście", "trzynaście", "czternaście",
            "piętnaście", "szesnaście", "siedemnaście", "osiemnaście", "dziewiętnaście"
    };

    private static final String[] TENS = {
            "", "", "dwadzieścia", "trzydzieści", "czterdzieści",
            "pięćdziesiąt", "sześćdziesiąt", "siedemdziesiąt", "osiemdziesiąt", "dziewięćdziesiąt"
    };

    private static final String[] HUNDREDS = {
            "", "sto", "dwieście", "trzysta", "czterysta",
            "pięćset", "sześćset", "siedemset", "osiemset", "dziewięćset"
    };

    private static final String THOUSAND = "tysiąc";

    /** Highest integer supported by {@link #convert(int)}. */
    public static final int MAX = 1000;

    public NumberToWords() {
        this(new BaseTextTransformer());
    }

    public NumberToWords(TextTransformerOperation decoratedTransformer) {
        super(decoratedTransformer);
    }

    /**
     * Replaces integer numbers in the supported range with Polish words.
     *
     * @param text input text
     * @return text with supported integers written as words
     */
    @Override
    public String transform(String text) {
        String input = decoratedTransformer.transform(text);
        Matcher matcher = INTEGER_PATTERN.matcher(input);
        StringBuffer result = new StringBuffer(input.length());
        while (matcher.find()) {
            String words = convert(Integer.parseInt(matcher.group()));
            matcher.appendReplacement(result, Matcher.quoteReplacement(words));
        }
        matcher.appendTail(result);
        logger.debug("numbersToWords: \"{}\" -> \"{}\"", input, result);
        return result.toString();
    }

    /**
     * Zwraca zapis słowny liczby.
     *
     * @param number liczba z zakresu od 0 do 1000
     * @return liczba zapisana słownie, np. {@code 215} → {@code "dwieście piętnaście"}
     * @throws IllegalArgumentException gdy liczba jest spoza zakresu
     */
    public String convert(int number) {
        if (number < 0 || number > MAX) {
            throw new IllegalArgumentException("Liczba poza zakresem 0-" + MAX + ": " + number);
        }
        if (number == 0) {
            return UNITS[0];
        }
        if (number == MAX) {
            return THOUSAND;
        }

        StringBuilder result = new StringBuilder();
        int hundreds = number / 100;
        int rest = number % 100;

        if (hundreds > 0) {
            result.append(HUNDREDS[hundreds]);
        }
        if (rest >= 10 && rest < 20) {
            append(result, TEENS[rest - 10]);
        } else {
            int tens = rest / 10;
            int units = rest % 10;
            if (tens > 0) {
                append(result, TENS[tens]);
            }
            if (units > 0) {
                append(result, UNITS[units]);
            }
        }
        return result.toString();
    }

    private static void append(StringBuilder builder, String word) {
        if (builder.length() > 0) {
            builder.append(' ');
        }
        builder.append(word);
    }
}
