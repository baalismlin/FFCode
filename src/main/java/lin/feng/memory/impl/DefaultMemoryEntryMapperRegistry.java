package lin.feng.memory.impl;

import lin.feng.llm.model.Message;
import lin.feng.memory.MemoryEntry;
import lin.feng.memory.MemoryEntryMapper;
import lin.feng.memory.MemoryEntryMapperRegistry;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class DefaultMemoryEntryMapperRegistry implements MemoryEntryMapperRegistry {
  private final List<MemoryEntryMapper> mappers;

  public DefaultMemoryEntryMapperRegistry(List<MemoryEntryMapper> mappers) {
    Objects.requireNonNull(mappers);

    this.mappers = mappers;
  }

  @Override
  public List<Message> map(MemoryEntry memoryEntry) {
    Objects.requireNonNull(memoryEntry);

    for (MemoryEntryMapper mapper : mappers) {
      if (mapper.supports(memoryEntry)) {
        return mapper.map(memoryEntry);
      }
    }

    return Collections.emptyList();
  }
}
