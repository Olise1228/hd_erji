package hearingaidreminder.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import hearingaidreminder.pojo.domain.WeChatOpenInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeChatService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private WeChatConfig weChatConfig;

    /**
     * 根据 code 获取微信用户的 openid 和 unionid
     */
    public WeChatOpenInfo getWeChatUserInfo(String code) {
        String url = String.format("%s?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code",
                WeChatConfig.LOGIN_URL,
                weChatConfig.getAppId(),
                weChatConfig.getAppSecret(),
                code);

        ResponseEntity<String> responseEntity = restTemplate.getForEntity(url, String.class);
        String responseBody = responseEntity.getBody();

        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(responseBody, WeChatOpenInfo.class);
        } catch (Exception e) {
            throw new RuntimeException("解析微信返回数据失败", e);
        }
    }
}
