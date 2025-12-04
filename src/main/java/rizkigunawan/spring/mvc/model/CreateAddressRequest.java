package rizkigunawan.spring.mvc.model;

import lombok.Builder;

@Builder
public record CreateAddressRequest (

    String street,

    String city,

    String country,

    String postalCode
    
) {}
