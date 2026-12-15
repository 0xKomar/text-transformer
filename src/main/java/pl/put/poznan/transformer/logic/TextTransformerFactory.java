package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

/**
 * Builds a decorator chain from transformation names.
 */
@Component
public class TextTransformerFactory {

    private static final Logger logger = LoggerFactory.getLogger(TextTransformerFactory.class);

    /**
     * Creates a transformation chain in the order provided.
     *
     * @param transforms operation names, from first to last
     * @return the composed transformation
     */
    public TextTransformerOperation create(List<String> transforms) {
        Objects.requireNonNull(transforms, "transforms");
        TextTransformerOperation chain = new BaseTextTransformer();
        logger.debug("Building text transformation chain for {}", transforms);
        for (String transform : transforms) {
            logger.info("Adding text transformation '{}'", transform);
            switch (transform == null ? "" : transform) {
                case "upper":
                    chain = new UpperCase(chain);
                    break;
                case "lower":
                    chain = new LowerCase(chain);
                    break;
                case "capitalize":
                    chain = new Capitalize(chain);
                    break;
                case "inverse":
                    chain = new Inverse(chain);
                    break;
                case "numbersToWords":
                    chain = new NumberToWords(chain);
                    break;
                case "abbreviate":
                    chain = new Abbreviate(chain);
                    break;
                case "expandAbbreviations":
                    chain = new ExpandAbbreviations(chain);
                    break;
                default:
                    throw new UnknownTransformException(transform);
            }
        }
        return chain;
    }
}
