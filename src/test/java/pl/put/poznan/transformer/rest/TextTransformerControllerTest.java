package pl.put.poznan.transformer.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.lang.NonNull;
import org.springframework.test.web.servlet.MockMvc;
import pl.put.poznan.transformer.app.TextTransformerApplication;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = TextTransformerApplication.class)
@AutoConfigureMockMvc
class TextTransformerControllerTest {

    @NonNull
    private static final MediaType JSON_UTF8 = MediaType.parseMediaType("application/json;charset=UTF-8");

    @Autowired
    private MockMvc mockMvc;

    @Test
    void transformsSingleOperation() throws Exception {
        mockMvc.perform(post("/transform")
                        .contentType(JSON_UTF8)
                        .content("{\"text\":\"tekst\",\"transforms\":[\"upper\"]}"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(JSON_UTF8))
                .andExpect(content().json("{\"result\":\"TEKST\"}"));
    }

    @Test
    void transformsInOrderAndPreservesPolishCharacters() throws Exception {
        mockMvc.perform(post("/transform")
                        .contentType(JSON_UTF8)
                        .content("{\"text\":\"żółć\",\"transforms\":[\"inverse\",\"upper\"]}"))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"result\":\"ĆŁÓŻ\"}"));
    }

    @Test
    void rejectsUnknownTransform() throws Exception {
        expectBadRequest("{\"text\":\"tekst\",\"transforms\":[\"unknown\"]}");
    }

    @Test
    void rejectsEmptyText() throws Exception {
        expectBadRequest("{\"text\":\"\",\"transforms\":[\"upper\"]}");
    }

    @Test
    void rejectsMissingText() throws Exception {
        expectBadRequest("{\"transforms\":[\"upper\"]}");
    }

    @Test
    void rejectsNullText() throws Exception {
        expectBadRequest("{\"text\":null,\"transforms\":[\"upper\"]}");
    }

    @Test
    void rejectsEmptyTransformList() throws Exception {
        expectBadRequest("{\"text\":\"tekst\",\"transforms\":[]}");
    }

    @Test
    void rejectsMissingTransformList() throws Exception {
        expectBadRequest("{\"text\":\"tekst\"}");
    }

    @Test
    void rejectsNullTransformList() throws Exception {
        expectBadRequest("{\"text\":\"tekst\",\"transforms\":null}");
    }

    @Test
    void rejectsMalformedJson() throws Exception {
        expectBadRequest("{\"text\":\"tekst\",\"transforms\":[\"upper\"");
    }

    @Test
    void rejectsIncorrectTextType() throws Exception {
        expectBadRequest("{\"text\":123,\"transforms\":[\"upper\"]}");
    }

    @Test
    void rejectsIncorrectTransformListType() throws Exception {
        expectBadRequest("{\"text\":\"tekst\",\"transforms\":\"upper\"}");
    }

    @Test
    void rejectsNonStringTransform() throws Exception {
        expectBadRequest("{\"text\":\"tekst\",\"transforms\":[1]}");
    }

    private void expectBadRequest(@NonNull String requestBody) throws Exception {
        mockMvc.perform(post("/transform")
                        .contentType(JSON_UTF8)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(JSON_UTF8))
                .andExpect(jsonPath("$.error").isNotEmpty());
    }
}
