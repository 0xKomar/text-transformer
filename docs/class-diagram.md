# Diagram klas UML

Diagram przedstawia moduł transformacji. `TextTransformer` pozostaje fasadą
zgodności używaną przez kontroler REST; dekoratory implementują
`TextTransformerOperation`, a fabryka buduje ich łańcuch.

```mermaid
classDiagram
    class TextTransformerApplication {
        +main(String[] args) void
    }

    class TextTransformerController {
        -Logger logger
        +get(String text, String[] transforms) String
        +post(String text, String[] transforms) String
    }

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

    class UpperCase
    class LowerCase
    class Capitalize
    class Inverse
    class Abbreviate

    class UnknownTransformException

    class NumberToWords {
        +MAX int
        +convert(int number) String
    }

    TextTransformerOperation <|.. TextTransformer
    TextTransformerOperation <|.. BaseTextTransformer
    TextTransformerOperation <|.. TextTransformerDecorator
    TextTransformerDecorator <|-- UpperCase
    TextTransformerDecorator <|-- LowerCase
    TextTransformerDecorator <|-- Capitalize
    TextTransformerDecorator <|-- Inverse
    TextTransformerDecorator <|-- NumberToWords
    TextTransformerDecorator <|-- Abbreviate
    TextTransformerDecorator o--> TextTransformerOperation : decorates
    TextTransformerFactory ..> TextTransformerDecorator : creates
    TextTransformerFactory ..> UnknownTransformException : throws
    TextTransformer ..> TextTransformerFactory : delegates to
    TextTransformerController ..> TextTransformer : creates and uses
    TextTransformerApplication ..> TextTransformerController : Spring Boot component scan
```

`NumberToWords` udostępnia zarówno `convert(int)`, jak i transformację tekstu
wykorzystywaną w łańcuchu dekoratorów.
