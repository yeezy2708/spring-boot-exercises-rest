package com.amigoscode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.concurrent.TimeUnit;

@SpringBootApplication
@EnableScheduling
@EnableAsync
public class SpringAndSpringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                SpringAndSpringBootApplication.class,
                args
        );
    }
    @Scheduled(fixedRate= 5,
            timeUnit = TimeUnit.SECONDS
    )
    @Async()

    public void sendEmails() throws InterruptedException {
        System.out.println("Start Sending emails");
        Thread.sleep(5000);
        System.out.println("end Sending emails");
    }

    @Scheduled(
            cron = "*/5 * * * * *"
    )
    @Async()
    public void generateSalesReport() throws InterruptedException {
        System.out.println("start Generating Sales Report");
        Thread.sleep(5000);
        System.out.println("end Generating Sales Report");    }

}
