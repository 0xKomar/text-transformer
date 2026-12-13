package pl.put.poznan.transformer.logic;

/**
 * Applies the requested text transformations in the logic layer.
 *
 * <p>The available operations are supplied when an instance is created. The
 * current implementation provides the original example behavior and converts
 * the input to uppercase; operation selection is not yet applied.
 */
public class TextTransformer {

    /** Names of the transformations requested for this instance. */
    private final String[] transforms;

    /**
     * Creates a transformer configured with the requested operations.
     *
     * @param transforms names of transformations, in requested order
     */
    public TextTransformer(String[] transforms){
        this.transforms = transforms;
    }

    /**
     * Transforms the supplied text.
     *
     * <p>Currently returns the text converted to uppercase, regardless of the
     * configured operation names.
     *
     * @param text input text
     * @return transformed text
     */
    public String transform(String text){
        // of course, normally it would do something based on the transforms
        return text.toUpperCase();
    }
}
