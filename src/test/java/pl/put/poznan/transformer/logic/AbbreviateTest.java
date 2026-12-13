package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AbbreviateTest {

    private final Abbreviate abbreviate = new Abbreviate();

    @Test
    void zamieniaWyrazeniaZKryteriowAkceptacji() {
        assertEquals("Pieczywo to np. chleb i bułki", abbreviate.transform("Pieczywo to na przykład chleb i bułki"));
        assertEquals("m.in.", abbreviate.transform("między innymi"));
        assertEquals("itp.", abbreviate.transform("i tym podobne"));
    }

    @Test
    void dzialaNiezaleznieOdWielkosciLiter() {
        assertEquals("Kupię np. mleko", abbreviate.transform("Kupię na PRZYKŁAD mleko"));
        assertEquals("Kupię np. mleko", abbreviate.transform("Kupię nA PrZyKłAd mleko"));
        assertEquals("Są tu m.in. jabłka", abbreviate.transform("Są tu między INNYMI jabłka"));
        assertEquals("Np. mleko", abbreviate.transform("NA PRZYKŁAD mleko"));
    }

    @Test
    void zachowujeWielkaLitereNaPoczatkuZdania() {
        assertEquals("Np. chleb", abbreviate.transform("Na przykład chleb"));
        assertEquals("Pan Prof. spóźnił się na zajęcia", abbreviate.transform("Pan Profesor spóźnił się na zajęcia"));
    }

    @Test
    void zamieniaKilkaWyrazenWJednymTekscie() {
        assertEquals("Owoce, np. jabłka, gruszki itp.",
                abbreviate.transform("Owoce, na przykład jabłka, gruszki i tym podobne"));
        assertEquals("Mamy m.in. psa, kota itd.", abbreviate.transform("Mamy między innymi psa, kota i tak dalej"));
    }

    @Test
    void dopuszczaWieleBialychZnakowMiedzyWyrazami() {
        assertEquals("To np. kot", abbreviate.transform("To na  przykład kot"));
    }

    @Test
    void nieZamieniaFragmentowInnychWyrazow() {
        assertEquals("profesorowie i doktoranci", abbreviate.transform("profesorowie i doktoranci"));
        assertEquals("ina przykład", abbreviate.transform("ina przykład"));
    }

    @Test
    void zostawiaTekstBezWyrazenZeSlownika() {
        assertEquals("Ala ma kota", abbreviate.transform("Ala ma kota"));
        assertEquals("", abbreviate.transform(""));
    }

    @Test
    void slownikZwracaSkrotNiezaleznieOdZapisu() {
        assertEquals("np.", AbbreviationDictionary.abbreviationOf("Na  Przykład"));
        assertEquals("itp.", AbbreviationDictionary.abbreviationOf("I TYM PODOBNE"));
        assertEquals(null, AbbreviationDictionary.abbreviationOf("kot"));
    }
}
