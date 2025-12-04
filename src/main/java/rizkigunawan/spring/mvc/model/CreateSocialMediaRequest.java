package rizkigunawan.spring.mvc.model;

import lombok.Builder;

@Builder
public record CreateSocialMediaRequest (

    String name, 
    
    String location
    
) {}
