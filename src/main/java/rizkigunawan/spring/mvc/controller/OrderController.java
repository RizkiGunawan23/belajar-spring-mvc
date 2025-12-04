package rizkigunawan.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class OrderController {

    @GetMapping("/orders/{orderId}/products/{productId}")
    @ResponseBody
    public String order(
        @PathVariable(name = "orderId") String orderId,
        @PathVariable(name = "productId") String productId
    ) {
        return "Order: " + orderId + ", Product: " + productId;
    }

}
