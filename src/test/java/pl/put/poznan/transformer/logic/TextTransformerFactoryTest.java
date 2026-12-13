package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TextTransformerFactoryTest {

    private final TextTransformerFactory factory = new TextTransformerFactory();

    @Test
    void appliesTransformationsInRequestedOrder() {
        assertEquals("mirek", factory.create(Arrays.asList("upper", "lower")).transform("mirek"));
        assertEquals("MIREK", factory.create(Arrays.asList("lower", "upper")).transform("mirek"));
        assertEquals("KERIM", factory.create(Arrays.asList("inverse", "upper")).transform("mirek"));
    }

    @Test
    void emptyChainLeavesTextUnchanged() {
        assertEquals("mirek", factory.create(Collections.emptyList()).transform("mirek"));
    }

    @Test
    void rejectsUnknownTransformationNames() {
        assertThrows(UnknownTransformException.class,
                () -> factory.create(Collections.singletonList("unsupported")));
    }

    @Test
    void facadeUsesTheConfiguredChain() {
        assertEquals("KERIM", new TextTransformer(new String[]{"inverse", "upper"}).transform("mirek"));
    }

    @Test
    void numbersToWordsIsAvailableAsAChainOperation() {
        assertEquals("Wpłać sto złotych",
                factory.create(Collections.singletonList("numbersToWords")).transform("Wpłać 100 złotych"));
    }
}
