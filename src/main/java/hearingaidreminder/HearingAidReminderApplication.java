package hearingaidreminder;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@MapperScan("hearingaidreminder.pojo.mapper")
@EnableScheduling // 添加此注解
public class HearingAidReminderApplication {
    public static void main(String[] args) {
        SpringApplication.run(HearingAidReminderApplication.class, args);
    }

}
