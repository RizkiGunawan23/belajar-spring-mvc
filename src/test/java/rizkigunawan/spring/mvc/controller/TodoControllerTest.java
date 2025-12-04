package rizkigunawan.spring.mvc.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class TodoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void addTodo() throws Exception {
        mockMvc.perform(
            post("/todos")
                .param("todo", "Belajar Java MVC")
        ).andExpectAll(
            status().isCreated()
        ).andExpect(result -> {
            String response = result.getResponse().getContentAsString();
            Assertions.assertTrue(response.contains("Belajar Java MVC"));
        });
    }

    @Test
    void getTodos() throws Exception {
        mockMvc.perform(
            post("/todos")
                .param("todo", "Belajar Java MVC")
        ).andExpectAll(
            status().isCreated()
        ).andDo(_ -> {
            mockMvc.perform(
                post("/todos")
                    .param("todo", "Belajar Java Clean Code")
            ).andExpectAll(
                status().isCreated()
            ).andDo(_ -> {
                mockMvc.perform(
                    get("/todos")
                ).andExpectAll(
                    status().isOk()
                ).andExpect(result -> {
                    String response = result.getResponse().getContentAsString();
                    Assertions.assertTrue(response.contains("Belajar Java MVC"));
                    Assertions.assertTrue(response.contains("Belajar Java Clean Code"));
                });
            });
        });
    }

}
