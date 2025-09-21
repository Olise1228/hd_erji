package hearingaidreminder.vo;

import hearingaidreminder.pojo.domain.Device;
import lombok.Data;

@Data
public class DeviceDataCycleVo {
    private Device device;
    private Integer day;
}
