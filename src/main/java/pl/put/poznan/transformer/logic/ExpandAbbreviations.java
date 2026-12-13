package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Expands supported abbreviations while preserving the initial letter's case.
 */
public class ExpandAbbreviations extends TextTransformerDecorator {

    private static final Logger logger = LoggerFactory.getLogger(ExpandAbbreviations.class);
    private static final Pattern ABBREVIATION_PATTERN = buildPattern();

    public ExpandAbbreviations() {
        this(new BaseTextTransformer());
    }

    public ExpandAbbreviations(TextTransformerOperation decoratedTransformer) {
        super(decoratedTransformer);
    }

    @Override
    public String transform(String text) {
        String input = decoratedTransformer.transform(text);
        Matcher matcher = ABBREVIATION_PATTERN.matcher(input);
        StringBuilder result = new StringBuilder(input.length());
        int expanded = 0;
        while (matcher.find()) {
            String abbreviation = matcher.group();
            String expansion = expansionWithMatchingInitialCase(abbreviation);
            matcher.appendReplacement(result, Matcher.quoteReplacement(expansion));
            expanded++;
        }
        matcher.appendTail(result);
        logger.debug("expandAbbreviations: expanded {} abbreviations", expanded);
        return result.toString();
    }

    private static String expansionWithMatchingInitialCase(String abbreviation) {
        String expansion = AbbreviationExpansionDictionary.expansions()
                .get(abbreviation.toLowerCase(Locale.ROOT));
        if (Character.isUpperCase(abbreviation.codePointAt(0))) {
            int firstCodePoint = expansion.codePointAt(0);
            return new StringBuilder()
                    .appendCodePoint(Character.toUpperCase(firstCodePoint))
                    .append(expansion.substring(Character.charCount(firstCodePoint)))
                    .toString();
        }
        return expansion;
    }

    private static Pattern buildPattern() {
        List<String> abbreviations = new ArrayList<>(AbbreviationExpansionDictionary.expansions().keySet());
        abbreviations.sort((left, right) -> Integer.compare(right.length(), left.length()));
        List<String> alternatives = new ArrayList<>();
        for (String abbreviation : abbreviations) {
            alternatives.add(Pattern.quote(abbreviation));
        }
        String regex = "(?<![\\p{L}\\p{N}])(?:" + String.join("|", alternatives)
                + ")(?![\\p{L}\\p{N}])";
        return Pattern.compile(regex, Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    }
}
