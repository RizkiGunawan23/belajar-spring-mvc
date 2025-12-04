package rizkigunawan.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import rizkigunawan.spring.mvc.model.Partner;


@Controller
public class PartnerController {
    
    @GetMapping("/partner/current")
    @ResponseBody
    public String getPartner(Partner partner) {
        return partner.id() + ": " + partner.name();
    }
    
}
