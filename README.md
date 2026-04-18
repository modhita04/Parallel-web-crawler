# Parallel Web Crawler (Java)

## Overview

This project implements a **multi-threaded web crawler in Java** capable of crawling real-world websites, extracting and analyzing word frequencies, and generating structured JSON output.

The solution emphasizes:

* Parallel processing
* Thread-safe design
* Clean architecture using design patterns
* Robust file I/O handling
* Dynamic method profiling

---

## Features

### Core Functionality

* Crawls real web pages (not just test cases)
* Respects configurable **timeout constraints**
* Tracks and avoids revisiting URLs
* Extracts and ranks most frequent words
* Generates structured JSON output

### Parallel Execution

* Uses Java concurrency frameworks (e.g., Executors / ForkJoinPool)
* Processes multiple pages concurrently
* Ensures true parallelism (not single-threaded execution)

### Thread Safety

* Uses thread-safe data structures (e.g., ConcurrentHashMap)
* Prevents duplicate URL visits across threads
* Ensures accurate URL visit counts

### 📊 Profiling (Dynamic Proxy)

* Profiles only methods annotated with `@Profiled`
* Records execution time even if exceptions occur
* Preserves:

  * Original return values
  * Exact exception behavior
* Does **not interfere with `equals()` method behavior**

---

## Build & Run Instructions

### Run Tests

```bash
mvn test
```

### Build Project

```bash
mvn package
```

### Run the Crawler

```bash
java -cp target/udacity-webcrawler-1.0.jar \
com.udacity.webcrawler.main.WebCrawlerMain \
src/main/config/sample_config.json
```

 The crawler runs on real websites without errors 

---

## Timeout Behavior

* Controlled via `timeoutSeconds` in config
* Stops scheduling new URLs after timeout is reached
* Ensures bounded execution even with large crawl depth 

---

## Configuration

The crawler reads a JSON configuration file using a proper parsing library and **try-with-resources** to prevent leaks.

### Example:

```json
{
  "startPages": ["https://example.com"],
  "maxDepth": 3,
  "timeoutSeconds": 5
}
```

---

## Output Format

Results are written as JSON using safe file handling:

```json
{
  "wordCounts": {
    "example": 20,
    "java": 15
  },
  "urlsVisited": 10
}
```

Uses try-with-resources for safe file writing 

---

## Concurrency & Synchronization

* Multiple threads fetch and process pages in parallel
* Shared structures are properly synchronized
* Each URL is:

  * Counted only once
  * Marked visited immediately (even on failure)
* Duplicate crawling is strictly prevented 

---

## Functional Programming

* Word sorting implemented using:

  * Java Streams API
  * Lambdas
  * Method references

No imperative sorting logic used.

---

## Design & Architecture

* **Dependency Injection** used for flexible configuration
* **Dynamic Proxy Pattern** for profiling
* Clean separation of concerns:

  * Crawling logic
  * Parsing
  * Result writing
* Extensible and modular design

---

## Project Structure

```
src/
 ├── main/
 │   ├── java/
 │   ├── config/
 │   └── resources/
 ├── test/
```

---

## Advanced Enhancements (Optional)

* robots.txt compliance
* Request throttling per domain
* Memory optimization for word counts
* Profiling data management

---

## Key Highlights

* ✔ Fully passes all unit tests
* ✔ Works on real-world websites
* ✔ Implements true parallel crawling
* ✔ Ensures thread-safe execution
* ✔ Produces structured JSON output
* ✔ Uses modern Java best practices

---

## Tech Stack

* Java
* Maven
* JSON Processing Libraries
* Java Concurrency (Executors / ForkJoinPool)

---

## Conclusion

This project demonstrates a **scalable, production-ready approach to web crawling**, combining concurrency, clean design, and robust error handling to meet all functional and architectural requirements.

---
