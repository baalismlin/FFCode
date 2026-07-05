package lin.feng.llm;

import lin.feng.llm.model.LLMResponse;
import lin.feng.llm.model.Message;

import java.util.List;

public interface LLMClient {

  LLMResponse chat(List<Message> messages);
}
