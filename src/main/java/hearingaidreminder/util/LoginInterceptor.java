package hearingaidreminder.util;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.stp.StpUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.HandlerInterceptor;


/**
 * 登录状态拦截器（已废弃）
 */
public class LoginInterceptor implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 1. 检查是否登录（未登录会抛出 NotLoginException）
        try {
            StpUtil.getTokenValue();
            System.out.println("token:"+StpUtil.getTokenValue());
            StpUtil.checkLogin();
            return true;
        } catch (NotLoginException e) {
            // 2. 未登录处理
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(401);
            try {
                response.getWriter().println(
                    "{\"code\": 401, \"msg\": \"" + "未登录"+ "\"}"
                );
            } catch (Exception ignore) {}
            return false;
        }
    }

}
