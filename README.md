# RestClient & WebClient Exercise

This exercise demonstrates how to use **Spring RestClient** and **Spring WebClient** to consume an external REST API using **Spring HTTP Interfaces** (`HttpServiceProxyFactory`). It focuses on understanding **blocking vs non-blocking communication**, clean layering, and when to use each approach.

---

## 🎯 Goals of This Exercise

By completing this exercise, you will:

* Understand the difference between **RestClient** and **WebClient**
* Learn **blocking vs non-blocking** HTTP calls
* Use **Spring HTTP Interfaces** instead of manual REST calls
* Consume an **external API (JSONPlaceholder)**
* Apply proper **Controller → Service → Client** architecture
* Know when **NOT** to use Spring Data JPA

---

## 🧠 Key Concepts Covered

* RestClient (blocking HTTP client)
* WebClient (non-blocking HTTP client)
* HttpServiceProxyFactory
* External API integration
* Clean separation of concerns
* Why HTTP clients do not replace repositories or JPA

---

## 🏗 Project Structure

```
com.yahyacodes
 ├── controller
 │    └── PostController
 ├── service
 │    └── PostService
 ├── jsonplaceholder
 │    ├── JsonPlaceHolderClient
 │    └── JSONPlaceHolderConfig
 └── post
      └── Post
```

---

## 🌍 External API Used

This project uses **JSONPlaceholder**, a free fake REST API for testing and learning:

* Base URL: `https://jsonplaceholder.typicode.com`
* Resource: `/posts`

No authentication or database setup is required.

---

## 🔌 RestClient (Blocking)

### Characteristics

* Synchronous
* Thread waits for the response
* Simple and readable
* Best for Spring MVC applications

### Configuration Example

```java
RestClient restClient = RestClient.create("https://jsonplaceholder.typicode.com");
```

### When to Use

* CRUD-style APIs
* Small to medium traffic
* Traditional Spring Boot apps

---

## ⚡ WebClient (Non-Blocking)

### Characteristics

* Asynchronous and non-blocking
* Built for reactive systems
* Better resource utilization under heavy load

### Configuration Example

```java
WebClient webClient = WebClient.builder()
    .baseUrl("https://jsonplaceholder.typicode.com")
    .build();
```

### When to Use

* High-concurrency systems
* Streaming APIs
* Spring WebFlux applications

---

## 🔄 Blocking vs Non-Blocking (Why It Matters)

### Blocking Call

```java
Post post = client.getPostById(1);
```

* Thread waits until response is returned
* Easy to reason about
* Less scalable

### Non-Blocking Call (Conceptual)

```java
Mono<Post> postMono = webClient.get()
    .uri("/posts/1")
    .retrieve()
    .bodyToMono(Post.class);
```

* Thread is released immediately
* Better scalability
* More complex mental model

---

## 🧩 HTTP Interface (Core of the Exercise)

```java
public interface JsonPlaceHolderClient {

    @GetExchange("/posts")
    List<Post> getAllPosts();

    @GetExchange("/posts/{id}")
    Post getPostById(@PathVariable Integer id);

    @PostExchange("/posts")
    void createPost(@RequestBody Post post);

    @PutExchange("/posts/{id}")
    void updatePost(@PathVariable Integer id, @RequestBody Post post);

    @DeleteExchange("/posts/{id}")
    void deletePost(@PathVariable Integer id);
}
```

This interface is automatically implemented by Spring using `HttpServiceProxyFactory`.

---

## 🧪 What This Exercise Is NOT

* ❌ Not a database-backed application
* ❌ Not a replacement for Spring Data JPA
* ❌ Not meant for persistence

HTTP clients are for **communication**, not **storage**.

---

## 🧱 Recommended Architecture

```
Controller
   ↓
Service (business logic)
   ↓
HTTP Client (RestClient / WebClient)
   ↓
External API
```

This keeps your code:

* Testable
* Replaceable
* Maintainable

---

## 🚀 Possible Follow-Up Projects

Here are some project ideas you can build using the same concepts:

### 1️⃣ API Aggregator Service

* Call multiple external APIs
* Combine responses into one DTO
* Example: Users + Posts + Comments

---

### 2️⃣ External API Caching Layer

* Cache JSONPlaceholder responses using Redis or Caffeine
* Reduce external HTTP calls
* Add cache invalidation

---

### 3️⃣ JPA + External API Hybrid

* Store some data locally using JPA
* Fetch additional data from an external API
* Merge results in the service layer

---

### 4️⃣ Reactive WebFlux Application

* Rewrite the project using WebFlux
* Return `Mono` and `Flux`
* Compare performance with blocking version

---

### 5️⃣ OpenFeign vs HTTP Interfaces Comparison

* Implement the same client using OpenFeign
* Compare readability and configuration

---

## ✅ Key Takeaways

* Use **RestClient** for blocking, simple apps
* Use **WebClient** for reactive, high-scale systems
* HTTP Interfaces provide **clean, type-safe HTTP clients**
* External APIs do **not** replace repositories or JPA
* Always keep a clear separation of responsibilities

---

Happy coding 🚀
