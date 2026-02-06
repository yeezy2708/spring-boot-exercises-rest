# Spring Boot Logging with Logback (Console + File + JSON)

This project demonstrates how to configure logging in Spring Boot using SLF4J and Logback. It shows how to log messages at different levels such as INFO, DEBUG, WARN, and ERROR, how to output logs to the console, how to persist logs to a file, and how to produce JSON-formatted logs suitable for centralized logging systems like ELK, Splunk, Datadog, or Graylog. The project is built using Java and Spring Boot with SLF4J as the logging facade and Logback as the logging implementation.

The project structure is simple and consists of a Spring Boot application class located under src/main/java/com/amigoscode/SpringAndSpringBootApplication.java and two configuration files under src/main/resources: application.properties and logback.xml.

Spring Boot uses SLF4J to decouple logging code from the logging framework. Logback is used to define how and where logs are written. The following example shows how a logger is created and used inside a Spring Boot application.

```java
package com.amigoscode;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class SpringAndSpringBootApplication {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(SpringAndSpringBootApplication.class);

    public static void main(String[] args) {

        SpringApplication.run(
                SpringAndSpringBootApplication.class,
                args
        );

        System.out.println("Hello");

        LOGGER.info("Hello World");
        LOGGER.debug("I am a debug message");
        LOGGER.warn("I am a warn message");
        LOGGER.error("I am a error message");
    }
}
```
### When to Use JSON Logs JSON logging is useful when:
Sending logs to ELK Stack Using Splunk, Datadog, or Graylog Running microservices or Kubernetes Output Summary 
✔ Logs to console 
✔ Logs to file (app.log)
✔ Supports JSON logs
✔ Configurable log levels Next Improvements 
(Optional) Rolling file appender
Separate error log file 
Environment-specific logging 
Async logging
