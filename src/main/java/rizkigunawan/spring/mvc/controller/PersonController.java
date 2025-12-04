package rizkigunawan.spring.mvc.controller;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
// import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import rizkigunawan.spring.mvc.model.CreatePersonRequest;

@Controller
public class PersonController {
    
    @PostMapping(path = "/persons", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    // Jika exception MethodArgumentNotValidException ingin ditangkap di method controller,
    // maka masukkan BindingResult di parameter method controller tersebut.
    // public ResponseEntity<String> createPerson(
    //     @ModelAttribute @Valid CreatePersonRequest createPersonRequest,
    //     BindingResult bindingResult
    // ) {
    public ResponseEntity<String> createPerson(@ModelAttribute @Valid CreatePersonRequest createPersonRequest) {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(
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
            );
    }

}
