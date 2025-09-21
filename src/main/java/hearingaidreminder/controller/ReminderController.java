package hearingaidreminder.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import hearingaidreminder.pojo.domain.Device;
import hearingaidreminder.pojo.domain.ReminderLog;
import hearingaidreminder.pojo.domain.ReminderSetting;
import hearingaidreminder.pojo.service.DeviceService;
import hearingaidreminder.pojo.service.ReminderLogService;
import hearingaidreminder.pojo.service.ReminderSettingService;
import hearingaidreminder.util.AuthUtils;
import hearingaidreminder.util.Results;
import hearingaidreminder.vo.ReminderLogVo;
import hearingaidreminder.vo.editchongdianVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api/reminder")
@Tag(name = "提醒相关接口")
public class ReminderController {
    @Resource
    private ReminderLogService reminderLogService;
    @Resource
    private DeviceService deviceService;
    @Resource
    private ReminderSettingService reminderSettingService;


    @GetMapping("get")
    @Operation(summary = "获取提醒次数，完成率等信息")
    public Results getReminder(){
        //获取用户id
        Integer userId = Integer.valueOf(AuthUtils.getCurrentUserId());
        System.out.println("userId:"+userId);
        //获取用户设备的数量
        List<Device> list1 = deviceService.list(new LambdaQueryWrapper<Device>()
                .eq(Device::getUserId, userId)
        );
        Integer count = list1.size();
        //提醒次数
        Integer reminderCount = 0;
        //完成次数
        Integer completeCount = 0;
        for (Device device : list1) {
            //获取提醒数据列表
            List<ReminderLog> list = reminderLogService.list(
                    new LambdaQueryWrapper<ReminderLog>()
                            .eq(ReminderLog::getDeviceId, device.getDeviceId())
            );
            for (ReminderLog reminderLog : list) {
                if (reminderLog.getStatus()==3) {
                    completeCount++;
                }
            }

            int size = list.size();
            reminderCount+=size;
        }

        //新建提醒数据对象
        ReminderLogVo vo = new ReminderLogVo();
        //计算完成率）
        Double completionRate = completeCount * 1.0 / reminderCount;
        vo.setReminderCount(reminderCount);
        vo.setCompletionRate(completionRate);
        vo.setDeviceCount(count);

        return Results.ok( vo);
    }
    //获取提醒数据
    @GetMapping("/getReminderData")
    @Operation(summary = "根据设备获取提醒数据")
    public Results getReminderData(@RequestParam("id") Integer id) {
        //获取用户id
        Integer userId = Integer.valueOf(StpUtil.getLoginIdAsString());

        //根据设备查询提醒数据
        ReminderSetting reminderSetting = reminderSettingService.getOne(new LambdaQueryWrapper<ReminderSetting>()
                .eq(ReminderSetting::getDeviceId, id)
        );
        //查询设备
        Device device = deviceService.getOne(new LambdaQueryWrapper<Device>()
                .eq(Device::getDeviceId, id)
        );
        LocalDateTime lastChargeTime = device.getLastChargeTime();
        LocalDateTime nextReminderTime = device.getNextReminderTime();

        editchongdianVo  vo = new editchongdianVo();
        vo.setSettingId(reminderSetting.getSettingId());
        vo.setDeviceId(reminderSetting.getDeviceId());
        vo.setCycleDays(reminderSetting.getCycleDays());
        vo.setDailyTime(reminderSetting.getDailyTime());
        vo.setDelayMinutes(reminderSetting.getDelayMinutes());
        vo.setCreateTime(reminderSetting.getCreateTime());
        vo.setUpdateTime(reminderSetting.getUpdateTime());
        vo.setLastChargeTime(lastChargeTime);
        vo.setNextReminderTime(nextReminderTime);
        return Results.ok(vo);
    }


    /**
     * 设置提醒周期
     */
    @PostMapping("/setReminderCycle")
    @Operation(summary = "设置提醒周期")
    public Results setReminderCycle(@RequestBody ReminderSetting reminderSetting) {
        //获取用户id
        String userId = AuthUtils.getCurrentUserId();
        reminderSettingService.updateById(reminderSetting);
        System.out.println(reminderSetting);
        return Results.ok("设置成功");
    }


}
