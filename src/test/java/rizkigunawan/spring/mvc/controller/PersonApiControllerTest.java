package rizkigunawan.spring.mvc.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;
import rizkigunawan.spring.mvc.model.CreateAddressRequest;
import rizkigunawan.spring.mvc.model.CreatePersonRequest;
import rizkigunawan.spring.mvc.model.CreateSocialMediaRequest;

@SpringBootTest
@AutoConfigureMockMvc
@Slf4j
public class PersonApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createPersonSuccess() throws Exception {
        CreatePersonRequest createPersonRequest = CreatePersonRequest.builder()
                .firstName("Rizki")
                .middleName("Silent")
                .lastName("Gunawan")
                .email("rizkisilentgunawan@mail.com")
                .phoneNumber("081234567890")
                .address(
                    CreateAddressRequest.builder()
                        .street("Jalan Merka Jaya")
                        .city("Kota Bandung")
                        .country("Indonesia")
                        .postalCode("12345")
                        .build()
                        )
                .hobbies(List.of(
                    "Gaming", "Watching Movies"
                ))
                .socialMedias(List.of(
                    CreateSocialMediaRequest.builder()
                        .name("Name 1")
                        .location("Location 1")
                        .build(),
                    CreateSocialMediaRequest.builder()
                        .name("Name 2")
                        .location("Location 2")
                        .build(),
                    CreateSocialMediaRequest.builder()
                        .name("Name 3")
                        .location("Location 3")
                        .build()
                ))
                .build();

        String requestString = objectMapper.writeValueAsString(createPersonRequest);

        mockMvc.perform(
            post("/api/persons")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .content(requestString)
        ).andExpectAll(
            status().isOk(),
            content().json(requestString)
        );
    }

    @Test
    void createPersonNoFirstNameValidationError() throws Exception {
        CreatePersonRequest createPersonRequest = CreatePersonRequest.builder()
                .middleName("Silent")
                .lastName("Gunawan")
                .email("rizkisilentgunawan@mail.com")
                .phoneNumber("081234567890")
                .address(
                    CreateAddressRequest.builder()
                        .street("Jalan Merka Jaya")
                        .city("Kota Bandung")
                        .country("Indonesia")
                        .postalCode("12345")
                        .build()
                        )
                .hobbies(List.of(
                    "Gaming", "Watching Movies"
                ))
                .socialMedias(List.of(
                    CreateSocialMediaRequest.builder()
                        .name("Name 1")
                        .location("Location 1")
                        .build(),
                    CreateSocialMediaRequest.builder()
                        .name("Name 2")
                        .location("Location 2")
                        .build(),
                    CreateSocialMediaRequest.builder()
                        .name("Name 3")
                        .location("Location 3")
                        .build()
                ))
                .build();

        String requestString = objectMapper.writeValueAsString(createPersonRequest);

        mockMvc.perform(
            post("/api/persons")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .content(requestString)
        ).andExpectAll(
            status().isBadRequest()
        );
    }

    @Test
    void createPersonNoEmailValidationError() throws Exception {
        CreatePersonRequest createPersonRequest = CreatePersonRequest.builder()
                .firstName("Rizki")
                .middleName("Silent")
                .lastName("Gunawan")
                .phoneNumber("081234567890")
                .address(
                    CreateAddressRequest.builder()
                        .street("Jalan Merka Jaya")
                        .city("Kota Bandung")
                        .country("Indonesia")
                        .postalCode("12345")
                        .build()
                        )
                .hobbies(List.of(
                    "Gaming", "Watching Movies"
                ))
                .socialMedias(List.of(
                    CreateSocialMediaRequest.builder()
                        .name("Name 1")
                        .location("Location 1")
                        .build(),
                    CreateSocialMediaRequest.builder()
                        .name("Name 2")
                        .location("Location 2")
                        .build(),
                    CreateSocialMediaRequest.builder()
                        .name("Name 3")
                        .location("Location 3")
                        .build()
                ))
                .build();

        String requestString = objectMapper.writeValueAsString(createPersonRequest);

        mockMvc.perform(
            post("/api/persons")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .content(requestString)
        ).andExpectAll(
            status().isBadRequest()
        );
    }

    @Test
    void createPersonNoFirstNameAndEmailValidationError() throws Exception {
        CreatePersonRequest createPersonRequest = CreatePersonRequest.builder()
                .middleName("Silent")
                .lastName("Gunawan")
                .phoneNumber("081234567890")
                .address(
                    CreateAddressRequest.builder()
                        .street("Jalan Merka Jaya")
                        .city("Kota Bandung")
                        .country("Indonesia")
                        .postalCode("12345")
                        .build()
                        )
                .hobbies(List.of(
                    "Gaming", "Watching Movies"
                ))
                .socialMedias(List.of(
                    CreateSocialMediaRequest.builder()
                        .name("Name 1")
                        .location("Location 1")
                        .build(),
                    CreateSocialMediaRequest.builder()
                        .name("Name 2")
                        .location("Location 2")
                        .build(),
                    CreateSocialMediaRequest.builder()
                        .name("Name 3")
                        .location("Location 3")
                        .build()
                ))
                .build();

        String requestString = objectMapper.writeValueAsString(createPersonRequest);

        mockMvc.perform(
            post("/api/persons")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .content(requestString)
        ).andExpectAll(
            status().isBadRequest()
        );
    }

}
