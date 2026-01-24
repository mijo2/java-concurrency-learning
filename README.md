# Java Concurrency Learning Platform

An interactive Spring Boot application for mastering Java concurrency concepts through hands-on exercises.

## 🎯 Overview

This platform provides a structured learning path for Java concurrency, combining:
- **Concept Examples**: Explanatory documentation with working code
- **Guided Exercises**: Fill-in-the-blank exercises with hints
- **Integrated Challenges**: Complex multi-concept problems

---

## 🚀 Getting Started

### Prerequisites
- Java 17+ (Java 21+ required for Virtual Threads exercises)
- Maven 3.8+

### Running the Application

```bash
cd java-concurrency-learning

# Build the project
mvn clean install -DskipTests

# Run the application
mvn spring-boot:run
```

### Access Points
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs

---

## 📚 Learning Sequence

The concepts are organized in a progressive order. **Follow this sequence for optimal learning**:

> **📂 Source Code Base Path**: `src/main/java/com/concurrency/learning/`

### Phase 1: Foundations
| # | Concept | API Endpoint | Source Folder | Description |
|---|---------|--------------|---------------|-------------|
| 01 | **Threads & Thread Lifecycle** | `/api/threads/*` | `concepts/threads/` | Basic thread creation and lifecycle states |
| 02 | **Synchronization & Monitors** | `/api/synchronization/*` | `concepts/synchronization/` | synchronized keyword, wait/notify |
| 03 | **Volatile & JMM** | `/api/volatile/*` | `concepts/volatile_jmm/` | Memory visibility and happens-before |

### Phase 2: Advanced Locking
| # | Concept | API Endpoint | Source Folder | Description |
|---|---------|--------------|---------------|-------------|
| 04 | **Locks** | `/api/locks/*` | `concepts/locks/` | ReentrantLock, ReadWriteLock, StampedLock |
| 05 | **Atomic & CAS** | `/api/atomic/*` | `concepts/atomic_cas/` | Lock-free programming with atomic operations |

### Phase 3: Concurrent Data Structures
| # | Concept | API Endpoint | Source Folder | Description |
|---|---------|--------------|---------------|-------------|
| 06 | **Concurrent Collections** | `/api/concurrent-collections/*` | `concepts/concurrent_collections/` | ConcurrentHashMap, CopyOnWriteArrayList |
| 07 | **Blocking Queues** | `/api/blocking-queues/*` | `concepts/blocking_queues/` | BlockingQueue implementations |

### Phase 4: Thread Management
| # | Concept | API Endpoint | Source Folder | Description |
|---|---------|--------------|---------------|-------------|
| 08 | **Executors & Thread Pools** | `/api/executors/*` | `concepts/executors/` | ExecutorService, thread pool patterns |
| 09 | **CompletableFuture** | `/api/completable-future/*` | `concepts/completable_future/` | Async programming pipelines |
| 10 | **Fork/Join** | `/api/fork-join/*` | `concepts/fork_join/` | Parallel divide-and-conquer |
| 11 | **Virtual Threads** | `/api/virtual-threads/*` | `concepts/virtual_threads/` | Project Loom lightweight threads |

### Phase 5: Patterns & Best Practices
| # | Concept | API Endpoint | Source Folder | Description |
|---|---------|--------------|---------------|-------------|
| 12 | **Producer/Consumer** | `/api/producer-consumer/*` | `concepts/producer_consumer/` | Classic concurrency pattern |
| 13 | **Deadlock Avoidance** | `/api/deadlock/*` | `concepts/deadlock/` | Detecting and preventing deadlocks |
| 14 | **Thread Confinement** | `/api/thread-confinement/*` | `concepts/thread_confinement/` | Immutability and thread-local storage |
| 15 | **Performance** | `/api/performance/*` | `concepts/performance/` | Contention and optimization |

### Phase 6: Integration
| # | Concept | API Endpoint | Source Folder | Description |
|---|---------|--------------|---------------|-------------|
| 16 | **Integrated Exercises** | `/api/integrated/*` | `integrated/` | Multi-concept real-world problems |

---

## 📝 How to Complete Exercises

### Step 1: Learn the Concept
First, call the concept endpoint to understand the theory:

```bash
curl http://localhost:8080/api/threads/concept
```

You can also explore the concepts interactively via **Swagger UI** at http://localhost:8080/swagger-ui.html, which displays rich documentation including:

