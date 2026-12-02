package com.hclassessment1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

public final class FileHandlingSystem {
    private FileHandlingSystem() {
    }

    public static <T> T perform(Path file, FileOperation<T> operation) throws IOException {
        Objects.requireNonNull(file, "file");
        Objects.requireNonNull(operation, "operation");
        return operation.execute(file);
    }

    public static void write(Path file, String content) throws IOException {
        perform(file, path -> Files.writeString(
                path,
                content,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE));
    }

    public static void append(Path file, String content) throws IOException {
        perform(file, path -> Files.writeString(
                path,
                content,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND,
                StandardOpenOption.WRITE));
    }

    public static String read(Path file) throws IOException {
        return perform(file, path -> Files.readString(path, StandardCharsets.UTF_8));
    }

    public static boolean delete(Path file) throws IOException {
        return perform(file, Files::deleteIfExists);
    }
}
