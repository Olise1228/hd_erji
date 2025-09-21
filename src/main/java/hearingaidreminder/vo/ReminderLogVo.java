package hearingaidreminder.vo;

import lombok.Data;

@Data
public class ReminderLogVo {
    //设备数量
    private Integer deviceCount;
    //提醒数量
    private Integer reminderCount;
    //完成率
    private Double completionRate;
}
