package comercial.context.spring;

import org.springframework.context.ApplicationContext;

/**
 *
 * @author Cmop
 */
public class ContextoAplicacion {

    private static ApplicationContext ctx;

    public static void setApplicationContext(ApplicationContext applicationContext) {
        ctx = applicationContext;
    }

    public static ApplicationContext getApplicationContext() {
        return ctx;
    }
}
