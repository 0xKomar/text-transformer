package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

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
}
