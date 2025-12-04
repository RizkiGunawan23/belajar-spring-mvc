package rizkigunawan.spring.mvc.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import rizkigunawan.spring.mvc.model.User;

@Controller
public class AuthController {
    
    @PostMapping(
        path = "/auth/login",
        consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE
    )
    public ResponseEntity<String> login(
        @RequestParam(name = "username") String username,
        @RequestParam(name = "password") String password,
        HttpServletRequest httpServletRequest,
        HttpServletResponse httpServletResponse
    ) {
        if (!username.equals("rizki") || !password.equals("123")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }

        // Jika ingin set session dari user.
        HttpSession session = httpServletRequest.getSession(true);
        session.setAttribute("user", new User(username));

        Cookie cookie = new Cookie("token", "token123");
        cookie.setPath("/");
        httpServletResponse.addCookie(cookie);

        return ResponseEntity.ok("Successfully login");
    }

    @GetMapping("/auth/user")
    public ResponseEntity<String> getUser(@CookieValue(name = "token") String token) {
        return ResponseEntity.ok("Cookie: " + token);
    }

}
