# Scheduling and Async in Spring Boot

This project demonstrates how to use **Spring Boot scheduling (`@Scheduled`)** together with **asynchronous execution (`@Async`)** to run background tasks concurrently.

It shows how scheduled jobs can run **in parallel** without blocking each other by combining Spring’s scheduling and async support.

---

## 🚀 What This Project Demonstrates

* How to enable scheduling in Spring Boot
* How to enable asynchronous method execution
* Difference between **fixed-rate scheduling** and **cron scheduling**
* How `@Async` allows scheduled tasks to run concurrently
* Basic timing behavior of scheduled background jobs

---

## 🧩 Technologies Used

* Java
* Spring Boot
* Spring Scheduling
* Spring Async

---

## 🛠 Key Annotations Explained

### `@SpringBootApplication`

Bootstraps the Spring Boot application and enables component scanning and auto-configuration.

---

### `@EnableScheduling`

Enables Spring’s scheduled task execution capability.

Without this annotation, methods annotated with `@Scheduled` **will not run**.

---

### `@EnableAsync`

Enables asynchronous method execution.

Without this annotation, methods annotated with `@Async` will execute **synchronously**.

---

### `@Scheduled`

Used to run a method automatically based on a schedule.

Supported styles in this project:

* `fixedRate`
* `cron`

---

### `@Async`

Runs the annotated method in a **separate thread** so it does not block the main thread or other scheduled tasks.

---

## 📌 Scheduled Tasks in This Project

### 1️⃣ Send Emails Task

```java
@Scheduled(fixedRate = 5, timeUnit = TimeUnit.SECONDS)
@Async
public void sendEmails() throws InterruptedException {
    System.out.println("Start Sending emails");
    Thread.sleep(5000);
    System.out.println("end Sending emails");
}
```

#### Behavior

* Runs every **5 seconds** (measured from start time)
* Simulates a long-running task using `Thread.sleep(5000)`
* Executes asynchronously so it does not block other tasks

---

### 2️⃣ Generate Sales Report Task

```java
@Scheduled(cron = "*/5 * * * * *")
@Async
public void generateSalesReport() throws InterruptedException {
    System.out.println("start Generating Sales Report");
    Thread.sleep(5000);
    System.out.println("end Generating Sales Report");
}
```

#### Behavior

* Runs **every 5 seconds** using a cron expression
* Executes asynchronously
* Can run in parallel with the email task

---

## 🔄 Why Combine `@Scheduled` and `@Async`?

Without `@Async`:

* Scheduled tasks run on a single thread
* Long-running tasks block other scheduled jobs

With `@Async`:

* Each scheduled task runs in its own thread
* Multiple scheduled jobs can execute **at the same time**
* Better responsiveness and scalability

---

## 🧠 Execution Flow

```
Application starts
   ↓
Spring initializes scheduler and async executors
   ↓
Scheduled trigger fires
   ↓
@Async sends task to a background thread
   ↓
Method executes concurrently
```

---

## ⚠️ Important Notes

* `@Async` methods must be `public`
* Self-invocation does not trigger async behavior
* Exceptions in `@Async` methods do not propagate to callers
* For production systems, a **custom Executor** should be configured

---

## ▶️ How to Run

1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Run the `SpringAndSpringBootApplication` class
4. Observe the console logs

You will see both scheduled tasks executing concurrently.

---

## 📚 Learning Outcomes

After completing this exercise, you should understand:

* How Spring scheduling works
* How async execution changes scheduling behavior
* When to use fixed-rate vs cron scheduling
* How to prevent scheduled tasks from blocking each other

---

## 🔮 Possible Improvements

* Configure a custom `ThreadPoolTaskExecutor`
* Add logging instead of `System.out.println`
* Handle async exceptions properly
* Add metrics to monitor task execution time

---

Happy learning 🚀
