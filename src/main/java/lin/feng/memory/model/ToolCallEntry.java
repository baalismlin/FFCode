package lin.feng.memory.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lin.feng.memory.MemoryEntry;
import tools.jackson.databind.JsonNode;

import java.time.Instant;

public record ToolCallEntry(
    @JsonIgnore
    Instant timestamp,
    String toolName,
    JsonNode arguments
) implements MemoryEntry {
}
