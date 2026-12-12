package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CapitalizeTest {

    private final Capitalize capitalize = new Capitalize();

    @Test
    void zamieniaPierwszaLitereKazdegoWyrazu() {
        assertEquals("Capitalize Text", capitalize.transform("capitalize text"));
        assertEquals("Ala Ma Kota", capitalize.transform("ala ma kota"));
    }

    @Test
    void nieZmieniaPozostalychLiter() {
        assertEquals("MIREK I MaRek", capitalize.transform("MIREK i maRek"));
    }

    @Test
    void obslugujePolskieZnaki() {
        assertEquals("Żółta Łódź Ćmy", capitalize.transform("żółta łódź ćmy"));
    }

    @Test
    void zachowujeBialeZnaki() {
        assertEquals("  Ala\tMa\nKota ", capitalize.transform("  ala\tma\nkota "));
    }

    @Test
    void pomijaZnakiPrzedPierwszaLitera() {
        assertEquals("(Ala) \"Ma\" Kota", capitalize.transform("(ala) \"ma\" kota"));
    }

    @Test
    void wyrazZaczynajacySieCyfra() {
        assertEquals("Mam 3d Drukarkę", capitalize.transform("mam 3d drukarkę"));
    }

    @Test
    void pustyTekst() {
        assertEquals("", capitalize.transform(""));
    }
}
