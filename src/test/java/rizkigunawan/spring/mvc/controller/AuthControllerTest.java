package rizkigunawan.spring.mvc.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import jakarta.servlet.http.Cookie;

@SpringBootTest
@AutoConfigureMockMvc
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void loginSuccess() throws Exception {
        mockMvc.perform(    
            post("/auth/login")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .param("username", "rizki")
                .param("password", "123")
        ).andExpectAll(
            cookie().value("token", "token123"),
            status().isOk(),
            content().string(Matchers.containsString("Successfully login"))
        );
    }

    @Test
    void loginFail() throws Exception {
        mockMvc.perform(    
            post("/auth/login")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .param("username", "rizki_test")
                .param("password", "123")
        ).andExpectAll(
            status().isUnauthorized(),
            content().string(Matchers.containsString("Invalid username or password"))
        );

        mockMvc.perform(    
            post("/auth/login")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .param("username", "rizki")
                .param("password", "123_test")
        ).andExpectAll(
            status().isUnauthorized(),
            content().string(Matchers.containsString("Invalid username or password"))
        );

        mockMvc.perform(    
            post("/auth/login")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .param("username", "rizki_test")
                .param("password", "123_test")
        ).andExpectAll(
            status().isUnauthorized(),
            content().string(Matchers.containsString("Invalid username or password"))
        );
    }

    @Test
    void getUser() throws Exception {
        mockMvc.perform(
            get("/auth/user")
                .cookie(new Cookie("token", "token123"))
        ).andExpectAll(
            status().isOk(),
            content().string(Matchers.containsString("Cookie: " + "token123"))
        );
    }

}
