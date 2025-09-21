package hearingaidreminder.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import hearingaidreminder.pojo.DTO.UpdateDevice;
import hearingaidreminder.pojo.domain.Device;
import hearingaidreminder.pojo.domain.ReminderLog;
import hearingaidreminder.pojo.domain.ReminderSetting;
import hearingaidreminder.pojo.service.DeviceService;
import hearingaidreminder.pojo.service.ReminderLogService;
import hearingaidreminder.pojo.service.ReminderSettingService;
import hearingaidreminder.util.Results;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Locale;

@RequestMapping("/api/device")
@RestController
@Tag(name = "设备充电记录")
public class DeviceController {
    @Resource
    private DeviceService deviceService;
    @Resource
    private ReminderLogService reminderLogService;

    @Resource
    private ReminderSettingService reminderSettingService;
    /**
     * 获取设备充电记录
     * @return
     */
    @GetMapping("get")
    @Operation(summary = "获取设备充电记录")
    public Results getDevice(@RequestParam("id") Integer id) {
        List<ReminderLog> list = reminderLogService.list(new LambdaQueryWrapper<ReminderLog>()
                .eq(ReminderLog::getDeviceId, id)
        );
        list.forEach(reminderLog -> {
            Device device = deviceService.getById(reminderLog.getDeviceId());
            reminderLog.setDeviceName(device.getDeviceName());
        });
        return Results.ok(list);
    }
    /**
     * 修改设备
     * @param
     * @return
     */
    @Operation(summary = "修改设备")
    @PostMapping("update")
    public Results updateDevice(@RequestBody UpdateDevice updateDevice) {
        System.out.println(updateDevice);
        //根据设备id获取设备
        Device device1 = deviceService.getOne(new LambdaQueryWrapper<Device>()
                .eq(Device::getDeviceId, updateDevice.getDeviceId())
        );

        device1.setDeviceName(updateDevice.getDeviceName());
        device1.setDeviceModel(updateDevice.getDeviceModel());

        boolean b = deviceService.updateById(device1);
        return Results.ok(b);
    }



    @Operation(summary = "删除设备")
    @DeleteMapping("delete")
    public Results deleteDevice(@RequestParam("id") Integer id) {
        boolean b = deviceService.removeById(id);
        return Results.ok(b);
    }
    @Operation(summary = "添加设备充电记录")
    @PostMapping("addChargeRecord")
    public Results addChargeRecord(@RequestParam("deviceId") Integer deviceId) {
        Device device = deviceService.getById(deviceId);
        if (device == null) {
            return Results.fail("设备不存在");
        }
        //更新电量，模拟的电量
        device.setBatteryLevel(100);
        //更新设备设置下次提醒时间

        ReminderSetting reminderSetting = reminderSettingService.getOne(new LambdaQueryWrapper<ReminderSetting>()
                .eq(ReminderSetting::getDeviceId, deviceId)
        );
//获取目前的充电周期
        Integer dataCycle = reminderSetting.getCycleDays();
        //更新下次提醒时间，获取当前时间
        LocalDateTime date = LocalDateTime.now();
        //获取当前时间加一个周期
        LocalDateTime dates = date.plusDays(dataCycle);
        //更新最后充电时间
        device.setLastChargeTime(date);
        device.setNextReminderTime(dates);

        deviceService.updateById(device);



        reminderSetting.setDailyTime(dates);
        ReminderLog reminderLog = new ReminderLog();
        reminderSettingService.updateById(reminderSetting);



        //添加设备充电记录
        reminderLog.setCreateTime(new Date());
        reminderLog.setDeviceId(deviceId);
        reminderLog.setScheduledTime(new Date());
        reminderLog.setActualTime(new Date());
        reminderLog.setStatus(3);

        reminderLogService.save(reminderLog);

        return Results.ok(null);
    }
    @Operation(summary = "添加设备")
    @PostMapping("add")
    public Results addDevice(@RequestBody Device device) {
        System.out.println("设备"+device);
        //初始化设备数据
        Device device1 = new Device();
        device1.setUserId(Integer.valueOf(StpUtil.getLoginIdAsString()));
        device1.setDeviceName(device.getDeviceName());
        device1.setDeviceModel(device.getDeviceModel());
        device1.setBatteryLevel(100);
        device1.setCreateTime(device.getCreateTime());
        device1.setDataCycle(7);
        //下次提醒时间加个半小时
        LocalDateTime date = LocalDateTime.now();
        date = date.plusHours(2);



        device1.setNextReminderTime(date);
        device1.setLastChargeTime(date);
        device1.setCreateTime(new Date());
        deviceService.save(device1);
        System.out.println(device1);


        ReminderSetting reminderSetting = new ReminderSetting();
        reminderSetting.setDeviceId(device1.getDeviceId());
        reminderSetting.setCycleDays(7);
        reminderSetting.setDailyTime(date);
        reminderSetting.setDelayMinutes(10);
        reminderSetting.setCreateTime(device1.getCreateTime());
        reminderSetting.setUpdateTime(device1.getCreateTime());

        //给默认数据
        reminderSettingService.save(reminderSetting);

        System.out.println(reminderSetting);

        return Results.ok(null);
    }
}
