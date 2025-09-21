package hearingaidreminder.pojo.DTO;

import lombok.Data;

@Data
public class UpdateDevice {
    private Integer deviceId;
    private String deviceName;
    private String deviceModel;
}
