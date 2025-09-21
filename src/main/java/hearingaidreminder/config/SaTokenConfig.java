package hearingaidreminder.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SaTokenConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册Sa-Token的注解拦截器
        registry.addInterceptor(new SaInterceptor())
                .addPathPatterns("/api/**")  // 拦截所有API接口
                .excludePathPatterns(        // 排除不需要Token的路径
                        "/api/auth/login",
                        "/api/auth/wx-login",
                        "/swagger-ui/**"
                );
    }
}
