package com.jm.report;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.jm.**", "org.jeecgframework.**", "org.jeecg.**"})
public class JmReportApplication {

    public static void main(String[] args) {
        SpringApplication.run(JmReportApplication.class, args);
    }

}
