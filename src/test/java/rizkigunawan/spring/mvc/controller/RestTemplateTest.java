package rizkigunawan.spring.mvc.controller;

import java.net.URI;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class RestTemplateTest {

    @LocalServerPort
    private Integer port;
    
    // Pastikan ada bean yang dengan tipe RestTemplate.
    // Bisa dibuat melalui class dengan annotation @Configuration yang memiliki 
    // method dengan annotation @Bean dan return type RestTemplate.
    @Autowired
    private RestTemplate restTemplate;

    @Test
    @Order(1)
    void addTodo() {
        String url = "http://localhost:" + port + "/todos";

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        MultiValueMap<String, Object> form = new LinkedMultiValueMap<>();
        form.add("todo", "Belajar Spring MVC");

        RequestEntity<MultiValueMap<String,Object>> firstPostRequest = new RequestEntity<>(form, headers, HttpMethod.POST, URI.create(url));

        ResponseEntity<List<String>> firstResponse = restTemplate.exchange(firstPostRequest, new ParameterizedTypeReference<List<String>>() {});

        Assertions.assertEquals(HttpStatus.CREATED, firstResponse.getStatusCode());
        Assertions.assertTrue(firstResponse.getBody().contains("Belajar Spring MVC"));
        Assertions.assertEquals("Belajar Spring MVC", firstResponse.getBody().get(0));
        
        form.remove("todo");
        
        form.add("todo", "Belajar Java Clean Code");
        
        RequestEntity<MultiValueMap<String,Object>> secondPostRequest = new RequestEntity<>(form, headers, HttpMethod.POST, URI.create(url));
        
        ResponseEntity<List<String>> secondResponse = restTemplate.exchange(secondPostRequest, new ParameterizedTypeReference<List<String>>() {});

        Assertions.assertEquals(HttpStatus.CREATED, secondResponse.getStatusCode());
        Assertions.assertEquals("Belajar Spring MVC", secondResponse.getBody().get(0));
        Assertions.assertEquals("Belajar Java Clean Code", secondResponse.getBody().get(1));
    }

    @Test
    @Order(2)
    void getTodos() {
        String url = "http://localhost:" + port + "/todos";

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        RequestEntity<Object> requestEntity = new RequestEntity<>(headers, HttpMethod.GET, URI.create(url));

        ResponseEntity<List<String>> response = restTemplate.exchange(requestEntity, new ParameterizedTypeReference<List<String>>() {});

        Assertions.assertEquals("Belajar Spring MVC", response.getBody().get(0));
        Assertions.assertEquals("Belajar Java Clean Code", response.getBody().get(1));
    }

}
