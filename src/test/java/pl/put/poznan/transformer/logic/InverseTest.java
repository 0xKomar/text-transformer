package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InverseTest {

    private final Inverse inverse = new Inverse();

    @Test
    void odwracaKolejnoscZnakow() {
        assertEquals("kerim", inverse.transform("mirek"));
        assertEquals("!32 ak ,tab", inverse.transform("bat, ka 23!"));
    }

    @Test
    void zachowujeWielkoscLiterNaPozycjach() {
        assertEquals("KerIm", inverse.transform("MirEk"));
        assertEquals("Atok am ala", inverse.transform("Ala ma kota"));
    }

    @Test
    void obslugujePolskieZnaki() {
        assertEquals("ćłóż", inverse.transform("żółć"));
        assertEquals("ĆłóŻ", inverse.transform("ŻółĆ"));
        assertEquals("Źńąjaź", inverse.transform("Źająńź"));
    }

    @Test
    void obslugujeZnakiSpozaPodstawowejPlaszczyzny() {
        assertEquals("b😀a", inverse.transform("a😀b"));
        assertEquals("𝄞x", inverse.transform("x𝄞"));
    }

    @Test
    void nieRozdzielaZnakowLaczacych() {
        assertEquals("xé", inverse.transform("éx"));
    }

    @Test
    void wielkaLiteraNaPozycjiZnakuNiebedacegoLitera() {
        assertEquals("C ba", inverse.transform("Ab c"));
    }

    @Test
    void pustyTekstIJedenZnak() {
        assertEquals("", inverse.transform(""));
        assertEquals("Ż", inverse.transform("Ż"));
    }
}
