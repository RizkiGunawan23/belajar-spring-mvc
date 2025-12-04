package rizkigunawan.spring.mvc;

import java.util.List;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import lombok.AllArgsConstructor;
import rizkigunawan.spring.mvc.interceptor.SessionInterceptor;
import rizkigunawan.spring.mvc.resolver.PartnerArgumentResolver;

// Class untuk meregistrasikan semua interceptor dan argument resolvers.
@Configuration
@AllArgsConstructor
public class MyWebConfig implements WebMvcConfigurer {
    
    private SessionInterceptor sessionInterceptor;

    private PartnerArgumentResolver partnerArgumentResolver;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // "*" artinya bebas diisi apapun asalkan tidak ada "/" lagi.
        // "**" artinya bebas diisi apapun bahkan diisi path tambahan juga.
        // Bisa dilihat di Ant Path Matcher.
        registry.addInterceptor(sessionInterceptor).addPathPatterns("/user/*");
    }

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        resolvers.add(partnerArgumentResolver);
    }

}
