# Spring Boot Monitoring with Actuator, Prometheus, and Grafana

This project demonstrates how to add production-ready monitoring to a Spring Boot application using Spring Boot Actuator, Prometheus, and Grafana. It exposes application health information and metrics in a format that Prometheus can scrape and Grafana can visualize. This setup is commonly used in modern backend systems, microservices, and cloud-native environments.

Spring Boot Actuator provides built-in endpoints that expose operational information about the application such as health status, metrics, and environment details. Prometheus is used to scrape and store time-series metrics, while Grafana is used to visualize those metrics through dashboards. The application name is configured so metrics can be easily identified when multiple services are monitored.

The following configuration enables Actuator endpoints and exposes health and Prometheus metrics over HTTP.

```properties
spring.application.name=spring-and-spring-boot

management.endpoint.health.show-details=always
management.endpoints.web.exposure.include=prometheus,health
management.endpoint.prometheus.enabled=true
```

Spring Boot Actuator is configured to expose health and Prometheus metrics, with the application name used as a label to identify the service in monitoring systems. Health details are always visible, and the Prometheus endpoint is enabled and exposed over HTTP. Once the application is running, Actuator endpoints are available under /actuator, with /actuator/health showing the application’s status and /actuator/prometheus exposing metrics in a Prometheus-compatible format.

The Prometheus endpoint provides JVM, CPU, HTTP request, garbage collection, and optional custom metrics, which Prometheus periodically scrapes. Grafana connects to Prometheus as a data source to visualize these metrics through dashboards, enabling insight into performance, errors, latency, and resource usage. This monitoring setup is well suited for production systems, microservices, and Kubernetes environments, supporting observability, early issue detection, and informed scaling decisions.