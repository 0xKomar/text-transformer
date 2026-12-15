package pl.put.poznan.transformer.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.put.poznan.transformer.logic.TextTransformerFactory;
import pl.put.poznan.transformer.logic.TextTransformerOperation;

@RestController
@RequestMapping(path = "/transform", produces = "application/json;charset=UTF-8")
public class TextTransformerController {

    private static final Logger logger = LoggerFactory.getLogger(TextTransformerController.class);

    private final TextTransformerFactory transformerFactory;

    public TextTransformerController(TextTransformerFactory transformerFactory) {
        this.transformerFactory = transformerFactory;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public TransformResponse transform(@RequestBody TransformRequest request) {
        logger.info("Received text transformation request");
        if (request == null) {
            throw new InvalidTransformRequestException("Treść żądania jest wymagana.");
        }
        if (request.getText() == null || request.getText().trim().isEmpty()) {
            throw new InvalidTransformRequestException("Pole 'text' nie może być puste.");
        }
        if (request.getTransforms() == null || request.getTransforms().isEmpty()) {
            throw new InvalidTransformRequestException("Pole 'transforms' musi zawierać co najmniej jedną operację.");
        }
        logger.debug("Transforming text '{}' with operations {}", request.getText(), request.getTransforms());

        TextTransformerOperation transformer = transformerFactory.create(request.getTransforms());
        String result = transformer.transform(request.getText());
        logger.debug("Transformation result: '{}'", result);
        return new TransformResponse(result);
    }
}
