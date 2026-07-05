package lin.feng.memory.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lin.feng.memory.MemoryEntry;

import java.time.Instant;

public record AssistantMessageEntry(
    @JsonIgnore
    Instant timestamp,
    String content
) implements MemoryEntry {
}
