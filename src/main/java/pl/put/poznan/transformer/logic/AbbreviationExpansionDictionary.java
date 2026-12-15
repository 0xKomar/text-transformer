package pl.put.poznan.transformer.logic;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Maps supported abbreviations to their full Polish forms.
 */
public final class AbbreviationExpansionDictionary {

    private static final Map<String, String> EXPANSIONS = createExpansions();

    private AbbreviationExpansionDictionary() {
    }

    public static Map<String, String> expansions() {
        return EXPANSIONS;
    }

    private static Map<String, String> createExpansions() {
        Map<String, String> expansions = new LinkedHashMap<>();
        expansions.put("prof.", "profesor");
        expansions.put("dr", "doktor");
        expansions.put("np.", "na przykład");
        expansions.put("itp.", "i tym podobne");
        return Collections.unmodifiableMap(expansions);
    }
}
