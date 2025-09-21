package hearingaidreminder.pojo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 提醒设置表
 * @TableName reminder_setting
 */
@TableName(value ="reminder_setting")
@Data
public class ReminderSetting {
    /**
     * 设置ID
     */
    @TableId(type = IdType.AUTO)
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
}