package rizkigunawan.spring.mvc.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class FormController {

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    @PostMapping(
        path = "/form/person",
        consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE
    )
    @ResponseBody
    public String createPerson(
        @RequestParam(name = "name") String name,
        @RequestParam(name = "birthDate") LocalDate birthDate,
        @RequestParam(name = "address") String address
    ) {
        return "Success create person with name: " + name + 
            ", birth date: " + dateFormatter.format(birthDate) + 
            ", address: " + address;
    }
    
    @PostMapping(
        path = "/form/hello", 
        consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
        produces = MediaType.TEXT_HTML_VALUE
    )
    @ResponseBody
    public String hello(@RequestParam(name = "name") String name) {
        return """
                <html>
                    <body>
                        <h1>Hello $name</h1>
                    </body>
                </html>
                """.replace("$name", name);
    }
    
}
