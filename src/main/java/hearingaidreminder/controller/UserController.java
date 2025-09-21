package hearingaidreminder.controller;

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import hearingaidreminder.config.WeChatService;
import hearingaidreminder.pojo.domain.Device;
import hearingaidreminder.pojo.domain.WeChatOpenInfo;
import hearingaidreminder.pojo.service.DeviceService;
import hearingaidreminder.util.Results;
import hearingaidreminder.vo.DeviceDataCycleVo;
import hearingaidreminder.vo.UserDeviceVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import hearingaidreminder.pojo.domain.User;
import hearingaidreminder.pojo.service.UserService;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/user")
@Tag(name = "用户")
public class UserController {

    @Value("${wx.miniapp.appid}")
    private String weChatOpenId;
    @Value("${wx.miniapp.appid}")
    private String weChatSecret;
    @Resource
    private RestTemplate restTemplate;


    @Resource
    private WxMaService wxMpService; // 由Spring自动注入
    @Resource
    private UserService userService;
    @Resource
    private DeviceService deviceService;

    @Resource
    private WeChatService weChatService;
    @PostMapping("/login")
    @Operation(summary = "微信登录")
    public Results wxLogin(@RequestParam("openid") String openid) {
            // 2. 处理用户逻辑
            String userId = userService.handleWxUser(openid);
            // 3. 登录
            StpUtil.login(userId);
            return Results.success("登录成功", StpUtil.getTokenInfo().getTokenValue());
    }
    @Operation(summary = "获取openId", description = "通过code获取微信用户的openId")
    @GetMapping("/getWeChatUserOpenId")
    public Results getWeChatUserOpenId(@RequestParam("code") String code) {
        WeChatOpenInfo weChatUserInfo = weChatService.getWeChatUserInfo(code);
        return Results.ok(weChatUserInfo);
    }
    /**
     * 修改用户信息
     * @param user
     * @return
     */
    @PostMapping("updateByUserId")
    @Operation(summary = "更新用户信息")
    public Results updateByUserId(@RequestBody User user) {
        return userService.updateById(user) ? Results.success("更新成功") : Results.fail("更新失败");
    }
    /**
     * 获取用户信息,包括设备名
     */
    @Operation(summary = "获取用户信息")
    @GetMapping("/info")
    public Results getUserInfo() {
        // 直接通过上下文获取当前登录用户ID
        Integer userId = Integer.valueOf(StpUtil.getLoginIdAsString());
        System.out.println(userId);
        User user = userService.getById(userId);
        List<Device> device = deviceService.list(new QueryWrapper<Device>().eq("user_id", userId));

        UserDeviceVo userDeviceVo = new UserDeviceVo();
        userDeviceVo.setUser(user);
        userDeviceVo.setDevice(device);
        return Results.ok(userDeviceVo);
    }
    /**
     * 用户获取我的设备
     */
    @GetMapping("/myDevice")
    @Operation(summary = "用户获取我的设备")
    public Results getMyDevice() {
        Integer userId = Integer.valueOf(StpUtil.getLoginIdAsString());
        List<Device> device = deviceService.list(new LambdaQueryWrapper<Device>()
                .eq(Device::getUserId, userId)
        );

        List<DeviceDataCycleVo> vo = new ArrayList<>();
        //根据设备的电量进行计算预计几天后充电
        device.forEach(de -> {
            DeviceDataCycleVo deviceDataCycleVo = new DeviceDataCycleVo();
            /**
             * 如果设备 每N天充一次电（例如：N=3天），那么：
             *
             * 电量消耗速度 ≈ 100% / N（例如：100%/3 ≈ 33.3%/天）
             *
             * 预计剩余天数 ≈ 当前电量 / 每日耗电百分比
             */
            //获取每日耗电量
            Integer dataCycle = 100/de.getDataCycle();
            //当前电量
            Integer batteryLevel = de.getBatteryLevel();
            //计算预计几天后充电,根据充电周期和当前电量进行计算，算出预计天数
            Integer a = batteryLevel/ dataCycle;
            deviceDataCycleVo.setDevice(de);
            deviceDataCycleVo.setDay(a);
            vo.add(deviceDataCycleVo);
        });
        return Results.ok(vo);
    }
}
