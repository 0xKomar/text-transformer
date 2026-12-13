package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExpandAbbreviationsTest {

    private final ExpandAbbreviations expandAbbreviations = new ExpandAbbreviations();

    @Test
    void expandsAllSupportedAbbreviations() {
        assertEquals("profesor doktor na przykład i tym podobne",
                expandAbbreviations.transform("prof. dr np. itp."));
    }

    @Test
    void preservesInitialLetterCase() {
        assertEquals("Pan Profesor spóźnił się na zajęcia",
                expandAbbreviations.transform("Pan Prof. spóźnił się na zajęcia"));
        assertEquals("Na przykład chleb i bułki",
                expandAbbreviations.transform("Np. chleb i bułki"));
    }

    @Test
    void doesNotExpandPartsOfOtherWords() {
        assertEquals("droga drzewo profesorowie", expandAbbreviations.transform("droga drzewo profesorowie"));
    }

    @Test
    void composesWithOtherTransformations() {
        TextTransformerOperation chain = new TextTransformerFactory()
                .create(Arrays.asList("expandAbbreviations", "upper"));
        assertEquals("NA PRZYKŁAD", chain.transform("np."));
    }
}
