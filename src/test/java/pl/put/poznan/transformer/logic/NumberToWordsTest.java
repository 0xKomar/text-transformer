package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NumberToWordsTest {

    private final NumberToWords converter = new NumberToWords();

    @Test
    void convertsZeroAndBoundaryValues() {
        assertEquals("zero", converter.convert(0));
        assertEquals("dziewięć", converter.convert(9));
        assertEquals("dziesięć", converter.convert(10));
        assertEquals("dziewiętnaście", converter.convert(19));
        assertEquals("dwadzieścia", converter.convert(20));
        assertEquals("sto", converter.convert(100));
        assertEquals("dziewięćset dziewięćdziesiąt dziewięć", converter.convert(999));
        assertEquals("tysiąc", converter.convert(1000));
    }

    @Test
    void convertsAllNumbersFromElevenThroughNineteen() {
        String[] expected = {"jedenaście", "dwanaście", "trzynaście", "czternaście",
                "piętnaście", "szesnaście", "siedemnaście", "osiemnaście", "dziewiętnaście"};
        for (int number = 11; number <= 19; number++) {
            assertEquals(expected[number - 11], converter.convert(number));
        }
    }

    @Test
    void rejectsNumbersOutsideSupportedRange() {
        assertThrows(IllegalArgumentException.class, () -> converter.convert(-1));
        assertThrows(IllegalArgumentException.class, () -> converter.convert(1001));
    }

    @Test
    void convertsDecimalsToTenthsAndHundredths() {
        assertEquals("trzy i pięć dziesiątych", converter.convert(new BigDecimal("3.5")));
        assertEquals("zero i jedna dziesiąta", converter.convert(new BigDecimal("0.1")));
        assertEquals("jeden i dwie dziesiąte", converter.convert(new BigDecimal("1.2")));
        assertEquals("dwanaście i dwadzieścia pięć setnych", converter.convert(new BigDecimal("12.25")));
        assertEquals("sto i jedna setna", converter.convert(new BigDecimal("100.01")));
        assertEquals("dwa i dwadzieścia dwie setne", converter.convert(new BigDecimal("2.22")));
        assertEquals("dwa i dwanaście setnych", converter.convert(new BigDecimal("2.12")));
        assertEquals("pięć", converter.convert(new BigDecimal("5.00")));
    }

    @Test
    void roundsDecimalsToHundredths() {
        assertEquals("trzy i czternaście setnych", converter.convert(new BigDecimal("3.14159")));
        assertEquals("tysiąc", converter.convert(new BigDecimal("999.999")));
        assertThrows(IllegalArgumentException.class, () -> converter.convert(new BigDecimal("1000.01")));
    }

    @Test
    void replacesNumbersInText() {
        assertEquals("Wpłać sto złotych", converter.transform("Wpłać 100 złotych"));
        assertEquals("Mam dwa koty i trzy psy.", converter.transform("Mam 2 koty i 3 psy."));
        assertEquals("Cena to dziewięć i dziewięćdziesiąt dziewięć setnych zł",
                converter.transform("Cena to 9,99 zł"));
        assertEquals("Waga: jeden i pięć dziesiątych kg", converter.transform("Waga: 1.5 kg"));
    }

    @Test
    void leavesUnsupportedNumbersInText() {
        assertEquals("Rok 2026", converter.transform("Rok 2026"));
        assertEquals("Kartka A4", converter.transform("Kartka A4"));
        assertEquals("Dnia 13.12.2026", converter.transform("Dnia 13.12.2026"));
        assertEquals("bez liczb", converter.transform("bez liczb"));
    }

    @Test
    void worksAsPartOfDecoratorChain() {
        assertEquals("wpłać sto złotych",
                new LowerCase(new NumberToWords()).transform("Wpłać 100 złotych"));
    }
}
