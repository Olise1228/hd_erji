package hearingaidreminder.pojo.mapper;

import org.apache.ibatis.annotations.Mapper;
import hearingaidreminder.pojo.domain.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 18256
* @description 针对表【user(用户表)】的数据库操作Mapper
* @createDate 2025-07-17 00:47:17
* @Entity pojo.domain.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {

}




