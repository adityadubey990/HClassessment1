package com.hclassessment1;

import java.io.IOException;
import java.nio.file.Path;

@FunctionalInterface
public interface FileOperation<T> {
    T execute(Path file) throws IOException;
}
