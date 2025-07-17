package config;

import org.springframework.context.ApplicationContext;

public final class WebApplicationContext {

  private static ApplicationContext ctx;

  private WebApplicationContext() {
  }

  static void setApplicationContext(ApplicationContext context) {
    ctx = context;
  }

  public static ApplicationContext getApplicationContext() {
    if (ctx == null) {
      throw new IllegalStateException("ApplicationContext aún no inicializado");
    }
    return ctx;
  }

  public static <T> T getBean(String name, Class<T> type) {
    return getApplicationContext().getBean(name, type);
  }
}
