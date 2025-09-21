package hearingaidreminder.pojo.service;

import hearingaidreminder.pojo.domain.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 18256
* @description 针对表【user(用户表)】的数据库操作Service
* @createDate 2025-07-17 00:47:17
*/
public interface UserService extends IService<User> {
   String handleWxUser(String openid);
}
