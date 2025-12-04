package rizkigunawan.spring.mvc.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class FormControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void formCreatePerson() throws Exception {
        String name = "Rizki";
        String birthDate = "23-09-2004";
        String address = "Jalan Mekar Jaya";

        mockMvc.perform(
            post("/form/person")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .param("name", name)
                .param("birthDate", birthDate)
                .param("address", address)
        ).andExpectAll(
            status().isOk(),
            content().string(Matchers.containsString("Success create person with name: " + name + 
            ", birth date: " + birthDate + 
            ", address: " + address))
        );
    }

    @Test
    void formHello() throws Exception {
        mockMvc.perform(
            post("/form/hello")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .param("name", "Rizki")
        ).andExpectAll(
            status().isOk(),
            header().string(
                HttpHeaders.CONTENT_TYPE, 
                Matchers.containsString(MediaType.TEXT_HTML_VALUE)
            ),
            content().string(Matchers.containsString("Hello Rizki"))
        );
    }

}
