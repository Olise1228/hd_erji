package hearingaidreminder.util;

import hearingaidreminder.pojo.domain.Device;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import hearingaidreminder.pojo.service.DeviceService;

import java.util.List;

/**
 * 定时任务
 * 模拟设备电量衰减
 */
@Component
public class BatteryDecayScheduler {

    @Autowired
    private DeviceService deviceService;

    // 每10分钟运行一次
    @Scheduled(fixedRate = 600000)
    public void decayBattery() {
        //获取所有设备
        List<Device> devices = deviceService.list();
        devices.forEach(device -> {
            //获取设备电量
            Integer batteryLevel = device.getBatteryLevel();

            //判断电量是否小于0
            if (batteryLevel > 0) {
                device.setBatteryLevel(batteryLevel - 1);
            }
            System.out.println("设备ID：" + device.getDeviceId() + "电量：" + batteryLevel);
            //更新设备信息
            deviceService.updateById(device);
        });
    }
}