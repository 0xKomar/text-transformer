package pl.put.poznan.transformer.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import pl.put.poznan.transformer.app.TextTransformerApplication;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = TextTransformerApplication.class)
@AutoConfigureMockMvc
class TextTransformerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void postTransformsTextAndReturnsUtf8Json() throws Exception {
        mockMvc.perform(post("/transform")
                        .contentType(MediaType.parseMediaType("application/json"))
                        .accept(MediaType.parseMediaType("application/json"))
                        .content("{\"text\":\"Wpłać 100 złotych\",\"transforms\":[\"numbersToWords\",\"lower\"]}"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.parseMediaType("application/json;charset=UTF-8")))
                .andExpect(content().json("{\"result\":\"wpłać sto złotych\"}"));
    }
}
