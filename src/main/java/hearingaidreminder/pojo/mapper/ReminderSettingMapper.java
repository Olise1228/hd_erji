package hearingaidreminder.pojo.mapper;

import org.apache.ibatis.annotations.Mapper;
import hearingaidreminder.pojo.domain.ReminderSetting;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 18256
* @description 针对表【reminder_setting(提醒设置表)】的数据库操作Mapper
* @createDate 2025-07-17 00:47:17
* @Entity pojo.domain.ReminderSetting
*/
@Mapper
public interface ReminderSettingMapper extends BaseMapper<ReminderSetting> {

}




