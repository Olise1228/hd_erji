package hearingaidreminder.pojo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hearingaidreminder.pojo.domain.Device;
import hearingaidreminder.pojo.service.DeviceService;
import hearingaidreminder.pojo.mapper.DeviceMapper;
import org.springframework.stereotype.Service;

/**
* @author 18256
* @description 针对表【device(设备表)】的数据库操作Service实现
* @createDate 2025-07-17 00:47:17
*/
@Service
public class DeviceServiceImpl extends ServiceImpl<DeviceMapper, Device>
    implements DeviceService{

}




