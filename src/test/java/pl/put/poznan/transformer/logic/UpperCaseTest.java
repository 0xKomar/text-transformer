package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UpperCaseTest {

    private final UpperCase upperCase = new UpperCase();

    @Test
    void zamieniaMaleLiteryNaWielkie() {
        assertEquals("UPPER", upperCase.transform("upper"));
    }

    @Test
    void obslugujePolskieZnaki() {
        assertEquals("ŻÓŁĆ", upperCase.transform("żółć"));
        assertEquals("ZAŻÓŁĆ GĘŚLĄ JAŹŃ", upperCase.transform("zażółć gęślą jaźń"));
    }

    @Test
    void zostawiaZnakiNiebedaceLiterami() {
        assertEquals("ALA MA 2 KOTY!", upperCase.transform("Ala ma 2 koty!"));
    }

    @Test
    void pustyTekst() {
        assertEquals("", upperCase.transform(""));
    }
}
