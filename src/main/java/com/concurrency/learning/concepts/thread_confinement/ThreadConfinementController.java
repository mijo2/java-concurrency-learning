package com.concurrency.learning.concepts.thread_confinement;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/thread-confinement")
@Tag(name = "14. Thread Confinement", description = "Learn about thread safety without synchronization")
public class ThreadConfinementController {

    @Autowired
    private ThreadConfinementConceptExample conceptExample;

    @Autowired
    private ThreadConfinementExercise1 exercise1;

    @Autowired
    private ThreadConfinementExercise2 exercise2;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Thread Confinement & Immutability",
               description = """
                   ## Thread Confinement & Immutability
                   
                   Avoid synchronization by ensuring data is only accessed by one thread or is immutable.
                   
                   ### Strategies
                   - **Stack Confinement** - Local variables (always safe)
                   - **ThreadLocal** - Thread-specific storage
                   - **Immutable Objects** - Cannot be modified after creation
                   
                   ### Code Example
                   ```java
                   // ThreadLocal - each thread gets its own copy
                   private static final ThreadLocal<SimpleDateFormat> dateFormat = 
                       ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd"));
                   
                   // Usage - no synchronization needed!
                   String formatted = dateFormat.get().format(new Date());
                   
                   // Clean up when done (important for thread pools!)
                   dateFormat.remove();
                   
                   // InheritableThreadLocal - child threads inherit value
                   private static final InheritableThreadLocal<User> currentUser = 
                       new InheritableThreadLocal<>();
                   currentUser.set(user);
                   
                   // Immutable class pattern
                   public final class ImmutablePerson {
                       private final String name;
                       private final int age;
                       private final List<String> hobbies;
                       
                       public ImmutablePerson(String name, int age, List<String> hobbies) {
                           this.name = name;
                           this.age = age;
                           // Defensive copy!
                           this.hobbies = List.copyOf(hobbies);
                       }
                       
                       public String getName() { return name; }
                       public int getAge() { return age; }
                       public List<String> getHobbies() { 
                           return hobbies;  // Already unmodifiable
                       }
                       
                       // Return new object for "modifications"
                       public ImmutablePerson withAge(int newAge) {
                           return new ImmutablePerson(name, newAge, hobbies);
                       }
                   }
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: ThreadLocal Usage",
               description = "Use ThreadLocal for thread-safe date formatting")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: Immutable Objects",
               description = "Create an immutable class")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }
}
