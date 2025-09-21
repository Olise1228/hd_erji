package hearingaidreminder.pojo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 提醒记录表
 * @TableName reminder_log
 */
@TableName(value ="reminder_log")
@Data
public class ReminderLog {
    /**
     * 日志ID
     */
    @TableId(type = IdType.AUTO)
    private Integer logId;

    /**
     * 关联设备ID
     */
    private Integer deviceId;

    /**
     * 预定提醒时间
     */
    private Date scheduledTime;

    /**
     * 实际处理时间
     */
    private Date actualTime;

    /**
     * 处理状态
     */
    private Integer status;

    /**
     * 创建时间
     */
    private Date createTime;

//    设备名
    @TableField(exist = false)
    private String deviceName;
}