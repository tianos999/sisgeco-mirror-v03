package config.aop;

import java.lang.reflect.Method;
import java.util.Set;
import java.util.StringJoiner;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Aspecto que intercepta métodos anotados con {@link LogSisgeco} o clases anotadas con
 * {@link LogSisgeco}, y registra trazas detalladas: parámetros, resultados, tiempo de ejecución,
 * excepciones y origen del llamado.
 * <p>
 * Funciona con Java 21, Spring 6 y está optimizado para claridad en entornos productivos.
 *
 * @author Pedro Barreto - SES
 */
@Aspect
@Component
public class RegistroTrazasAspecto {

  private static final Logger LOG = LoggerFactory.getLogger(RegistroTrazasAspecto.class);

  private static final Set<String> CAMPOS_SENSIBLES = Set.of("clave", "password", "token",
      "secreto");

  /**
   * Intercepta la ejecución de cualquier método anotado con {@code @LogSisgec} y registra su
   * comportamiento antes, después y tambien en caso de excepción así tenga o no try/catch.
   *
   * @param punto de ejecución del método interceptado
   * @return el resultado original del método
   * @throws Throwable cualquier excepción que el método lanzaría originalmente
   */
  @Around("@annotation(config.aop.LogSisgeco) || @within(config.aop.LogSisgeco)")
  public Object trazarMetodo(final ProceedingJoinPoint punto) throws Throwable {
    final long tiempoInicio = System.currentTimeMillis();

    // Obtenemos la firma del método (nombre, parámetros, clase, etc.)
    final var firma = (MethodSignature) punto.getSignature();
    final Method metodo = firma.getMethod();
    final String nombreClase = firma.getDeclaringTypeName();
    final String nombreMetodo = metodo.getName();
    final Object[] valoresParametros = punto.getArgs();

    String[] nombresParametros = firma.getParameterNames();

    if (nombresParametros == null || nombresParametros.length != valoresParametros.length
        || sonNombresGenericos(nombresParametros)) {
      nombresParametros = generarNombresGenericos(valoresParametros.length);
    }

    final String parametrosFormateados = formatearParametros(nombresParametros, valoresParametros);

    final String invocador = obtenerInvocador();

    // Log de inicio
    LOG.info("[INICIO] {}.{} | Llamado desde: {} | Parámetros: {}", nombreClase, nombreMetodo,
        invocador, parametrosFormateados);
    try {
      final Object resultado = punto.proceed();
      final long tiempoTotal = System.currentTimeMillis() - tiempoInicio;

      LOG.info("[FIN]    {}.{} | Resultado: {} | Tiempo: {} ms", nombreClase, nombreMetodo,
          formatearResultado(resultado), tiempoTotal);

      return resultado;

    } catch (Throwable excepcion) {
      final long tiempoTotal = System.currentTimeMillis() - tiempoInicio;

      LOG.error("[ERROR]  {}.{} | Tiempo: {} ms | Excepción: {}", nombreClase, nombreMetodo,
          tiempoTotal, excepcion, excepcion);

      throw excepcion;
    }
  }

  private String[] generarNombresGenericos(int cantidad) {
    String[] genericos = new String[cantidad];
    for (int i = 0; i < cantidad; i++) {
      genericos[i] = "arg" + i;
    }
    return genericos;
  }

  private boolean sonNombresGenericos(String[] nombres) {
    for (String nombre : nombres) {
      if (nombre == null || nombre.matches("arg\\d+")) {
        return true;
      }
    }
    return false;
  }

  /**
   * Evalúa si el nombre del parámetro es sensible.
   */
  private boolean esCampoSensitivo(String nombre) {
    String nombreLower = nombre.toLowerCase();
    return CAMPOS_SENSIBLES.stream().anyMatch(nombreLower::contains);
  }

  /**
   * Devuelve el nombre de la clase y método que invocó al método interceptado.
   */
  private String obtenerInvocador() {
    StackTraceElement[] trazas = Thread.currentThread().getStackTrace();
    for (int i = 3; i < trazas.length; i++) {
      StackTraceElement traza = trazas[i];
      String clase = traza.getClassName();
      if (!clase.startsWith("org.aspectj") && !clase.startsWith("java.lang") && !clase.contains(
          "RegistroTrazasAspecto")) {
        return clase + "." + traza.getMethodName() + "():" + traza.getLineNumber();
      }
    }
    return "Desconocido";
  }

  /**
   * Formatea los parámetros de entrada como pares nombre=valor legibles.
   *
   * @param nombres nombres de los parámetros del método
   * @param valores valores reales recibidos en la ejecución
   * @return cadena legible para logs
   */
  private String formatearParametros(String[] nombres, Object[] valores) {
    var joiner = new StringJoiner(", ");
    
    if (nombres == null || valores == null || nombres.length != valores.length) {
      return null;
    }
    
    for (int i = 0; i < nombres.length; i++) {
      var nombre = nombres[i];
      var valor = valores[i];

      if (esCampoSensitivo(nombre)) {
        joiner.add(nombre + "=****");
      } else if (valor == null) {
        joiner.add(nombre + "=null");
      } else if (esTipoIgnorable(valor)) {
        joiner.add(nombre + "=<" + valor.getClass().getSimpleName() + ">");
      } else {
        joiner.add(nombre + "=" + valor);
      }
    }
    return joiner.toString();
  }

  /**
   * Determina si un objeto es de tipo complejo o técnico que no debe imprimirse detalladamente en
   * los logs (por ejemplo, Hibernate Session).
   *
   * @param objeto el objeto a evaluar
   * @return true si debe resumirse, false si puede imprimirse directamente
   */
  private boolean esTipoIgnorable(Object objeto) {
    return objeto instanceof org.hibernate.Session
        || objeto instanceof jakarta.servlet.http.HttpServletRequest || objeto.getClass().getName()
        .startsWith("org.hibernate");
  }

  /**
   * Formatea el resultado del método para impresión clara y segura.
   *
   * @param resultado el valor devuelto por el método
   * @return cadena legible o resumen del tipo
   */
  private String formatearResultado(Object resultado) {
    if (resultado == null) {
      return "null";
    }
    if (esTipoIgnorable(resultado)) {
      return "<" + resultado.getClass().getSimpleName() + ">";
    }
    return resultado.toString();
  }
}
