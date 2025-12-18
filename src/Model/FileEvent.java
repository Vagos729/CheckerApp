package Model;

import java.nio.file.Path;
import java.time.LocalDateTime;

public class FileEvent {

    public enum Type {
        CREATE, DELETE, MODIFY
    }

    private final Type type;
    private final Path path;
    private final LocalDateTime timestamp;

    public FileEvent(Type type, Path path) {
        this.type = type;
        this.path = path;
        this.timestamp = LocalDateTime.now();
    }

    public Type getType() {
        return type;
    }

    public Path getPath() {
        return path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
