package hearingaidreminder.pojo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;
import lombok.Data;

/**
 * 设备表
 * @TableName device
 */
@TableName(value ="device")
@Data
public class Device {
    /**
     * 设备ID
     */
    @TableId(type = IdType.AUTO)
    private Integer deviceId;

    /**
     * 所属用户ID
     */
    @TableField(value = "user_id")
    private Integer userId;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备型号
     */
    private String deviceModel;

    /**
     * 当前电量(0-100)
     */
    private Integer batteryLevel;

    /**
     * 最后充电时间
     */
    private LocalDateTime lastChargeTime;

    /**
     * 下次提醒时间
     */
    private LocalDateTime nextReminderTime;
    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 充电周期
     */
    private Integer dataCycle;
    // 防止电量超范围
    public void setBattery(Integer battery) {
        this.batteryLevel = Math.min(100, Math.max(0, battery));
    }
}