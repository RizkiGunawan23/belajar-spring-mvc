package rizkigunawan.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class UploadController {
    
    @PostMapping("/upload/profile")
    @ResponseBody
    public String upload(
        @RequestParam(name = "name") String name,
        @RequestParam(name = "profilePicture") MultipartFile profilePicture
    ) {
        return "Success save profile " + name + " with " + profilePicture.getOriginalFilename();
    }
    

}
