package hearingaidreminder.pojo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hearingaidreminder.pojo.domain.ReminderSetting;
import hearingaidreminder.pojo.service.ReminderSettingService;
import hearingaidreminder.pojo.mapper.ReminderSettingMapper;
import org.springframework.stereotype.Service;

/**
* @author 18256
* @description 针对表【reminder_setting(提醒设置表)】的数据库操作Service实现
* @createDate 2025-07-17 00:47:17
*/
@Service
public class ReminderSettingServiceImpl extends ServiceImpl<ReminderSettingMapper, ReminderSetting>
    implements ReminderSettingService{

}




