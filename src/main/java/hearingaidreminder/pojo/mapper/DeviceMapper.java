package hearingaidreminder.pojo.mapper;

import org.apache.ibatis.annotations.Mapper;
import hearingaidreminder.pojo.domain.Device;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 18256
* @description 针对表【device(设备表)】的数据库操作Mapper
* @createDate 2025-07-17 00:47:17
* @Entity pojo.domain.Device
*/
@Mapper
public interface DeviceMapper extends BaseMapper<Device> {

}




