package lin.feng.planner;

import lin.feng.memory.Memory;
import lin.feng.planner.model.PromptContext;

public interface ContextBuilder {
  PromptContext build(Memory memory);
}
