package hearingaidreminder.pojo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 充电记录表
 * @TableName charging_record
 */
@TableName(value ="charging_record")
@Data
public class ChargingRecord {
    /**
     * 记录ID
     */
    @TableId(type = IdType.AUTO)
    private Integer recordId;

    /**
     * 关联设备ID
     */
    private Integer deviceId;

    /**
     * 充电时间
     */
    private Date chargeTime;

    /**
     * 充电状态
     */
    private Object status;

    /**
     * 创建时间
     */
    private Date createTime;
}