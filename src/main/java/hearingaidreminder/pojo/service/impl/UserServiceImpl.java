package hearingaidreminder.pojo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import hearingaidreminder.pojo.domain.User;
import hearingaidreminder.pojo.mapper.UserMapper;
import hearingaidreminder.pojo.service.UserService;

import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

/**
* @author 18256
* @description 针对表【user(用户表)】的数据库操作Service实现
* @createDate 2025-07-17 00:47:17
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{
    @Resource
    private UserMapper userMapper;

    @Override
    public String handleWxUser(String openid) {
        // 1. 检查用户是否已存在
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("openid", openid));

        // 2. 不存在则自动注册
        if (user == null) {
            user = new User();
            user.setOpenid(openid);
            user.setNickname("wx_" + UUID.randomUUID().toString().substring(0, 8));
            user.setAvatarUrl("avatar.jpg");
            user.setCreateTime(new Date());
            userMapper.insert(user);
        }

        // 3. 返回用户ID（假设数据表主键为Long类型）
        return user.getId().toString();
    }

}




