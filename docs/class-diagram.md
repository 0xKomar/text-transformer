# Diagram klas UML

Diagram przedstawia warstwę REST i moduł transformacji. Kontroler przyjmuje
`TransformRequest`, a `TextTransformerFactory` buduje z nazw operacji łańcuch
dekoratorów implementujących `TextTransformerOperation`. Błędy żądania
`RestExceptionHandler` zamienia na odpowiedź `400 Bad Request` z `ErrorResponse`.

```mermaid
classDiagram
    class TextTransformerApplication {
        +main(String[] args) void
    }

    class TextTransformerController {
        -TextTransformerFactory transformerFactory
        +transform(TransformRequest request) TransformResponse
    }

    class TransformRequest {
        -String text
        -List~String~ transforms
    }

    class TransformResponse {
        -String result
    }

    class ErrorResponse {
        -String error
    }

    class RestExceptionHandler {
        +handleInvalidRequest(InvalidTransformRequestException) ResponseEntity
        +handleUnknownTransform(UnknownTransformException) ResponseEntity
        +handleUnreadableMessage(HttpMessageNotReadableException) ResponseEntity
    }

    class InvalidTransformRequestException
    class StrictStringDeserializer
    class StrictStringListDeserializer

    class TextTransformerOperation {
        <<interface>>
        +transform(String text) String
    }

    class TextTransformer {
        +TextTransformer(String[] transforms)
        +transform(String text) String
    }

    class BaseTextTransformer {
        +transform(String text) String
    }

    class TextTransformerDecorator {
        <<abstract>>
        #TextTransformerOperation decoratedTransformer
    }

    class TextTransformerFactory {
        +create(List~String~ transforms) TextTransformerOperation
    }

    class UnknownTransformException

    class UpperCase
    class LowerCase
    class Capitalize
    class Inverse
    class Abbreviate
    class ExpandAbbreviations

    class NumberToWords {
        +MAX int
        +convert(int number) String
        +convert(BigDecimal number) String
    }

    class AbbreviationDictionary {
        <<utility>>
        +abbreviations() Map~String,String~
        +abbreviationOf(String expression) String
    }

    class AbbreviationExpansionDictionary {
        <<utility>>
        +expansions() Map~String,String~
    }

    TextTransformerApplication ..> TextTransformerController : Spring Boot component scan
    TextTransformerController --> TextTransformerFactory : uses
    TextTransformerController ..> TransformRequest : reads
    TextTransformerController ..> TransformResponse : returns
    TextTransformerController ..> InvalidTransformRequestException : throws
    TransformRequest ..> StrictStringDeserializer : text
    TransformRequest ..> StrictStringListDeserializer : transforms
    RestExceptionHandler ..> ErrorResponse : returns

    TextTransformerOperation <|.. TextTransformer
    TextTransformerOperation <|.. BaseTextTransformer
    TextTransformerOperation <|.. TextTransformerDecorator
    TextTransformerDecorator <|-- UpperCase
    TextTransformerDecorator <|-- LowerCase
    TextTransformerDecorator <|-- Capitalize
    TextTransformerDecorator <|-- Inverse
    TextTransformerDecorator <|-- NumberToWords
    TextTransformerDecorator <|-- Abbreviate
    TextTransformerDecorator <|-- ExpandAbbreviations
    TextTransformerDecorator o--> TextTransformerOperation : decorates
    TextTransformerFactory ..> TextTransformerDecorator : creates
    TextTransformerFactory ..> UnknownTransformException : throws
    TextTransformer ..> TextTransformerFactory : delegates to
    Abbreviate ..> AbbreviationDictionary : uses
    ExpandAbbreviations ..> AbbreviationExpansionDictionary : uses
```

`TextTransformer` to fasada zgodności z ramą projektu. Kontroler REST z niej nie
korzysta i używa bezpośrednio `TextTransformerFactory`.

`NumberToWords` udostępnia metody `convert(int)` i `convert(BigDecimal)` oraz
transformację tekstu wykorzystywaną w łańcuchu dekoratorów.
