package rizkigunawan.spring.mvc.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import rizkigunawan.spring.mvc.model.User;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getUser() throws Exception {
        mockMvc.perform(
            get("/user/current")
                .sessionAttr("user", new User("Rizki"))
        ).andExpectAll(
            status().isOk(),
            content().string(Matchers.containsString("Hello Rizki"))
        );
    }

    @Test
    void getUserInvalid() throws Exception {
        mockMvc.perform(
            get("/user/current")
        ).andExpectAll(
            status().isUnauthorized()
        );
    }

}
