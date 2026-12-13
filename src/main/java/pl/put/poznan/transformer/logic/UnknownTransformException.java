package pl.put.poznan.transformer.logic;

/**
 * Indicates that a requested transformation name is not supported.
 */
public class UnknownTransformException extends IllegalArgumentException {

    public UnknownTransformException(String transformName) {
        super("Unknown text transformation: " + transformName);
    }
}
