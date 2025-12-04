package rizkigunawan.spring.mvc.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;
import java.util.stream.Collectors;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import rizkigunawan.spring.mvc.model.CreateAddressRequest;
import rizkigunawan.spring.mvc.model.CreatePersonRequest;
import rizkigunawan.spring.mvc.model.CreateSocialMediaRequest;

@SpringBootTest
@AutoConfigureMockMvc
public class PersonControllerTest {

    @Autowired
    private MockMvc mockMvc;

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

        mockMvc.perform(
            post("/persons")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .param("firstName", createPersonRequest.firstName())  
                .param("middleName", createPersonRequest.middleName())  
                .param("lastName", createPersonRequest.lastName())  
                .param("email", createPersonRequest.email())  
                .param("phoneNumber", createPersonRequest.phoneNumber())
                .param("address.street", createPersonRequest.address().street())
                .param("address.city", createPersonRequest.address().city())
                .param("address.country", createPersonRequest.address().country())
                .param("address.postalCode", createPersonRequest.address().postalCode())
                .param("hobbies[0]", createPersonRequest.hobbies().get(0))
                .param("hobbies[1]", createPersonRequest.hobbies().get(1))
                .param("socialMedias[0].name", createPersonRequest.socialMedias().get(0).name())
                .param("socialMedias[0].location", createPersonRequest.socialMedias().get(0).location())
                .param("socialMedias[1].name", createPersonRequest.socialMedias().get(1).name())
                .param("socialMedias[1].location", createPersonRequest.socialMedias().get(1).location())
                .param("socialMedias[2].name", createPersonRequest.socialMedias().get(2).name())
                .param("socialMedias[2].location", createPersonRequest.socialMedias().get(2).location())
        ).andExpectAll(
            status().isCreated(),
            content().string(Matchers.containsString(
                new StringBuilder()
                    .append("Successfully created person with:")
                    .append("firstName: ").append(createPersonRequest.firstName())
                    .append("| middleName: ").append(createPersonRequest.middleName())
                    .append("| lastName: ").append(createPersonRequest.lastName())
                    .append("| email: ").append(createPersonRequest.email())
                    .append("| phoneNumber: ").append(createPersonRequest.phoneNumber())
                    .append("| address: ")
                    .append("| street: ").append(createPersonRequest.address().street())
                    .append("| city: ").append(createPersonRequest.address().city())
                    .append("| country: ").append(createPersonRequest.address().country())
                    .append("| postalCode: ").append(createPersonRequest.address().postalCode())
                    .append("| hobbies:").append(createPersonRequest.hobbies()
                        .stream()
                        .map((hobby) -> ", " + hobby)
                        .collect(Collectors.joining())
                    )
                    .append("| socialMedia:").append(createPersonRequest.socialMedias()
                        .stream()
                        .map((socialMedia) -> {
                            return " name: " + socialMedia.name()
                                + ", location: " + socialMedia.location();
                        })
                        .collect(Collectors.joining())
                    )
                    .toString()
            ))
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

        mockMvc.perform(
            post("/persons")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .param("middleName", createPersonRequest.middleName())  
                .param("lastName", createPersonRequest.lastName())  
                .param("email", createPersonRequest.email())  
                .param("phoneNumber", createPersonRequest.phoneNumber())
                .param("address.street", createPersonRequest.address().street())
                .param("address.city", createPersonRequest.address().city())
                .param("address.country", createPersonRequest.address().country())
                .param("address.postalCode", createPersonRequest.address().postalCode())
                .param("hobbies[0]", createPersonRequest.hobbies().get(0))
                .param("hobbies[1]", createPersonRequest.hobbies().get(1))
                .param("socialMedias[0].name", createPersonRequest.socialMedias().get(0).name())
                .param("socialMedias[0].location", createPersonRequest.socialMedias().get(0).location())
                .param("socialMedias[1].name", createPersonRequest.socialMedias().get(1).name())
                .param("socialMedias[1].location", createPersonRequest.socialMedias().get(1).location())
                .param("socialMedias[2].name", createPersonRequest.socialMedias().get(2).name())
                .param("socialMedias[2].location", createPersonRequest.socialMedias().get(2).location())
        ).andExpectAll(
            status().isBadRequest()
        );
    }

}
