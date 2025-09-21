package hearingaidreminder.vo;

import hearingaidreminder.pojo.domain.Device;
import hearingaidreminder.pojo.domain.User;
import lombok.Data;

import java.util.List;

/**
 * 用户信息
 */
@Data
public class UserDeviceVo {
    private User user;
    private List<Device> device;
}
