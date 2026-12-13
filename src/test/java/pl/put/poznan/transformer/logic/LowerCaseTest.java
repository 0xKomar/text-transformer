package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LowerCaseTest {

    private final LowerCase lowerCase = new LowerCase();

    @Test
    void zamieniaWielkieLiteryNaMale() {
        assertEquals("lower", lowerCase.transform("Lower"));
        assertEquals("mirek", lowerCase.transform("MIREK"));
    }

    @Test
    void obslugujePolskieZnaki() {
        assertEquals("żółć", lowerCase.transform("ŻÓŁĆ"));
        assertEquals("zażółć gęślą jaźń", lowerCase.transform("ZAŻÓŁĆ GĘŚLĄ JAŹŃ"));
    }

    @Test
    void zostawiaZnakiNiebedaceLiterami() {
        assertEquals("ala ma 2 koty!", lowerCase.transform("ALA MA 2 KOTY!"));
    }

    @Test
    void pustyTekst() {
        assertEquals("", lowerCase.transform(""));
    }
}
