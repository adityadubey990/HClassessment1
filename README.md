# HClassessment1

A Java file-handling system that uses a functional interface and lambda expressions.

## Operations

`FileHandlingSystem` provides UTF-8 `write`, `append`, and `read` operations, plus
`delete`, which returns `true` if the file existed and was deleted. Each operation
accepts a `Path` and throws `IOException` when the underlying file operation fails.
Custom operations can be supplied through the `FileOperation<T>` functional interface:

```java
import java.nio.file.Files;
import java.nio.file.Path;

Path file = Path.of("notes.txt");
FileHandlingSystem.write(file, "First line\n");
FileHandlingSystem.append(file, "Second line\n");
String contents = FileHandlingSystem.read(file);
boolean deleted = FileHandlingSystem.delete(file);

long size = FileHandlingSystem.perform(file, path -> Files.size(path));
```

Compile the source with Java 11 or later:

```sh
javac -d out $(find src/main/java -name '*.java')
```