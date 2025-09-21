package hearingaidreminder.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
@Configuration
public class WeChatConfig {

    // 微信小程序 AppID（在微信公众平台申请）
    @Value("${wx.miniapp.appid}")
    private String appId;

    // 微信小程序 AppSecret（在微信公众平台申请）
    @Value("${wx.miniapp.secret}")
    private String appSecret;

    // 微信登录凭证校验接口 URL
    public static final String LOGIN_URL = "https://api.weixin.qq.com/sns/jscode2session";

    public String getAppId() {
        return appId;
    }

    public String getAppSecret() {
        return appSecret;
    }
}
