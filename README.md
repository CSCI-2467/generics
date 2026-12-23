# Generics

Demo code for Unit 11: Generics. Each class in `src/main/java/edu/cscc` matches one or more slides and has its own `main` method.

## Requirements

- Java 17 or later (`JAVA_HOME` set, or `java` on your `PATH`)

You don't need to install Maven. The included Maven wrapper (`mvnw` / `mvnw.cmd`) downloads Maven 3.9.16 the first time you run it.

## Build and test

macOS / Linux:

```sh
./mvnw clean test
```

Windows:

```bat
mvnw.cmd clean test
```

## Run a demo

Pass the fully qualified class name as `exec.mainClass`:

```sh
./mvnw -q compile exec:java -Dexec.mainClass=edu.cscc.Erasure
```

On Windows, use `mvnw.cmd` instead of `./mvnw`.

| Class | Topic |
|---|---|
| `WhyGenerics` | The same bug, found at runtime vs. at compile time |
| `Erasure` | Generics exist only at compile time |
| `Bounds` | Bounded type parameters |
| `GenericClasses`, `Locker`, `Ticket` | Generic classes, including several type parameters |
| `SwapAndInference` | Generic method anatomy, type inference, the diamond |
| `ComparableSort`, `Song` | Natural order with `Comparable` |
| `Comparator` | Many orders built from lambdas and method references |
| `Wildcards` | Invariance, then PECS (Producer Extends, Consumer Super) |
| `ModernToolbox` | Generic records, `var`, `Optional<T>`, `Function<T,R>` |
| `PitfallFixes` | Fixes for common generics pitfalls |
| `ExitTicketLab` | Follow-up lab starter |
