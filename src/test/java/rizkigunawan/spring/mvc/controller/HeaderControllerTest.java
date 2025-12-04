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
public class HeaderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void headerSuccess() throws Exception {
        mockMvc.perform(
            get("/header/token")
                .header("X-TOKEN", "123456")
        ).andExpectAll(
            content().string(Matchers.containsString("Approved"))
        );
    }

    @Test
    void headerEmptyFail() throws Exception {
        mockMvc.perform(
            get("/header/token")
                .header("X-TOKEN", "")
        ).andExpectAll(
            content().string(Matchers.containsString("Declined"))
        );
    }
    
    @Test
    void headerNotFoundFail() throws Exception {
        mockMvc.perform(
            get("/header/token")
        ).andExpectAll(
            status().isBadRequest()
        );
    }

}
