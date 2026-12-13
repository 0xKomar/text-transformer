package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Abbreviate extends TextTransformerDecorator {

    private static final Logger logger = LoggerFactory.getLogger(Abbreviate.class);

    private static final Pattern PATTERN = buildPattern();

    public Abbreviate() {
        this(new BaseTextTransformer());
    }

    public Abbreviate(TextTransformerOperation decoratedTransformer) {
        super(decoratedTransformer);
    }

    @Override
    public String transform(String text) {
        String input = decoratedTransformer.transform(text);
        Matcher matcher = PATTERN.matcher(input);
        StringBuilder result = new StringBuilder(input.length());
        int replaced = 0;
        while (matcher.find()) {
            String expression = matcher.group();
            String abbreviation = matchCase(AbbreviationDictionary.abbreviationOf(expression), expression);
            logger.debug("Zamiana \"{}\" na \"{}\"", expression, abbreviation);
            matcher.appendReplacement(result, Matcher.quoteReplacement(abbreviation));
            replaced++;
        }
        matcher.appendTail(result);
        logger.info("abbreviate: zamieniono {} wyrażeń", replaced);
        logger.debug("abbreviate: \"{}\" -> \"{}\"", input, result);
        return result.toString();
    }

    private static String matchCase(String abbreviation, String expression) {
        if (Character.isUpperCase(expression.codePointAt(0))) {
            int first = abbreviation.codePointAt(0);
            return new StringBuilder()
                    .appendCodePoint(Character.toUpperCase(first))
                    .append(abbreviation.substring(Character.charCount(first)))
                    .toString();
        }
        return abbreviation;
    }

    private static Pattern buildPattern() {
        List<String> expressions = new ArrayList<>(AbbreviationDictionary.abbreviations().keySet());
        expressions.sort(Comparator.comparingInt(String::length).reversed());
        List<String> alternatives = new ArrayList<>();
        for (String expression : expressions) {
            List<String> words = new ArrayList<>();
            for (String word : expression.toLowerCase(Locale.ROOT).split(" ")) {
                words.add(Pattern.quote(word));
            }
            alternatives.add(String.join("\\s+", words));
        }
        String regex = "(?<![\\p{L}\\p{N}])(?:" + String.join("|", alternatives) + ")(?![\\p{L}\\p{N}])";
        return Pattern.compile(regex, Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    }
}
