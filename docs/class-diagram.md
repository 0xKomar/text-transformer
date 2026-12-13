# Diagram klas UML

Diagram przedstawia klasy obecne w module aplikacji. `TextTransformerController`
korzysta z `TextTransformer`; `NumberToWords` jest niezależną klasą logiki.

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

    class TextTransformer {
        -String[] transforms
        +TextTransformer(String[] transforms)
        +transform(String text) String
    }

    class NumberToWords {
        +MAX int
        +convert(int number) String
    }

    TextTransformerController ..> TextTransformer : creates and uses
    TextTransformerApplication ..> TextTransformerController : Spring Boot component scan
```

`NumberToWords` nie jest obecnie używana przez kontroler ani `TextTransformer`;
diagram nie przedstawia niezaimplementowanych powiązań.
