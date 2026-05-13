package ua.kp41.library.storage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public interface FileGateway {
    void writeLines(Path path, List<String> lines) throws IOException;
    List<String> readLines(Path path) throws IOException;
}
