package exam;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class ExamApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(ExamApplication.class);
        // 关闭启动Logo
        app.setBannerMode(Banner.Mode.OFF);
        app.run(args);
    }

}