> **Example: Threads & Thread Lifecycle**
> 
> A Thread is the smallest unit of execution within a process.
> 
> **Thread Lifecycle States:**
> - **NEW** → Thread created but not started
> - **RUNNABLE** → Thread is executing or ready to execute
> - **BLOCKED** → Waiting to acquire a monitor lock
> - **WAITING** → Waiting indefinitely for another thread
> - **TIMED_WAITING** → Waiting for a specified time
> - **TERMINATED** → Thread has completed execution
> 
> **Code Example:**
> ```java
> // Method 1: Extending Thread class
> class MyThread extends Thread {
>     @Override
>     public void run() {
>         System.out.println("Thread running: " + getName());
>     }
> }
> 
> // Method 2: Implementing Runnable (PREFERRED)
> Thread t2 = new Thread(() -> {
>     System.out.println("Runnable running");
> });
> 
> // Start threads (NOT run()!)
> MyThread t1 = new MyThread();
> t1.start();
> t2.start();
> 
> // Wait for completion
> t1.join();
> t2.join();
> ```

The API response also includes:
- Key learning points
- Working code examples
- Common pitfalls
- Best practices

### Step 2: Attempt the Exercise
Call the exercise endpoint to see the problem:

```bash
curl http://localhost:8080/api/threads/exercise1
```

Initially, you'll get a `501 NOT_IMPLEMENTED` response because the exercise needs your implementation.

### Step 3: Implement the Solution

1. **Navigate to the exercise file**:
   ```
   src/main/java/com/concurrency/learning/concepts/threads/ThreadExercise1.java
   ```

2. **Find the TODO sections** - Look for:
   ```java
   // ═══════════════════════════════════════════════════════════════════
   // YOUR IMPLEMENTATION STARTS HERE
   // ═══════════════════════════════════════════════════════════════════
   
   throw new NotImplementedException(...);
   
   // TEMPLATE CODE (uncomment and modify):
   // ... hints and template ...
   
   // ═══════════════════════════════════════════════════════════════════
   // YOUR IMPLEMENTATION ENDS HERE
   // ═══════════════════════════════════════════════════════════════════
   ```

3. **Remove the `throw new NotImplementedException()`** and implement your solution

4. **Use the hints** in the docstrings and template code comments

### Step 4: Validate Your Implementation

Run the unit tests to verify your solution:

```bash
# Run all tests
mvn test

# Run tests for a specific concept
mvn test -Dtest=ThreadExerciseTest

# Run a specific test
mvn test -Dtest=ThreadExerciseTest#testExercise1_ThreadCreation
```

---

## ✅ Unit Test Validation

### What the Tests Verify

Each exercise has unit tests that check:

1. **Keyword Usage**: Verifies you used the correct concurrency constructs
   ```java
   // Example: Tests check if "extends Thread" is in your code
   assertTrue(sourceCode.contains("extends Thread"));
   ```

2. **Functional Correctness**: Verifies the code works correctly
   ```java
   // Example: Tests verify the counter value is correct
   assertEquals(2000, counter.getCount());
   ```

3. **Thread Safety**: Tests run with multiple threads to catch race conditions

### Test Behavior

- **Unimplemented exercises are SKIPPED** - Tests detect `NotImplementedException` and skip
- **Implemented exercises are VALIDATED** - Both keyword usage and functionality are tested

### Running Tests

```bash
# Run all tests with output
mvn test -Dsurefire.useFile=false

# Run tests for specific concept
mvn test -Dtest=SynchronizationExerciseTest

# Run with verbose output
mvn test -X

# Generate test report
mvn surefire-report:report
# View report at: target/site/surefire-report.html
```

### Understanding Test Results

```
Tests run: 3, Failures: 0, Errors: 0, Skipped: 2
```

- **Skipped**: Exercises not yet implemented (NotImplementedException)
- **Failures**: Implementation doesn't meet requirements
- **Errors**: Runtime exceptions in your code

---

## 📁 Project Structure

```
java-concurrency-learning/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/com/concurrency/learning/
│   │   │   ├── ConcurrencyLearningApplication.java
│   │   │   ├── exception/
│   │   │   │   ├── NotImplementedException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── model/
│   │   │   │   ├── ConceptResponse.java
│   │   │   │   └── ExerciseResponse.java
│   │   │   ├── concepts/
│   │   │   │   ├── threads/
│   │   │   │   │   ├── ThreadConceptController.java    # API endpoints
│   │   │   │   │   ├── ThreadConceptExample.java       # Working example
│   │   │   │   │   ├── ThreadExercise1.java            # Exercise to implement
│   │   │   │   │   ├── ThreadExercise2.java
│   │   │   │   │   └── ThreadExercise3.java
│   │   │   │   ├── synchronization/
│   │   │   │   ├── volatile_jmm/
│   │   │   │   ├── locks/
│   │   │   │   ├── atomic_cas/
│   │   │   │   ├── concurrent_collections/
│   │   │   │   ├── blocking_queues/
│   │   │   │   ├── executors/
│   │   │   │   ├── completable_future/
│   │   │   │   ├── fork_join/
│   │   │   │   ├── virtual_threads/
│   │   │   │   ├── producer_consumer/
│   │   │   │   ├── deadlock/
│   │   │   │   ├── thread_confinement/
│   │   │   │   └── performance/
│   │   │   └── integrated/
│   │   │       └── IntegratedExerciseController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/concurrency/learning/
│           ├── concepts/
│           │   ├── threads/ThreadExerciseTest.java
│           │   ├── synchronization/SynchronizationExerciseTest.java
│           │   └── ... (tests for each concept)
│           └── integrated/IntegratedExerciseTest.java
```

