package rizkigunawan.spring.mvc.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.hamcrest.Matchers;

@SpringBootTest
@AutoConfigureMockMvc
public class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void helloGuest() throws Exception {
        mockMvc.perform(
            get("/hello")
        ).andExpectAll(
            status().isOk(),
            content().string(Matchers.containsString("Hello Guest"))
        );
    }

    @Test
    void helloName() throws Exception {
        mockMvc.perform(
            get("/hello").queryParam("name", "Rizki")
        ).andExpectAll(
            status().isOk(),
            content().string(Matchers.containsString("Hello Rizki"))
        );
    }

    @Test
    void helloTemplates() throws Exception {
        mockMvc.perform(
            get("/web/hello")
                .param("name", "Rizki")
        ).andExpectAll(
            status().isOk(),
            content().string(Matchers.containsString("Belajar View")),
            content().string(Matchers.containsString("Hello Rizki"))
        );
    }

}
