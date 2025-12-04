package rizkigunawan.spring.mvc.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.io.IOException;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class UploadControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void uploadFileSuccess() throws IOException, Exception {
        String name = "Rizki Gunawan";

        mockMvc.perform(
            multipart("/upload/profile")
                .file(new MockMultipartFile(
                    "profilePicture", 
                    "Spring Boot Logo.png", 
                    MediaType.IMAGE_PNG_VALUE, 
                    getClass().getResourceAsStream("/image/Spring Boot Logo.png")
                ))
            .param("name", name)
            .contentType(MediaType.MULTIPART_FORM_DATA_VALUE)
        ).andExpectAll(
            status().isOk(),
            content().string(Matchers.containsString("Success save profile " + name + " with " + "Spring Boot Logo.png"))
        );
    }

}
