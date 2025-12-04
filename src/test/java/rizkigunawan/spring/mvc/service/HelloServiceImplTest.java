package rizkigunawan.spring.mvc.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class HelloServiceImplTest {

    @Autowired
    private HelloService helloService;

    @Test
    void helloGuest() {
        assertEquals("Hello null", helloService.hello(null));
        assertEquals("Hello Rizki", helloService.hello("Rizki"));
    }

}
