package rizkigunawan.spring.mvc.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import rizkigunawan.spring.mvc.service.HelloService;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.hamcrest.Matchers;

@SpringBootTest
@AutoConfigureMockMvc
public class HelloControllerMockTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HelloService helloService;

    @BeforeEach
    void setUp() {
        Mockito.when(helloService.hello(Mockito.anyString()))
                .thenReturn("Hello Guys");
    }

    @Test
    void helloGuest() throws Exception {
        mockMvc.perform(
            get("/hello")
        ).andExpectAll(
            status().isOk(),
            content().string(Matchers.containsString("Hello Guys"))
        );
    }

    @Test
    void helloName() throws Exception {
        mockMvc.perform(
            get("/hello").queryParam("name", "Rizki")
        ).andExpectAll(
            status().isOk(),
            content().string(Matchers.containsString("Hello Guys"))
        );
    }

    @Test
    void helloPost() throws Exception {
        mockMvc.perform(
            post("/hello").queryParam("name", "Rizki")
        ).andExpectAll(
            status().isMethodNotAllowed()
        );
    }

}
