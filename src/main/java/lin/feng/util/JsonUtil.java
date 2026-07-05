package lin.feng.util;

import lin.feng.llm.model.LLMResponse;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.ObjectReader;
import tools.jackson.databind.ObjectWriter;

public class JsonUtil {
  private static final ObjectMapper objectMapper = new ObjectMapper();
  private static final ObjectWriter writer = objectMapper.writer();


  public static String toJson(Object obj) {
    return writer.writeValueAsString(obj);
  }

  public static <T> T fromJson(String json, Class<T> clazz) {
    return objectMapper.readValue(json, clazz);
  }

  private JsonUtil() {}


}
