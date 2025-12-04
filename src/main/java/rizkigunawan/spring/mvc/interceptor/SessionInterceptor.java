package rizkigunawan.spring.mvc.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import rizkigunawan.spring.mvc.model.User;

// Class ini harus diregistrasikan ke class yang implements WebMvcConfigurer.
@Component
public class SessionInterceptor implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        HttpSession session = request.getSession(true);
        User user = (User) session.getAttribute("user");

        // User tidak ada di session -> belum login.
        if (user == null) {
            response.sendError(
                HttpServletResponse.SC_UNAUTHORIZED, 
                "User not authenticated, please login first."
            );
            return false;
        }

        return true;
    }

}
