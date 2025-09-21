package hearingaidreminder.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class editchongdianVo {
    private Integer settingId;

    /**
     * 关联设备ID
     */
    private Integer deviceId;

    /**
     * 充电周期(天)
     */
    private Integer cycleDays;

    /**
     * 每日提醒时间
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dailyTime;

    /**
     * 默认延迟时间(分钟)
     */
    private Integer delayMinutes;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    private LocalDateTime LastChargeTime;
    private LocalDateTime NextReminderTime;
}
