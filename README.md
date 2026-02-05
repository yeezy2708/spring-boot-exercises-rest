# Spring Boot Configuration, Profiles & Properties

This project demonstrates **how Spring and Spring Boot handle application configuration**, including:

* `application.properties` / `application.yml`
* Profiles (`dev`, `test`, `prod`, etc.)
* Environment variables
* Core Spring Boot properties
* Different ways of reading configuration values in code

The examples below are based on the following main application class:

```java
@SpringBootApplication
public class SpringAndSpringBootApplication {

    @Value("${app.stripe.api-key}")
    private String stripeApiKey;

    @Value("${app.stripe.url}")
    private String stripeUrl;

    @Value("${spring.application.name}")
    private String appName;

    public static void main(String[] args) {
        SpringApplication.run(SpringAndSpringBootApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(Environment environment, StripeConfig stripeConfig) {
        System.out.println("stripeApiKey: " + stripeApiKey);
        System.out.println(environment.getProperty("app.stripe.url"));
        System.out.println(stripeConfig);
        return args -> {};
    }
}
```

---

## 1. Where Configuration Comes From (Property Sources)

Spring Boot resolves configuration values from **multiple sources**, in the following order (highest priority first):

1. **Command-line arguments**

   ```bash
   java -jar app.jar --app.stripe.api-key=sk_test_123
   ```

2. **Environment variables**

   ```bash
   export APP_STRIPE_API_KEY=sk_test_123
   ```

3. **Profile-specific config files**

    * `application-dev.properties`
    * `application-test.yml`
    * `application-prod.properties`

4. **Default application config**

    * `application.properties`
    * `application.yml`

5. **Spring Boot defaults**

Spring will always pick the **highest-priority value** if the same key exists in multiple places.

---

## 2. application.properties / application.yml

### Example: `application.properties`

```properties
spring.application.name=spring-and-spring-boot

app.stripe.api-key=sk_test_default
app.stripe.url=https://api.stripe.com
```

### YAML version (`application.yml`)

```yaml
spring:
  application:
    name: spring-and-spring-boot

app:
  stripe:
    api-key: sk_test_default
    url: https://api.stripe.com
```

Both formats are equivalent — choose **one**, not both.

---

## 3. Accessing Properties in Code

### 3.1 Using `@Value`

```java
@Value("${app.stripe.api-key}")
private String stripeApiKey;
```

✅ Simple and direct
❌ Harder to test and refactor
❌ No type safety

---

### 3.2 Using `Environment`

```java
environment.getProperty("app.stripe.url");
```

✅ Dynamic access
✅ Useful for debugging
❌ Still string-based

---

### 3.3 Using `@ConfigurationProperties` (Recommended)

```java
@ConfigurationProperties(prefix = "app.stripe")
@Component
public class StripeConfig {
    private String apiKey;
    private String url;
}
```

```java
System.out.println(stripeConfig);
```

✅ Type-safe
✅ Clean
✅ Best for grouped configuration

---

## 4. Profiles (dev / test / prod)

### 4.1 Defining Profile-Specific Files

```text
application-dev.properties
application-test.properties
application-prod.properties
```

Example:

```properties
# application-dev.properties
app.stripe.api-key=sk_test_dev
```

```properties
# application-prod.properties
app.stripe.api-key=sk_live_prod
```

---

### 4.2 Activating a Profile

#### Via application.properties

```properties
spring.profiles.active=dev
```

#### Via environment variable

```bash
export SPRING_PROFILES_ACTIVE=prod
```

#### Via command line

```bash
java -jar app.jar --spring.profiles.active=test
```

---

## 5. Environment Variables Mapping

Spring Boot automatically maps environment variables to properties.

| Property Key              | Environment Variable      |
| ------------------------- | ------------------------- |
| `app.stripe.api-key`      | `APP_STRIPE_API_KEY`      |
| `spring.application.name` | `SPRING_APPLICATION_NAME` |

Rules:

* Dots (`.`) → underscores (`_`)
* Hyphens (`-`) → underscores (`_`)
* Uppercase only

---

## 6. Core Spring Boot Properties (Common Ones)

| Property                        | Description      |
| ------------------------------- | ---------------- |
| `spring.application.name`       | Application name |
| `server.port`                   | HTTP port        |
| `spring.profiles.active`        | Active profile   |
| `spring.datasource.url`         | Database URL     |
| `spring.datasource.username`    | DB username      |
| `spring.jpa.hibernate.ddl-auto` | Schema strategy  |
| `logging.level.root`            | Global log level |

Official reference:
👉 [https://docs.spring.io/spring-boot/docs/current/reference/html/application-properties.html](https://docs.spring.io/spring-boot/docs/current/reference/html/application-properties.html)

---

## 7. Debugging Configuration

Enable config debug logging:

```properties
logging.level.org.springframework.core.env=DEBUG
```

Or run with:

```bash
java -jar app.jar --debug
```

This prints **which property source provided each value**.

---

## 8. Best Practices

✅ Use `@ConfigurationProperties` for grouped config
✅ Use profiles for environment-specific values
✅ Store secrets in environment variables (never commit them)
✅ Avoid `@Value` for large applications

---

## 9. Summary

* Spring Boot supports **multiple config sources** with clear priority
* Profiles allow clean environment separation
* Environment variables are production-friendly
* `@ConfigurationProperties` is the cleanest approach

This project intentionally shows **all three ways** of accessing configuration so you understand how Spring resolves values under the hood.
