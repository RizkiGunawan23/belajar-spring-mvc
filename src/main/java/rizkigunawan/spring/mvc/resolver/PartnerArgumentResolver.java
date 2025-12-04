package rizkigunawan.spring.mvc.resolver;

import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import jakarta.servlet.http.HttpServletRequest;
import rizkigunawan.spring.mvc.model.Partner;

// Class ini digunakan untuk pengganti saat annotation di parameter controller kurang bisa
// handle edge case.
// Class ini otomatis dipanggil ketika ada tipe data tertentu yang berada di parameter controller.
// Dalam kasus ini adalah parameter controller dengan salah satunya bertipe Partner.
@Component
public class PartnerArgumentResolver implements HandlerMethodArgumentResolver {
    
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.getParameterType().equals(Partner.class);
    }

    @Override
    public Object resolveArgument(
        MethodParameter parameter, 
        ModelAndViewContainer mavContainer, 
        NativeWebRequest webRequest,
        WebDataBinderFactory binderFactory
    ) throws Exception {
        HttpServletRequest servletRequest = (HttpServletRequest) webRequest.getNativeRequest();
        String apiKey = servletRequest.getHeader("X-API-KEY");

        if (apiKey == null) {
            // Sebenarnya ini kurang direkomendasikan untuk throw error di argument resolver.
            throw new RuntimeException("Unauthorized Exception");
        }

        return new Partner(apiKey, "Sample Partner");
    }

}
