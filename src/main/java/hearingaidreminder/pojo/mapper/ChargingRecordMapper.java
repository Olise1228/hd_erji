package hearingaidreminder.pojo.mapper;

import org.apache.ibatis.annotations.Mapper;
import hearingaidreminder.pojo.domain.ChargingRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 18256
* @description 针对表【charging_record(充电记录表)】的数据库操作Mapper
* @createDate 2025-07-17 00:47:17
* @Entity pojo.domain.ChargingRecord
*/
@Mapper
public interface ChargingRecordMapper extends BaseMapper<ChargingRecord> {

}




