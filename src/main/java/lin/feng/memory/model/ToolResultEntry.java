package lin.feng.memory.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lin.feng.memory.MemoryEntry;

import java.time.Duration;
import java.time.Instant;

public record ToolResultEntry(
    @JsonIgnore
    Instant timestamp,
    String toolName,
    boolean success,
    String result,
    Duration duration
) implements MemoryEntry {
}
