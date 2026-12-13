package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Zamienia liczby na ich zapis słowny w języku polskim.
 *
 * <p>Obsługuje liczby całkowite od 0 do 1000 oraz liczby dziesiętne
 * z dokładnością do części setnych, np. {@code 3,5} → {@code "trzy i pięć dziesiątych"}.
 */
public class NumberToWords extends TextTransformerDecorator {

    private static final Logger logger = LoggerFactory.getLogger(NumberToWords.class);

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

    private static final String[] TENTHS = {"dziesiąta", "dziesiąte", "dziesiątych"};

    private static final String[] HUNDREDTHS = {"setna", "setne", "setnych"};

    /**
     * Liczba zapisana cyframi, z opcjonalną częścią dziesiętną po kropce lub przecinku.
     * Nie łapie cyfr sklejonych z literami (np. {@code A4}) ani fragmentów dat
     * i list typu {@code 13.12.2026} czy {@code 1,2,3}.
     */
    private static final Pattern NUMBER = Pattern.compile(
            "(?<![\\p{L}\\p{N}]|\\d[.,])\\d+(?:[.,]\\d+)?(?![\\p{L}\\p{N}]|[.,]\\d)");

    /** Highest integer supported by {@link #convert(int)}. */
    public static final int MAX = 1000;

    public NumberToWords() {
        this(new BaseTextTransformer());
    }

    public NumberToWords(TextTransformerOperation decoratedTransformer) {
        super(decoratedTransformer);
    }

    /**
     * Zastępuje w tekście liczby zapisane cyframi ich zapisem słownym.
     * Liczby większe niż 1000 zostają bez zmian.
     *
     * @param text tekst wejściowy
     * @return tekst z liczbami zapisanymi słownie, np. {@code "Wpłać 100 złotych"} →
     *         {@code "Wpłać sto złotych"}
     */
    @Override
    public String transform(String text) {
        String input = decoratedTransformer.transform(text);
        Matcher matcher = NUMBER.matcher(input);
        StringBuilder result = new StringBuilder(input.length());
        int replaced = 0;
        while (matcher.find()) {
            String number = matcher.group();
            BigDecimal value = new BigDecimal(number.replace(',', '.'));
            String words = number;
            if (value.setScale(Math.min(value.scale(), 2), RoundingMode.HALF_UP)
                    .compareTo(BigDecimal.valueOf(MAX)) <= 0) {
                words = convert(value);
                replaced++;
                logger.debug("Zamiana \"{}\" na \"{}\"", number, words);
            }
            matcher.appendReplacement(result, Matcher.quoteReplacement(words));
        }
        matcher.appendTail(result);
        logger.info("numbersToWords: zamieniono {} liczb", replaced);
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

    /**
     * Zwraca zapis słowny liczby dziesiętnej. Liczby z więcej niż dwoma
     * miejscami po przecinku są zaokrąglane do części setnych.
     *
     * @param number liczba z zakresu od 0 do 1000
     * @return liczba zapisana słownie, np. {@code 12.25} →
     *         {@code "dwanaście i dwadzieścia pięć setnych"}
     * @throws IllegalArgumentException gdy liczba jest spoza zakresu
     */
    public String convert(BigDecimal number) {
        int scale = Math.min(Math.max(number.scale(), 0), 2);
        BigDecimal value = number.setScale(scale, RoundingMode.HALF_UP);
        if (value.signum() < 0 || value.compareTo(BigDecimal.valueOf(MAX)) > 0) {
            throw new IllegalArgumentException("Liczba poza zakresem 0-" + MAX + ": " + number);
        }

        String integerWords = convert(value.intValue());
        int fraction = value.remainder(BigDecimal.ONE).movePointRight(scale).intValue();
        if (fraction == 0) {
            return integerWords;
        }
        return integerWords + " i " + fractionWords(fraction, scale == 1 ? TENTHS : HUNDREDTHS);
    }

    private String fractionWords(int fraction, String[] forms) {
        if (fraction == 1) {
            return "jedna " + forms[0];
        }
        String words = convert(fraction);
        int lastDigit = fraction % 10;
        boolean teen = fraction % 100 >= 10 && fraction % 100 < 20;
        if (lastDigit == 2 && !teen) {
            words = words.substring(0, words.length() - "dwa".length()) + "dwie";
        }
        if (lastDigit >= 2 && lastDigit <= 4 && !teen) {
            return words + " " + forms[1];
        }
        return words + " " + forms[2];
    }

    private static void append(StringBuilder builder, String word) {
        if (builder.length() > 0) {
            builder.append(' ');
        }
        builder.append(word);
    }
}
