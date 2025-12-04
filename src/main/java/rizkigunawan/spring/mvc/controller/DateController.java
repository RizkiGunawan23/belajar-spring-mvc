package rizkigunawan.spring.mvc.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DateController {

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("ddMMyyyy");

    @GetMapping("/date")
    @ResponseBody
    public String getDate(@RequestParam(name = "date") LocalDate localDate) {
        return "Date: " + dateFormatter.format(localDate);
    }

}
