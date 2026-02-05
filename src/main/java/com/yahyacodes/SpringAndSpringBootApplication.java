package com.yahyacodes;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class SpringAndSpringBootApplication {

    @Value("${app.stripe.api-key}")
    private String stripeApiKey;
    @Value("${app.stripe.url}")
    private String stripeUrl;
    @Value("${spring.application.name}")
    private String appName;



    public static void main(String[] args) {
        SpringApplication.run(
                SpringAndSpringBootApplication.class,
                args
        );
    }
    @Bean
    CommandLineRunner commandLineRunner(Environment environment, StripeConfig stripeConfig) {
        System.out.println("stripeApiKey: " + stripeApiKey);
        System.out.println(environment.getProperty("app.stripe.url"));
        System.out.println(stripeConfig);

        return args -> {};
    }

}
