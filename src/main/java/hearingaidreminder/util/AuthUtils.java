package hearingaidreminder.util;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.stereotype.Component;

/**
 * 权限工具类sa-token
 */
@Component
public class AuthUtils {

    /**
     * 用户登录
     * @param userId 用户ID
     * @return Token信息
     */
    public SaTokenInfo login(String userId) {
        // 1. 会话登录（会自动生成Token）
        StpUtil.login(userId);
        
        // 2. 返回前端需要的Token信息
        return StpUtil.getTokenInfo();
    }

    /**
     * 获取当前用户ID
     */
    public static String getCurrentUserId() {
        return String.valueOf(StpUtil.getLoginId());
    }

    /**
     * 注销当前用户
     */
    public static void logout() {
        StpUtil.logout();
    }
}
