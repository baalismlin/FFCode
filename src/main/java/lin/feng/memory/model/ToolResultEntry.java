package lin.feng.memory.entry;

import lin.feng.memory.MemoryEntry;

import java.time.Duration;
import java.time.Instant;

public record ToolResultEntry(
    Instant timestamp,
    String toolName,
    boolean success,
    String result,
    Duration duration
) implements MemoryEntry {
}
