package jsonutils;

import org.junit.platform.commons.util.ResourceUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public class JsonUtils {
  public static String loadJsonWithPath(final String path) {
    try {
      InputStream stream = ResourceUtils.class.getClassLoader().getResourceAsStream(path);
      if (stream == null) {
        throw new IllegalArgumentException("json файл по пути: %s не найден.".formatted(path));
      }
      return new String(stream.readAllBytes(), Charset.defaultCharset());
    } catch (IOException e) {
      throw new RuntimeException("Не получилось загрузить файл по пути: %s %s".formatted(path), e);
    }
  }
}
