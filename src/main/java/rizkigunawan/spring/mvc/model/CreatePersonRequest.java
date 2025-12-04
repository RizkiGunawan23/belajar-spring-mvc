package rizkigunawan.spring.mvc.model;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record CreatePersonRequest (

    @NotBlank(message = "First name is required")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "Name must not contain number")
    @Size(message = "First name must at least 3 character", min = 3)
    String firstName,

    String middleName,

    String lastName,

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email pattern")
    String email,

    @Pattern(regexp = "^(?:\\+62|62|0)8[1-9][0-9]{8,10}$", message = "Invalid phone number pattern")
    String phoneNumber,

    CreateAddressRequest address,
    
    List<String> hobbies,

    List<CreateSocialMediaRequest> socialMedias
    
) {}
