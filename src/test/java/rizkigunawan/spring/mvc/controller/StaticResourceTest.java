package rizkigunawan.spring.mvc.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class StaticResourceTest {
    
    @Autowired
    private MockMvc mockMvc;

    @Test
    void getStaticResource() throws Exception {
        // Sengaja tidak membuat controller dengan path khsusu index.html,
        // agar terlihat bahwa jika tidak ada controller dengan path yang cocok,
        // maka spring akan otomatis mencari file static dengan path tersebut di folder
        // resources/static/.....
        mockMvc.perform(
            get("/index.html")
        ).andExpectAll(
            status().isOk(),
            content().string(Matchers.containsString("Hello Static"))
        );
    }

}
