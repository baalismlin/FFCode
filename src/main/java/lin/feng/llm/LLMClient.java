package lin.feng.llm;

import lin.feng.llm.model.LLMResponse;
import lin.feng.llm.model.Message;

import java.util.List;

/**
 * Minimal abstraction over a chat-capable large language model provider.
 */
public interface LLMClient {

  /**
   * Sends an ordered chat transcript to the model and returns its raw response.
   *
   * @param messages messages in provider-independent role/content form
   * @return model response content
   */
  LLMResponse chat(List<Message> messages);
}
