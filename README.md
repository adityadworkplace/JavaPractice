# Java Backend Development Roadmap

A concept-focused journey from Java fundamentals to independently designing, building, testing, securing, and deploying backend applications. Exercises introduce and verify Java and backend concepts; algorithmic practice is deliberately left to platforms such as LeetCode, HackerRank, or independent practice.

**Java version:** Use JDK 25.0.5.1 LTS as the learning and implementation baseline throughout this roadmap. Examples should target Java 25. Do not enable preview features unless an exercise explicitly asks you to investigate them.

## End Goal

Become proficient in Java programming and capable of independently developing real-world backend applications using Java, Spring Boot, PostgreSQL, and the surrounding ecosystem.


---


# Index

## Track 1 — Java Programming

- [Phase 1: Java Fundamentals](#phase-1-java-fundamentals)

- [Phase 2: Object-Oriented Programming](#phase-2-object-oriented-programming)

- [Phase 3: Core Java and Standard Libraries](#phase-3-core-java-and-standard-libraries)

- [Phase 4: Java Tools, Testing and Engineering Practices](#phase-4-java-tools-testing-and-engineering-practices)

## Track 2 — Backend Development

- [Phase 5: SQL, Databases and JDBC](#phase-5-sql-databases-and-jdbc)

- [Phase 6: Spring and Spring Boot](#phase-6-spring-and-spring-boot)

- [Phase 7: Persistence and Backend Security](#phase-7-persistence-and-backend-security)

- [Phase 8: Backend Engineering and Architecture](#phase-8-backend-engineering-and-architecture)

- [Phase 9: Deployment and Production Practices](#phase-9-deployment-and-production-practices)

## Track 3 — Independent Projects

- [Beginner Projects](#beginner-projects)

- [Intermediate Projects](#intermediate-projects)

- [Advanced Projects](#advanced-projects)

- [Final Capstone](#final-capstone-project)

## Progress

- [Skills Coverage Ledger](#skills-coverage-ledger)

---

# TRACK 1: JAVA PROGRAMMING

# Phase 1: Java Fundamentals

**Objective:** Understand Java's basic language constructs and how the language executes programs. Use separate problem-solving platforms for additional algorithmic practice.

The exercises introduce the language features needed to write Java programs. Do not repeat loop, pattern, or number-problem drills once the underlying concept is understood.

## Phase 1: Java Fundamentals

### Exercise 1 — Development Environment and First Programs

**Concepts to learn**
- JDK, JRE, and JVM.
- Java source code, bytecode, compilation, and execution.
- Java project structure and packages.
- Imports and class organization.
- The `main()` method and program entry point.
- Classes, objects, and instance methods.
- Console input and output using `Scanner`.
- String concatenation.

**Small implementation checks**
- [x] Install and configure the JDK.
- [x] Configure Java in VS Code.
- [x] Create a Java project.
- [x] Compile and execute a Java program using the terminal.
- [x] Create separate `Name` and `Hello` classes.
- [x] Create an object using `new` and call an instance method.
- [x] Accept a full name and display a greeting.
- [x] Create a simple program using packages and imports.

**Done when**
- [x] Java programs compile and execute successfully.
- [x] You can organize code across multiple classes.
- [x] You understand the basic compilation and execution process.

---

### Exercise 2 — Basic Programming and Input/Output

**Concepts to learn**
- Variables and constants.
- Primitive and reference data types.
- Variable declaration and initialization.
- Type casting and type conversion.
- Arithmetic operators and expressions.
- String concatenation and formatting.
- Console input using `Scanner`.
- Reading different input types.

**Small implementation checks**
- [x] Collect name, age, city, and other personal information.
- [x] Store values using appropriate data types.
- [x] Display the information in a formatted manner.
- [x] Calculate the user's age after five years.
- [x] Handle names containing spaces.

**Done when**
- [x] You can select appropriate data types for different values.
- [x] You can accept and process different types of console input.
- [x] You understand basic type conversion and arithmetic operations.

---

### Exercise 3 — Conditional Logic and Calculator

**Concepts to learn**
- Boolean expressions and comparison operators.
- Logical operators: `&&`, `||`, and `!`.
- `if`, `else if`, and `else`.
- Nested conditional statements.
- `switch` statements.
- `break` and `default` in switch.
- Switch expressions and their differences from switch statements.
- Input validation and handling invalid choices.

**Small implementation checks**
- [x] Implement addition, subtraction, multiplication, division, and modulus.
- [x] Accept decimal numbers.
- [x] Allow the user to select an operation.
- [x] Support multiple operations in one program execution.
- [x] Handle invalid operation choices.
- [x] Prevent division by zero.

**Done when**
- [x] You can select appropriate conditional structures for different situations.
- [x] All supported calculator operations work correctly.
- [x] Invalid choices and division by zero are handled safely.

---

### Exercise 4 — Loops and Number Analysis

**Concepts to learn**
- `for` loops.
- `while` loops.
- `do-while` loops.
- Nested loops.
- Loop initialization, condition, and update.
- `break` and `continue`.
- Boolean conditions inside loops.
- Modulus and integer division.
- Using methods to organize repeated logic.

**Small implementation checks**
- [x] Check whether a number is positive, negative, or zero.
- [x] Identify even and odd numbers.
- [x] Check whether a number is prime.
- [x] Check whether a number is an Armstrong number.
- [x] Check whether a number is a palindrome.
- [x] Identify perfect numbers.
- [x] Calculate the sum of digits.
- [x] Reverse a number.
- [x] Organize individual operations into reusable methods.

**Done when**
- [x] You can use loops to process numbers and repeat operations.
- [x] You can select an appropriate loop based on the requirement.
- [x] You can combine conditions and loops to solve problems.
- [x] Boundary cases such as zero, negative numbers, and single-digit numbers are handled appropriately.

---

### Exercise 5 — Loop Control and Interactive Programs

**Concepts to learn**
- Random number generation using `Math.random()` and `Random`.
- Loop termination conditions.
- Infinite loops and controlled termination.
- `break` and `continue` in interactive programs.
- Nested conditional logic.
- Input validation inside loops.
- Restarting and repeating program execution.

**Small implementation checks**
- [x] Generate a random number.
- [x] Accept guesses from the user.
- [x] Indicate whether a guess is too high or too low.
- [x] Count the number of attempts.
- [x] Support a maximum attempt limit.
- [x] Allow the user to restart the game.
- [x] Use both `while` and `do-while` loops.

**Done when**
- [x] The game behaves correctly for valid and invalid guesses.
- [x] The attempt count is accurate.
- [x] Restarting works correctly.
- [x] You understand how loop control affects program execution.

---

### Exercise 6 — Arrays and Iteration

**Concepts to learn**
- Arrays and their purpose.
- Array declaration, creation, and initialization.
- Array indexing and length.
- Accessing and modifying array elements.
- Array traversal.
- Traditional `for` loops and enhanced `for` loops.
- Using loops to search and aggregate array data.
- Nested loops for multidimensional processing.
- Basic array limitations and fixed size.

**Small implementation checks**
- [x] Generate multiplication tables.
- [x] Generate triangular, pyramid, and inverted patterns.
- [x] Generate number sequences.
- [x] Allow the user to select a pattern.
- [x] Accept a sequence of numbers and store it in an array.
- [x] Calculate sum, average, minimum, and maximum.
- [x] Count even and odd numbers.
- [x] Search for a particular value.
- [x] Process arrays using traditional and enhanced `for` loops.

**Done when**
- [x] You can declare, initialize, access, and modify arrays.
- [x] You can traverse arrays using different loop styles.
- [x] You can perform basic searching and aggregation.
- [x] You understand when to use traditional and enhanced `for` loops.
- [x] You can use nested loops to generate patterns and process multidimensional data.

---

## 4. Method Semantics and Recursion

### Exercise 7 — Understand Method Behavior

**Purpose:** Cover method features that were not required by Exercises 1–6. This is a concept lab, not an algorithm-practice set.

**Concepts to learn**
- Method signatures and overload resolution.
- Method overloading rules, including why return type alone cannot distinguish overloads.
- Variable scope and lifetime: local variables, parameters, instance fields, and static fields.
- `final` local variables and parameters.
- Java is pass-by-value, including what happens when an object reference is passed.
- Varargs and their representation as arrays.
- Static versus instance method behavior.
- Recursion: base case, recursive case, call stack, and stack overflow.

**Small implementation checks**
- [ ] Overload a method with different parameter lists and explain which overload the compiler selects.
- [ ] Demonstrate pass-by-value with a primitive and with an object reference.
- [ ] Write one small recursive method, trace its calls, and identify its base case.
- [ ] Use varargs in one method and explain how Java represents the arguments.
- [ ] Demonstrate a `final` local variable or parameter and explain what `final` does and does not prevent.

**Not required:** Reimplement factorial, Fibonacci, binary search, GCD/LCM, or a collection of number puzzles. Those are algorithm practice, not prerequisites for understanding Java methods.

---

# Phase 2: Object-Oriented Programming

**Objective:** Understand how Java models state, behavior, object collaboration, and extensible types.

### Exercise 8 — Classes, Constructors, and Encapsulation

**Concepts to learn**
- Classes, objects, fields, and instance methods.
- Constructors, constructor overloading, and constructor chaining.
- `this`, `static`, and instance members.
- Access modifiers: `private`, package-private, `protected`, and `public`.
- Encapsulation and controlled state changes.
- Object references and `null`.
- Initialization order and field defaults.

**Small implementation checks**
- [ ] Model a bank account with private state and public operations.
- [ ] Add constructors that enforce valid initial state.
- [ ] Explain which members should be static and which should belong to each object.
- [ ] Demonstrate how two references can refer to the same object.

**Done when**
- [ ] State cannot be changed through uncontrolled public field access.
- [ ] You can explain object creation, initialization, and reference behavior.

### Exercise 9 — Object Relationships and Composition

**Concepts to learn**
- Association, aggregation, and composition.
- "Has-a" versus "is-a" relationships.
- Object collaboration and responsibility boundaries.
- Enums.
- Choosing composition instead of inheritance when appropriate.

**Small implementation checks**
- [ ] Model `Book`, `Member`, and `Loan` relationships without building a full library CRUD application.
- [ ] Represent a fixed set of states or categories using an enum.
- [ ] Explain object ownership and lifecycle for each relationship.

**Done when**
- [ ] You can select and explain an appropriate relationship between domain objects.

### Exercise 10 — Inheritance, Abstraction, and Polymorphism

**Concepts to learn**
- Inheritance and method overriding.
- Abstract classes and abstract methods.
- Interfaces and multiple interface implementation.
- Runtime polymorphism and dynamic method dispatch.
- `super` and `final`.
- Upcasting and downcasting; safe type checks.
- Interface default and static methods.
- When inheritance is appropriate and when it creates unnecessary coupling.

**Small implementation checks**
- [ ] Model a small employee hierarchy with shared and specialized behavior.
- [ ] Define an interface for a capability and provide two implementations.
- [ ] Call implementations through a common parent or interface reference.
- [ ] Demonstrate overriding and explain which implementation runs at runtime.

**Done when**
- [ ] You can distinguish overloading from overriding and compile-time selection from runtime dispatch.
- [ ] You can explain the trade-offs between interfaces, abstract classes, and composition.

### Exercise 11 — Object Contracts and Immutability

**Concepts to learn**
- `Object` methods: `toString()`, `equals()`, and `hashCode()`.
- Equality versus identity.
- The `equals()`/`hashCode()` contract and why it matters for hash-based collections.
- Immutable objects and defensive copying.
- Shallow versus deep copying.
- Records and their intended use.
- `instanceof` pattern matching where supported by the selected JDK.

**Small implementation checks**
- [ ] Implement value-based equality for a domain class.
- [ ] Verify equal objects have equal hash codes.
- [ ] Create an immutable value object and protect mutable inputs/outputs.
- [ ] Convert a suitable data carrier into a record and identify what records do not automatically make deeply immutable.

**Done when**
- [ ] Equality behaves correctly in a `HashSet` or as a `HashMap` key.
- [ ] You can explain the limits of immutability and records.

---

# Phase 3: Core Java and Standard Libraries

**Objective:** Understand the standard APIs and runtime behavior commonly used in Java applications.

### Exercise 12 — Exception Handling and Resource Safety

**Concepts to learn**
- `Throwable`, `Error`, and `Exception`.
- Checked and unchecked exceptions.
- `try`, `catch`, `finally`, `throw`, and `throws`.
- Exception propagation and cause chaining.
- Custom exception types.
- Multi-catch and try-with-resources.
- Suppressed exceptions.
- Choosing where an exception should be handled or translated.

**Small implementation checks**
- [ ] Add validation and meaningful exceptions to the bank-account model.
- [ ] Create one domain-specific exception.
- [ ] Read from a file or other closeable resource using try-with-resources.
- [ ] Preserve the original cause when translating a lower-level exception.

**Done when**
- [ ] Invalid states are rejected and resources are reliably closed.
- [ ] You can distinguish exceptional conditions from normal control flow.

### Exercise 13 — Collections Framework

**Concepts to learn**
- `Iterable`, `Collection`, and the collection hierarchy.
- `List`: `ArrayList` and `LinkedList`.
- `Set`: `HashSet`, `LinkedHashSet`, and `TreeSet`.
- `Map`: `HashMap`, `LinkedHashMap`, and `TreeMap`.
- `Queue`, `Deque`, and `PriorityQueue`.
- Iterators and `ListIterator`; fail-fast behavior and `ConcurrentModificationException`.
- Immutable collections, unmodifiable views, and independent copies.
- `Comparable` and `Comparator`.
- `Collections` utility methods.
- Hashing, hash collisions, equality, and the basic internal behavior of `HashMap`.
- Ordering, uniqueness, null handling, and time/space complexity.
- Concurrent collection awareness, including `ConcurrentHashMap`.

**Small implementation checks**
- [ ] Store previously created domain objects in a `List`, `Set`, and `Map`.
- [ ] Select an implementation based on ordering, uniqueness, and lookup requirements.
- [ ] Sort objects with both natural ordering and a custom comparator.
- [ ] Use a queue, deque, and priority queue for their intended roles.
- [ ] Explain how `equals()` and `hashCode()` affect hash-based collections.
- [ ] Demonstrate the difference between an unmodifiable view and an independent immutable copy.
- [ ] Explain when modifying a collection during iteration causes `ConcurrentModificationException`.

**Done when**
- [ ] You can choose a collection based on its contract and expected operations.
- [ ] You can explain the major performance differences without implementing custom data structures.

**Not required:** Build a custom LRU cache, reimplement sorting algorithms, or solve stack/queue puzzle collections. Those are optional practice.

### Exercise 14 — Generics and Type Safety

**Concepts to learn**
- Generic classes, interfaces, and methods.
- Type parameters and type inference.
- Bounded type parameters.
- Wildcards: `?`, `? extends`, and `? super`.
- PECS (producer extends, consumer super).
- Type erasure and generic restrictions.
- Raw types and unchecked warnings.

**Small implementation checks**
- [ ] Create a generic container or pair.
- [ ] Write a generic method with a bounded type parameter.
- [ ] Accept a producer and consumer using appropriate wildcard bounds.
- [ ] Explain why parameterized types are invariant and what type erasure means.

**Done when**
- [ ] You can read and write common generic APIs without resorting to raw types or unsafe casts.

### Exercise 15 — Functional Java, Lambdas, Streams, and Optional

**Concepts to learn**
- Functional interfaces and `@FunctionalInterface`.
- Lambda expressions and method references.
- Built-in interfaces: `Predicate`, `Function`, `Consumer`, and `Supplier`.
- Captured variables and effectively final local variables.
- `Optional` and appropriate use; avoid using it indiscriminately for fields or method parameters.
- Stream creation and pipeline execution.
- Intermediate and terminal operations.
- `filter`, `map`, `flatMap`, `sorted`, `distinct`, and reduction.
- Collectors, grouping, and partitioning.
- Side effects and stream laziness.
- Parallel streams: when they may help and common pitfalls.

**Small implementation checks**
- [ ] Process an existing list of employees or transactions using a lambda.
- [ ] Filter, transform, sort, group, and aggregate data with streams.
- [ ] Use `Optional` for a possibly absent return value.
- [ ] Explain when a loop is clearer or safer than a stream.

**Done when**
- [ ] You can understand and write common stream pipelines and functional APIs.
- [ ] You understand that streams are not collections and do not execute intermediate operations eagerly.

### Exercise 16 — Modern Java Language and Standard APIs

**Concepts to learn**
- Local variable type inference with `var` and its limitations.
- Switch expressions.
- Pattern matching for `instanceof` and switch, where supported by the chosen JDK.
- Sealed classes and permitted subclasses.
- Text blocks.
- Records (apply the concept introduced in Exercise 11).
- Wrapper classes, autoboxing, and unboxing.
- `String`, `StringBuilder`, and string immutability.
- Regular expressions using `Pattern` and `Matcher`.
- Java Date and Time API: `LocalDate`, `LocalTime`, `LocalDateTime`, `Instant`, `Duration`, `Period`, `ZoneId`, and formatting/parsing.

**Small implementation checks**
- [ ] Refactor selected earlier code to use suitable modern language features.
- [ ] Build and parse a date/time value with an explicit time zone where needed.
- [ ] Use `StringBuilder` for repeated string construction.
- [ ] Use a regular expression for a clearly defined validation rule.

**Done when**
- [ ] You can recognize these features in modern Java code and choose them appropriately.
- [ ] You know the difference between a local date/time and an instant on the timeline.

### Exercise 17 — Java I/O, NIO, and Data Formats

**Concepts to learn**
- Byte streams versus character streams.
- Buffered input and output.
- `Path` and `Files` from NIO.2.
- File creation, reading, writing, copying, moving, and deletion.
- Character encodings and UTF-8.
- Resource management with try-with-resources.
- Properties files and external configuration.
- JSON serialization/deserialization using a library such as Jackson.
- The distinction between Java object serialization and language-neutral data formats.

**Small implementation checks**
- [ ] Read and write a text file using `Files`.
- [ ] Read application settings from a properties file.
- [ ] Convert a simple object to and from JSON using Jackson.
- [ ] Handle missing files, malformed input, and I/O exceptions.

**Done when**
- [ ] You can select an appropriate API for file and data-format operations.
- [ ] You understand why native Java serialization should not be used casually for untrusted data or public APIs.

### Exercise 18 — Java Concurrency Fundamentals

**Concepts to learn**
- Process versus thread; thread lifecycle.
- `Thread`, `Runnable`, and `Callable`.
- Race conditions and thread safety.
- `synchronized`, intrinsic locks, and visibility.
- `volatile` and its limitations.
- Atomic variables.
- `Lock` and `ReentrantLock`.
- `ExecutorService`, thread pools, `Future`, task cancellation, and executor shutdown.
- Thread interruption and cooperative cancellation.
- `CompletableFuture` fundamentals.
- `BlockingQueue` and concurrent collections.
- Deadlock causes and prevention.
- Java Memory Model and happens-before at a practical level.
- Virtual threads: purpose, suitable workloads, and limitations.

**Small implementation checks**
- [ ] Run independent tasks using an executor rather than manually creating a thread for every task.
- [ ] Demonstrate a race condition on shared state, then correct it using an appropriate synchronization mechanism.
- [ ] Coordinate a producer and consumer using a `BlockingQueue`.
- [ ] Use `Future` or `CompletableFuture` to obtain an asynchronous result.
- [ ] Demonstrate cooperative cancellation using thread interruption.
- [ ] Shut down an executor gracefully and explain what happens to unfinished tasks.
- [ ] Explain why `volatile` does not make compound operations such as increment atomic.

**Done when**
- [ ] You can identify shared mutable state, race conditions, and basic deadlock risks.
- [ ] You can choose between sequential execution, a thread pool, and asynchronous composition for a simple workload.

### Exercise 19 — JVM and Runtime Fundamentals

**Concepts to learn**
- Source code, compilation, bytecode, and execution.
- JVM architecture and runtime data areas.
- Stack, heap, and metaspace.
- Class loading, linking, and initialization.
- Object allocation, reachability, and garbage collection.
- JIT compilation and runtime optimization.
- Memory leaks in garbage-collected applications.
- JVM options, heap sizing, and GC logging.
- Basic profiling and runtime diagnostic tools.

**Small investigation checks**
- [ ] Inspect a compiled class with `javap`.
- [ ] Run a Java application with selected JVM options.
- [ ] Inspect memory or GC information using an available JDK diagnostic tool.
- [ ] Explain a simple example of an object remaining reachable and therefore not being collected.

**Done when**
- [ ] You can describe how Java code moves from source to runtime execution.
- [ ] You can gather basic evidence when investigating memory or runtime problems.

### Exercise 20 — Annotations and Reflection

**Concepts to learn**
- Built-in annotations.
- Compile-time annotation processing versus runtime annotation inspection.
- Custom annotations: `@Target`, `@Retention`, and annotation members.
- Runtime metadata and the Reflection API.
- Inspecting classes, fields, constructors, and methods.
- Reflective access and its restrictions.
- Why frameworks use annotations and reflection.
- The trade-offs: coupling, readability, performance, and security.

**Small implementation checks**
- [ ] Define a small custom annotation with an appropriate retention policy.
- [ ] Read its metadata from a class or method using reflection.
- [ ] Explain how compile-time annotation processors differ from runtime reflection.
- [ ] Inspect a class's constructors and methods.

**Done when**
- [ ] You understand the role annotations and reflection play in frameworks such as Spring.
- [ ] You know that building a custom dependency-injection or serialization framework is not required.

---

# Phase 4: Java Build, Debugging, and Testing

**Objective:** Understand the minimum engineering tools needed to build and maintain Java applications.

### Exercise 21 — Maven, Debugging, and Logging

**Concepts to learn**
- Maven project structure and `pom.xml`.
- Dependencies, scopes, repositories, and transitive dependencies.
- Maven lifecycle, plugins, and build profiles.
- Difference between Maven build profiles and Spring application profiles.
- Compile, test, package, and run an executable JAR.
- Debugging with breakpoints, stepping, watches, and call stacks.
- Logging levels and structured application logging.
- SLF4J and Logback.
- Configuration through properties and environment variables.

**Small implementation checks**
- [ ] Convert one existing Java project into a Maven project.
- [ ] Add and use an external dependency.
- [ ] Build and run the packaged JAR outside the IDE.
- [ ] Explain when a Maven build profile is used versus a Spring application profile.
- [ ] Debug a method using breakpoints and inspect its call stack.
- [ ] Replace diagnostic `System.out.println` statements with an appropriate logger.

**Done when**
- [ ] You can build and run a Java project independently of the IDE.
- [ ] You can debug execution and produce useful logs.

Git is already familiar and remains part of normal project work; no separate Git exercise is required. Gradle is an optional second build tool after Maven.

### Exercise 22 — Java Testing Fundamentals

**Concepts to learn**
- Unit, integration, and end-to-end testing.
- JUnit 5 tests, lifecycle, assertions, and parameterized tests.
- Test fixtures and test organization.
- Mockito: mocks, stubs, verification, and argument matchers.
- Testing exceptions and boundary conditions.
- Testing behavior rather than implementation details.
- Test coverage and its limitations.
- Test-driven development as a workflow, not a requirement to use for every change.

**Small implementation checks**
- [ ] Test domain logic and service methods with JUnit.
- [ ] Test success, failure, and boundary cases.
- [ ] Mock an external dependency with Mockito.
- [ ] Write an integration test that exercises more than one application component.

**Done when**
- [ ] You can decide whether a test should be a unit or integration test.
- [ ] You can isolate dependencies without mocking every class.

---

# TRACK 2: BACKEND DEVELOPMENT

# Phase 5: SQL, Databases, and JDBC

**Objective:** Understand relational data, database correctness, query behavior, and how Java applications communicate with databases.

### Exercise 23 — Relational Database Design and SQL

**Concepts to learn**
- Relational model: tables, rows, columns, and data types.
- Primary keys, foreign keys, unique constraints, check constraints, and nullability.
- Database constraints versus application-level validation.
- One-to-one, one-to-many, and many-to-many relationships.
- Normalization and practical denormalization trade-offs.
- `SELECT`, `INSERT`, `UPDATE`, and `DELETE`.
- Filtering, sorting, pagination, and joins.
- Offset pagination versus keyset (cursor-based) pagination.
- Aggregates, `GROUP BY`, and `HAVING`.
- Subqueries and Common Table Expressions.
- Views and database functions at a basic level.
- Transactions and ACID properties.
- Isolation levels, concurrent updates, and locking.
- Indexes, query plans, `EXPLAIN`, and `EXPLAIN ANALYZE`.
- Long-running transactions and their impact on locks and database resources.
- PostgreSQL-specific fundamentals.

**Small implementation checks**
- [ ] Design a relational schema for users and tasks, including constraints and relationships.
- [ ] Write representative queries using joins, aggregates, subqueries, and a CTE.
- [ ] Implement a multi-statement transaction and observe rollback.
- [ ] Add an index to support a query and inspect its plan.
- [ ] Compare offset and keyset pagination for an ordered dataset.
- [ ] Explain a lost-update or conflicting-update scenario and how the database can prevent it.

**Done when**
- [ ] You can design a normalized relational schema for a typical backend feature.
- [ ] You can write and understand queries that join and aggregate related data.
- [ ] You understand transaction guarantees and basic query-performance analysis.

### Exercise 24 — JDBC and Connection Management

**Concepts to learn**
- JDBC architecture and drivers.
- `Connection`, `PreparedStatement`, and `ResultSet`.
- Parameterized SQL and SQL injection prevention.
- Transaction control: commit, rollback, and auto-commit.
- Batch operations.
- Resource cleanup and try-with-resources.
- Connection pooling and HikariCP fundamentals.
- The relationship between JDBC and higher-level persistence frameworks.

**Small implementation checks**
- [ ] Connect a Java application to PostgreSQL.
- [ ] Execute parameterized queries and map result rows to Java objects.
- [ ] Perform a multi-step transaction and roll it back on failure.
- [ ] Configure or inspect a connection pool.

**Done when**
- [ ] You understand what an ORM eventually relies on and can diagnose basic JDBC/database connectivity issues.

---

# Phase 6: Spring and Spring Boot

**Objective:** Understand Spring's container and build HTTP APIs using Spring Boot.

### Exercise 25 — Spring Core and Spring Boot

**Concepts to learn**
- Inversion of Control and Dependency Injection.
- Spring beans, bean definitions, and bean lifecycle.
- `ApplicationContext`.
- Constructor injection and why it is generally preferred.
- Component scanning, `@Component`, `@Service`, and `@Repository`.
- `@Configuration` and `@Bean`.
- Bean scopes and lifecycle callbacks.
- Spring proxies and AOP fundamentals.
- Spring Boot starters and auto-configuration.
- Application properties and YAML.
- Type-safe configuration with `@ConfigurationProperties`.
- Profiles and externalized configuration.
- Logging configuration and Spring Boot Actuator.
- How annotations and reflection support framework behavior.

**Small implementation checks**
- [ ] Create a small Spring application with multiple beans and constructor injection.
- [ ] Configure one bean using `@Bean` and another using component scanning.
- [ ] Use profiles and external configuration.
- [ ] Expose and inspect application health using Actuator.

**Done when**
- [ ] You can explain how Spring creates, configures, and injects application objects.
- [ ] You can explain what Spring Boot auto-configuration contributes.

### Exercise 26 — HTTP and REST API Development

**Concepts to learn**
- HTTP request/response model, methods, headers, and status codes.
- Safe and idempotent HTTP methods.
- REST resource modelling and URI design.
- JSON request and response bodies.
- Controllers and request mapping.
- DTOs and separation from persistence entities.
- Path variables, query parameters, and request bodies.
- Request validation.
- Consistent error responses and global exception handling.
- Pagination, sorting, filtering, and search.
- Content negotiation and API versioning fundamentals.
- OpenAPI and Swagger.
- CORS and the browser security model.
- HTTPS and TLS fundamentals.

**Small implementation checks**
- [ ] Expose a small task API with create, retrieve, update, and delete operations.
- [ ] Use DTOs rather than exposing persistence entities.
- [ ] Validate requests and return suitable HTTP status codes.
- [ ] Add pagination and filtering.
- [ ] Document endpoints using OpenAPI.

**Done when**
- [ ] You can design an API contract and explain its HTTP behavior.
- [ ] Invalid requests produce predictable, documented responses.

---

# Phase 7: Persistence and Backend Security

**Objective:** Persist application data with JPA/Hibernate and secure application resources.

### Exercise 27 — JPA, Hibernate, and Database Transactions

**Concepts to learn**
- ORM purpose and trade-offs.
- JPA specification versus Hibernate implementation.
- Entity mapping and entity lifecycle states.
- Primary keys and ID generation.
- One-to-one, one-to-many, many-to-one, and many-to-many mappings.
- Owning side and inverse side of relationships.
- Persistence context and dirty checking.
- Spring Data repositories and derived queries.
- JPQL and native queries.
- Pagination and sorting.
- Lazy and eager loading.
- Cascades and orphan removal.
- Transaction boundaries and propagation fundamentals.
- Open Session in View: purpose, trade-offs, and implications for API serialization.
- Bulk update/delete queries and their interaction with the persistence context.
- Optimistic and pessimistic locking fundamentals.
- N+1 queries, fetch joins, and entity graphs.
- Database migrations with Flyway or Liquibase.
- Why entity equality and serialization require care.

**Small implementation checks**
- [ ] Connect the REST API to PostgreSQL using Spring Data JPA.
- [ ] Map at least one relationship and explain its owning side.
- [ ] Use a repository query and a transactional service method.
- [ ] Create and investigate an N+1 query, then correct it.
- [ ] Add a schema migration and verify it applies to a fresh database.
- [ ] Explain why bulk update/delete queries can leave already-managed entities stale.

**Done when**
- [ ] You understand how entity state becomes database changes.
- [ ] You can identify common mapping, transaction, and query-performance problems.

### Exercise 28 — Spring Security, Authentication, and Authorization

**Concepts to learn**
- Authentication versus authorization.
- Spring Security filter chain and `SecurityContext`.
- Password hashing and password storage.
- Session-based authentication.
- JWT structure, signing, expiry, and validation.
- Roles versus authorities.
- Request-level and method-level authorization.
- Resource ownership checks; role checks alone are not sufficient.
- CSRF and CORS: different threats and controls; CSRF protections for cookie-based authentication.
- OAuth 2.0 versus OpenID Connect: their different purposes and roles.
- Authorization Code flow at a conceptual level.
- Access tokens versus ID tokens and which audience each is intended for.
- OAuth2 Resource Server and token validation.
- Issuer, audience, signature, expiry, and claim validation.
- Login, logout, refresh, and revocation trade-offs.

**Small implementation checks**
- [ ] Configure Spring Security for authenticated and public endpoints.
- [ ] Implement one authentication approach (session or JWT) and explain the alternative.
- [ ] Add role-based and resource-ownership authorization.
- [ ] Verify that invalid, expired, and insufficiently privileged credentials are rejected.
- [ ] Configure an OAuth2/OIDC identity provider or resource-server integration in a separate test profile.
- [ ] Explain why an ID token should not be used as an API access token.

**Done when**
- [ ] You can explain the difference between login, token validation, and authorization.
- [ ] Users cannot access another user's resources merely by changing an identifier.
- [ ] You can explain when an application should use an external identity provider.

---

# Phase 8: Backend Engineering

**Objective:** Understand the design and operational concerns that arise after a basic database-backed API works.

### Exercise 29 — Backend Architecture and Maintainability

**Concepts to learn**
- Layered architecture and Controller-Service-Repository separation.
- Separation of API DTOs, domain models, and persistence entities.
- Dependency direction and dependency inversion.
- SOLID principles as design guidance.
- Clean/hexagonal architecture fundamentals.
- Domain boundaries and modular monoliths.
- Configuration and secrets management.
- Avoiding unnecessary abstractions and premature microservices.

**Small implementation checks**
- [ ] Organize the existing API into clear web, application, domain, and persistence responsibilities.
- [ ] Keep business rules out of controllers and persistence-specific code where practical.
- [ ] Document one important design decision and its trade-off.

**Done when**
- [ ] You can explain how a request moves through the application and where each responsibility belongs.
- [ ] You can justify the architecture without applying patterns mechanically.

### Exercise 30 — Caching and Performance

**Concepts to learn**
- Why and when to cache.
- Cache-aside pattern.
- TTL and eviction.
- Cache invalidation and stale data.
- Local versus distributed caches.
- Redis fundamentals and common data structures.
- Spring Cache abstraction.
- Cache consistency and cache stampede awareness.
- Measuring performance before optimizing.

**Small implementation checks**
- [ ] Identify one read-heavy operation in the API.
- [ ] Add caching and define its key and expiration policy.
- [ ] Update or invalidate the cache after a write.
- [ ] Compare behavior and database access with caching enabled and disabled.

**Done when**
- [ ] You can explain the consistency trade-offs and why cache invalidation is difficult.
- [ ] You do not add caching where it provides no meaningful benefit.

### Exercise 31 — Asynchronous Processing and Messaging

**Concepts to learn**
- Synchronous request processing versus background work.
- Spring asynchronous execution and task lifecycle.
- Message brokers and event-driven communication.
- Kafka fundamentals: topics, partitions, producers, consumers, consumer groups, offsets.
- Delivery semantics, duplicate delivery, and eventual consistency.
- Idempotent consumers and retry handling.
- Dead-letter topics/queues.
- Consumer offset management, replay, and reprocessing.
- Graceful consumer shutdown and in-flight message handling.
- Event ordering and partition keys.
- Transactional outbox pattern and why database writes plus message publication are difficult to coordinate.
- Scheduled tasks and cron expressions.

**Small implementation checks**
- [ ] Move one non-immediate operation out of the HTTP request path.
- [ ] Track task status or message-processing outcome.
- [ ] Demonstrate retry and duplicate-message handling.
- [ ] Explain how committing offsets affects message replay and reprocessing.
- [ ] Understand a Kafka producer/consumer flow; implement a small local example if the target role uses Kafka.
- [ ] Configure one scheduled task and consider duplicate execution across multiple application instances.

**Done when**
- [ ] You can explain when to use in-process background work versus a message broker.
- [ ] You understand that retries require idempotency and that message delivery is not automatically exactly-once business processing.

### Exercise 32 — API Reliability and Observability

**Concepts to learn**
- Timeouts and bounded retries.
- Exponential backoff and retry eligibility.
- Circuit breakers and bulkheads.
- Rate limiting.
- Idempotency keys for write operations.
- Health checks and readiness versus liveness.
- Graceful application shutdown and in-flight request handling.
- Connection-pool exhaustion and resource saturation.
- Structured logs and correlation/request IDs.
- Metrics: counters, gauges, and timers.
- Distributed tracing and trace context.
- Spring Boot Actuator and Micrometer.
- OpenTelemetry fundamentals.
- Profiling and finding slow endpoints or queries.
- Error handling across service boundaries.

**Small implementation checks**
- [ ] Add timeouts and bounded retries to one outbound call.
- [ ] Add an idempotency mechanism to one operation where duplicate requests would be harmful.
- [ ] Expose useful health and application metrics.
- [ ] Trace one request and correlate its logs.
- [ ] Investigate a deliberately slow endpoint using measurements rather than guessing.
- [ ] Identify symptoms of connection-pool exhaustion and explain how to investigate them.

**Done when**
- [ ] You can distinguish logs, metrics, and traces and explain when each is useful.
- [ ] You can investigate a basic production-like failure using evidence.

---

# Phase 9: Deployment and Production Operations

**Objective:** Understand how to package, configure, deploy, and operate a backend service.

### Exercise 33 — Package, Containerize, and Deploy a Backend Application

**Concepts to learn**
- Executable JAR packaging.
- Linux process, filesystem, permissions, and networking fundamentals.
- Environment variables, profiles, and secret handling.
- Application logs and process management.
- Docker images, containers, Dockerfiles, and image layers.
- Container networking and volumes.
- Docker Compose for application and database dependencies.
- CI/CD concepts and pipeline stages.
- Build, automated tests, artifacts, and deployment gates.
- GitHub Actions fundamentals.
- Cloud or server deployment, ports, reverse proxy awareness, and TLS termination.
- Configuration differences between development and production.
- Health checks and basic rollback/recovery concepts.

**Small implementation checks**
- [ ] Build and run the Spring Boot JAR outside the IDE.
- [ ] Configure the application without hardcoding secrets.
- [ ] Create a Docker image and run the application in a container.
- [ ] Run the application and PostgreSQL together using Docker Compose.
- [ ] Create a CI pipeline that builds and tests the application.
- [ ] Deploy the application to a hosting environment and verify its health endpoint.
- [ ] Diagnose one startup or database-connectivity failure from logs and configuration.

**Done when**
- [ ] You can build, configure, containerize, and deploy the application without relying on IDE run settings.
- [ ] You understand the basic path from code change to a tested deployment.

---

# TRACK 3: INTEGRATION PROJECTS

These are application checkpoints, not additional algorithm exercises. They should demonstrate that the concepts above work together.

## Project 1 — Small Java Domain Application

Use one domain (banking, library, or inventory) to apply OOP, exceptions, collections, generics where appropriate, and tests. Do not build all three.

**Completion criteria**
- [ ] Model domain objects and their relationships.
- [ ] Enforce business rules in the domain/application logic.
- [ ] Use collections appropriately.
- [ ] Handle invalid operations with suitable exceptions.
- [ ] Add unit tests.

## Project 2 — Database-Backed Spring Boot API

Use one API (task management, expense tracking, or inventory) throughout the backend phases instead of creating a new application for every concept.

**Completion criteria**
- [ ] Define the API contract and relational schema.
- [ ] Implement REST endpoints with DTOs and validation.
- [ ] Persist data using JPA and PostgreSQL.
- [ ] Implement authentication and resource-level authorization.
- [ ] Add unit and integration tests.
- [ ] Apply migrations and handle transactions.
- [ ] Add logging, health checks, and API documentation.
- [ ] Add caching or asynchronous processing only where justified.
- [ ] Containerize and deploy the application.

## Final Capstone

Build a backend application of your choice with enough complexity to demonstrate independent design decisions.

**Required capabilities**
- [ ] Requirements and architecture documentation.
- [ ] Relational database design and migrations.
- [ ] REST API and validation.
- [ ] Authentication and authorization.
- [ ] Transactional persistence.
- [ ] Automated tests.
- [ ] Logging, health checks, and useful metrics.
- [ ] Docker-based deployment.
- [ ] CI pipeline.
- [ ] Deployment and operational documentation.

**Project expectations**
- Make and document your own design decisions.
- Do not copy a complete tutorial implementation.
- Use caching, messaging, or microservices only when justified by the requirements.
- Keep the application understandable and maintainable.
- Handle expected failures and invalid inputs.

---

# OPTIONAL BACKEND SPECIALIZATIONS

These topics are useful in particular roles or systems, but they are not prerequisites for understanding Java Core or building a conventional Spring Boot backend. Study them when a project or target role needs them.

- **Microservices and distributed systems:** service discovery, API gateway, distributed configuration, service communication, consistency, sagas, and distributed tracing.
- **WebSockets and real-time systems:** connection lifecycle, bidirectional communication, event delivery, and reconnect behavior.
- **Advanced Kafka:** schema registry, partition strategy, consumer rebalancing, transactions, and operational tuning.
- **Advanced Redis:** distributed locking, streams, pub/sub, and cluster operations.
- **Kubernetes:** pods, deployments, services, ingress, configuration, secrets, and probes.
- **Build tooling:** Gradle after Maven.
- **Java platform topics:** JPMS, internationalization, low-level socket programming, and advanced reflection.
- **Advanced JVM:** Java Flight Recorder, Mission Control, advanced GC tuning, and native-image/GraalVM.
- **Advanced concurrency:** deeper Java Memory Model reasoning and virtual-thread performance characteristics.

---

# SKILLS COVERAGE LEDGER

Check a topic only after you have used it in code or completed the relevant investigation. The checked items below preserve the progress recorded for Exercises 1–6 and the concepts demonstrated by the submitted programs. An unchecked item is not necessarily difficult; it means it has not yet been verified.

## Java Language Fundamentals
- [x] JDK, JVM, compilation, bytecode, and program execution
- [x] Project structure, packages, imports, and `main()`
- [x] Variables and primitive/reference data types
- [x] Type casting and conversion
- [x] Operators and expressions
- [x] Conditional statements and boolean expressions
- [x] Switch statements
- [x] `for`, nested `for`, `while`, and `do-while`
- [x] `break` and `continue`
- [x] Arrays and array traversal
- [x] Enhanced `for`
- [x] Strings and common String methods
- [x] Console input with `Scanner`
- [x] Methods, parameters, and return values
- [ ] Constants and `final` variables
- [ ] Method overloading, signatures, and varargs
- [ ] `final` local variables and parameters
- [ ] Variable scope and lifetime
- [ ] Pass-by-value and object references
- [ ] Recursion and call stack
- [ ] Wrapper classes, autoboxing, and unboxing
- [ ] `StringBuilder` and string immutability in depth
- [x] Basic regular-expression validation

## Object-Oriented Programming
- [x] Classes and objects
- [ ] Fields, constructors, and constructor chaining
- [ ] `this`, `super`, and access modifiers
- [ ] Encapsulation
- [ ] Static versus instance members
- [ ] Association, aggregation, and composition
- [ ] Enums
- [ ] Inheritance and overriding
- [ ] Abstract classes and interfaces
- [ ] Polymorphism and dynamic dispatch
- [ ] Upcasting, downcasting, and `instanceof`
- [ ] Object equality and `hashCode()`
- [ ] Immutable objects and defensive copying
- [ ] Records and sealed classes

## Exceptions and Standard Libraries
- [ ] Exception hierarchy and checked/unchecked exceptions
- [ ] Exception propagation and custom exceptions
- [ ] Try-with-resources
- [ ] Collections Framework: List, Set, Map, Queue, and Deque
- [ ] Common collection implementations and their trade-offs
- [ ] Iterators, fail-fast behavior, and ConcurrentModificationException
- [ ] Immutable collections and unmodifiable views
- [ ] Comparable and Comparator
- [ ] Hashing, collisions, and HashMap behavior
- [ ] Generics, bounds, wildcards, and type erasure
- [ ] Functional interfaces and lambdas
- [ ] Method references and built-in functional interfaces
- [ ] Optional
- [ ] Streams, collectors, grouping, and reduction
- [ ] Modern Java syntax and pattern matching
- [ ] Date and Time API
- [ ] File and Path APIs, buffering, and NIO.2
- [ ] Properties and JSON processing
- [ ] Annotations, compile-time annotation processing, and runtime reflection
- [ ] Concurrency, executors, synchronization, and concurrent collections
- [ ] Interruption, cooperative cancellation, and executor shutdown
- [ ] CompletableFuture and virtual-thread awareness
- [ ] JVM memory, class loading, garbage collection, and JIT

## Java Engineering
- [x] JDK and VS Code setup
- [x] Terminal compilation and execution
- [ ] Maven and dependency management
- [ ] Debugging with breakpoints and call stacks
- [ ] Logging with SLF4J/Logback
- [ ] JUnit 5
- [ ] Mockito
- [ ] Unit and integration testing
- [ ] Test coverage and its limitations

## SQL, Databases, and JDBC
- [ ] Relational modelling, keys, and constraints
- [ ] Normalization and relationships
- [ ] SQL CRUD, filtering, sorting, and joins
- [ ] Aggregations, subqueries, and CTEs
- [ ] Transactions, ACID, and isolation levels
- [ ] Database constraints versus application validation
- [ ] Offset and keyset pagination
- [ ] Indexes and query-plan analysis
- [ ] PostgreSQL
- [ ] JDBC, PreparedStatement, and ResultSet
- [ ] JDBC transactions and connection pooling

## Spring and Backend
- [ ] IoC, DI, beans, and ApplicationContext
- [ ] Component scanning, configuration, and bean scopes
- [ ] Spring Boot auto-configuration and starters
- [ ] Profiles and externalized configuration
- [ ] Actuator and application health
- [ ] HTTP, REST, status codes, and idempotency
- [ ] Controllers, DTOs, validation, and exception handling
- [ ] Pagination, sorting, filtering, and OpenAPI
- [ ] JPA, Hibernate, entity lifecycle, and repositories
- [ ] Entity relationships, fetching, and transactions
- [ ] Open Session in View and bulk-query persistence-context implications
- [ ] Migrations, N+1, and locking
- [ ] Spring Security and filter chain
- [ ] Password hashing, sessions, and JWT
- [ ] Roles, authorities, and resource-level authorization
- [ ] OAuth 2.0, OpenID Connect, and access-token/ID-token distinctions
- [ ] CSRF protection for cookie-based authentication
- [ ] Layered architecture and dependency direction
- [ ] Caching and Redis fundamentals
- [ ] Asynchronous processing and messaging fundamentals
- [ ] Kafka fundamentals, offset management, and reprocessing
- [ ] Eventual consistency and graceful consumer shutdown
- [ ] Retries, idempotency, and resilience
- [ ] Logging, metrics, tracing, and health checks
- [ ] Graceful shutdown and connection-pool exhaustion

## Deployment and Operations
- [ ] Executable JAR and Linux process basics
- [ ] Environment variables and secrets
- [ ] Docker and Dockerfiles
- [ ] Docker Compose, networks, and volumes
- [ ] CI/CD and GitHub Actions
- [ ] Cloud or server deployment
- [ ] Production troubleshooting

---

**Final Goal:** Understand the Java language, core libraries, runtime, and engineering tools well enough to build maintainable Java applications; understand the backend concepts needed to design, secure, test, deploy, and operate Spring Boot services; and use independent problem-solving platforms for additional algorithm practice.
