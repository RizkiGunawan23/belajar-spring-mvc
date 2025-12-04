package rizkigunawan.spring.mvc.controller;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import rizkigunawan.spring.mvc.model.HelloRequest;
import rizkigunawan.spring.mvc.model.HelloResponse;

@Controller
@AllArgsConstructor
public class BodyController {
    
    private ObjectMapper objectMapper;

    @PostMapping(
        path = "/body/hello",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    @ResponseBody
    public String body(@RequestBody String requestBody) throws JsonMappingException, JsonProcessingException {
        HelloRequest helloRequest = objectMapper.readValue(requestBody, HelloRequest.class);

        HelloResponse helloResponse = new HelloResponse("Hello" + helloRequest.name());

        return objectMapper.writeValueAsString(helloResponse);
    }

}