---

## 🔧 Exercise Implementation Guide

### Example: Implementing Thread Exercise 1

**File**: `src/main/java/com/concurrency/learning/concepts/threads/ThreadExercise1.java`

**Before** (NotImplementedException):
```java
public ExerciseResponse execute() {
    throw new NotImplementedException(
        "Exercise 1 not implemented..."
    );
}
```

**After** (Your Implementation):
```java
public ExerciseResponse execute() {
    printedNumbers.clear();
    
    // Create your CounterThread that extends Thread
    CounterThread counterThread = new CounterThread();
    counterThread.start();
    
    try {
        counterThread.join();
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
    
    Map<String, Object> result = new HashMap<>();
    result.put("printedNumbers", new ArrayList<>(printedNumbers));
    result.put("threadName", counterThread.getName());
    result.put("finalState", counterThread.getState().toString());
    
    boolean success = printedNumbers.equals(Arrays.asList(1, 2, 3, 4, 5));
    
    return new ExerciseResponse(
        "Thread Exercise 1",
        "Create a thread by extending Thread class",
        "BEGINNER",
        getHints(),
        getCodeTemplate(),
        result,
        success,
        success ? "Excellent!" : "Check your implementation",
        Arrays.asList("Thread", "extends Thread", "run()", "start()")
    );
}
```

Don't forget to also implement the inner class:
```java
class CounterThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            printedNumbers.add(i);
        }
    }
}
```

---

## 🎓 Tips for Success

1. **Follow the learning sequence** - Each concept builds on previous ones
2. **Read the docstrings carefully** - They contain hints and requirements
3. **Use the template code** - Uncomment and modify the provided templates
4. **Run tests frequently** - Catch issues early
5. **Check keyword usage** - Tests verify you used the right constructs
6. **Handle exceptions** - Always handle `InterruptedException` properly
7. **Use try-finally for locks** - Always unlock in finally blocks

---

## 🐛 Troubleshooting

### Test is skipped but I implemented it
Make sure you removed the `throw new NotImplementedException()` line.

### Test fails keyword check
Ensure you're using the required concurrency construct (e.g., `synchronized`, `volatile`, `AtomicInteger`).

### Race condition in tests
Your implementation might not be thread-safe. Review the synchronization.

### OutOfMemoryError
Check for infinite loops in your thread code.

---

## 📖 Additional Resources

- [Java Concurrency in Practice](https://jcip.net/) - The definitive book
- [Java Memory Model](https://docs.oracle.com/javase/specs/jls/se21/html/jls-17.html) - JLS Chapter 17
- [Project Loom](https://openjdk.org/projects/loom/) - Virtual Threads
- [java.util.concurrent](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/package-summary.html) - API Documentation

---

## 🏆 Progress Tracking

Track your progress through the exercises:

| Concept | Exercise 1 | Exercise 2 | Exercise 3 |
|---------|------------|------------|------------|
| Threads | ⬜ | ⬜ | ⬜ |
| Synchronization | ⬜ | ⬜ | ⬜ |
| Volatile | ⬜ | ⬜ | - |
| Locks | ⬜ | ⬜ | ⬜ |
| Atomic | ⬜ | ⬜ | - |
| Concurrent Collections | ⬜ | ⬜ | - |
| Blocking Queues | ⬜ | ⬜ | - |
| Executors | ⬜ | ⬜ | ⬜ |
| CompletableFuture | ⬜ | ⬜ | ⬜ |
| Fork/Join | ⬜ | ⬜ | - |
| Virtual Threads | ⬜ | ⬜ | - |
| Producer/Consumer | ⬜ | ⬜ | - |
| Deadlock | ⬜ | ⬜ | - |
| Thread Confinement | ⬜ | ⬜ | - |
| Performance | ⬜ | ⬜ | - |
| **Integrated** | ⬜ | ⬜ | ⬜ |

Mark with ✅ as you complete each exercise!

---

Happy Learning! 🚀
