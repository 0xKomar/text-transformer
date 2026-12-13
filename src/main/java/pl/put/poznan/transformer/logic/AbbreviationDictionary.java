package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public final class AbbreviationDictionary {

    private static final Logger logger = LoggerFactory.getLogger(AbbreviationDictionary.class);

    private static final Map<String, String> ABBREVIATIONS = createAbbreviations();

    private AbbreviationDictionary() {
    }

    public static Map<String, String> abbreviations() {
        return ABBREVIATIONS;
    }

    public static String abbreviationOf(String expression) {
        String normalized = expression.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
        return ABBREVIATIONS.get(normalized);
    }

    private static Map<String, String> createAbbreviations() {
        Map<String, String> abbreviations = new LinkedHashMap<>();
        abbreviations.put("na przykład", "np.");
        abbreviations.put("między innymi", "m.in.");
        abbreviations.put("i tym podobne", "itp.");
        abbreviations.put("i tak dalej", "itd.");
        abbreviations.put("to znaczy", "tzn.");
        abbreviations.put("profesor", "prof.");
        abbreviations.put("doktor", "dr");
        logger.info("Załadowano słownik skrótów: {} pozycji", abbreviations.size());
        return Collections.unmodifiableMap(abbreviations);
    }
}
