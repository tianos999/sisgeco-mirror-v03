package exceptions;

/**
 *
 * @author pablojesus
 */
public class ExceptionAdministrarPadronLecturas extends ExceptionComercial {

  /**
   * Creates a new instance of <code>ExceptionAdministrarPadronLecturas</code> without detail
   * message.
   */
  public static enum ErrorCorregirLectura {

    NO_EXISTE_HISTORICO("NO EXISTE EL HISTORICO DE LECTURA"), FECHA_SUPERIOR(
        "FECHA DE LECTURA NO PUEDE SER POSTERIOR A LA ACTUAL"), SUMINISTRO_NO_ENCONTRADO(
            "NO EXISTE SUMINISTRO"), DIFERENCIA_NEGATIVA(
                "DIFERENCIA DE LECTURAS ES NEGATIVA"), ESTADO_LECTURA_PENDIENTE(
                    "LECTURA AÚN NO TOMADA"), LECTURA_CRITICADA(
                        "LECTURA SE ENCUENTRA CRITICADA. DEBE IR A LA OPCIÓN LEVANTAR CRÍTICA INDIVIDUAL"), LECTURA_FINAL(
                            "LECTURA DEL SUMINISTRO ES FINAL"), CODIGO_LECTURA_DESHABILITADO(
                                "CÓDIGO DE LECTURA DESHABILITADO"), CODIGO_IMPEDIMENTO_LECTURA_DESHABILITADO(
                                    "CÓDIGO DE IMPEDIMENTO DE LECTURA DESHABILITADO"), CODIGO_OBSERVACION_LECTURA_DESHABILITADO(
                                        "CÓDIGO DE OBSERVACIÓN DE LECTURA DESHABILITADO");

    private String val;

    private ErrorCorregirLectura(String val) {
      this.val = val;
    }

    @Override
    public String toString() {
      return val;
    }
  }
  public static enum ErrorLevantaCritica {

    NO_EXISTE_HISTORICO("NO EXISTE EL HISTORICO DE LECTURA"), NO_OBSERVACION(
        "NO EXISTE EL TIPO DE OBSERVACION"), FECHA_SUPERIOR(
            "FECHA DE LECTURA NO PUEDE SER POSTERIOR A LA ACTUAL"), SUMINISTRO_NO_ENCONTRADO(
                "NO EXISTE SUMINISTRO"), DIFERENCIA_NEGATIVA(
                    "DIFERENCIA DE LECTURAS ES NEGATIVA"), COD_LECTURA_FALTA_LECTURA(
                        "FALTA LA LECTURA"), LECTURA_FINAL(
                            "LECTURA DEL SUMINISTRO ES FINAL"), LECTURA_NO_CRITICADA(
                                "ULTIMA LECTURA NO SE ENCUENTRA CRITICADA"), CRITICA_LEVANTADA(
                                    "NO SE PUEDE LEVANTAR CRITICA DEBIDO A QUE YA HA SIDO LEVANTADA"), NO_RUTA_MED_SUM(
                                        "RUTA AVANCE MEDICI&Oacute;N SE ENCUENTRA CERRADA PARA EL SUMINISTRO"), CODIGO_LECTURA_DESHABILITADO(
                                            "CÓDIGO DE LECTURA DESHABILITADO"), CODIGO_IMPEDIMENTO_LECTURA_DESHABILITADO(
                                                "CÓDIGO DE IMPEDIMENTO DE LECTURA DESHABILITADO"), CODIGO_OBSERVACION_LECTURA_DESHABILITADO(
                                                    "CÓDIGO DE OBSERVACIÓN DE LECTURA DESHABILITADO");

    private String val;

    private ErrorLevantaCritica(String val) {
      this.val = val;
    }

    @Override
    public String toString() {
      return val;
    }
  }

  public static enum ErrorAvanceMedicion {

    FALTA_FECHA_LECTURA("LA FECHA ES INCORRECTA"), ERROR_CONVERTIR_FECHA(
        "NO SE PUEDE CONVERTIR FECHA"), FECHA_POSTERIOR_ACTUAL(
            "FECHA POSTERIOR A HOY"), ANIO_DIFERENTE_ACTUAL(
                "AÑO DE LECTURA DIFERENTE AL ACTUAL"), COD_LECTURA_NO_VACIO(
                    "NO DEBE SER VACIO EL CODIGO DE LECTURA"), COD_LECTURA_NO_EXISTE(
                        "EL CODIGO DE LECTURA NO EXISTE"), COD_LECTURA_FALTA_LECTURA(
                            "FALTA LA LECTURA"), COD_LECTURA_NO_LECTURA(
                                "EL CODIGO ES IMPEDIMENTO, POR LO TANTO NO DEBE EXISTIR LECTURA NORMAL NI LECTURA PARALELA"), COD_LECTURA_NO_OBSERVACION(
                                    "SI ES IMPEDIMENTO NO DEBE TENER CODIGO DE OBSERVACION"), COD_LECTURA_NO_DEBE_SER_OBSERVACION(
                                        "EL CODIGO DE LECTURA NO DEBE SER UN CODIGO DE OBSERVACION"), COD_OBSERVACION_NO_EXISTE(
                                            "EL CODIGO DE OBSERVACION NO EXISTE"), COD_OBSERVACION_DEBE_SER_OBSERVACION(
                                                "EL CODIGO DE OBSERVACION DEBE SER UN CODIGO DE OBSERVACION"), COD_LECTURA(
                                                    "SOLO LECTURA Y SU CODIGO DE LECTURA"), COD_LECTURA_OBSERVACION(
                                                        "FALTA CODIGO DE LECTURA U OBSERVACION "), COD_OBSERVACION(
                                                            "SOLO CODIGO DE OBSERVACION "), CODIGO_LECTURA_DESHABILITADO(
                                                                "CÓDIGO DE LECTURA DESHABILITADO"), CODIGO_IMPEDIMENTO_LECTURA_DESHABILITADO(
                                                                    "CÓDIGO DE IMPEDIMENTO DE LECTURA DESHABILITADO"), CODIGO_OBSERVACION_LECTURA_DESHABILITADO(
                                                                        "CÓDIGO DE OBSERVACIÓN DE LECTURA DESHABILITADO");

    private String val;

    private ErrorAvanceMedicion(String val) {
      this.val = val;
    }

    @Override
    public String toString() {
      return val;
    }
  }

  /**
   * Constructs an instance of <code>ExceptionAdministrarPadronLecturas</code> with the specified
   * detail message.
   * 
   * @param msg the detail message.
   */
  private ErrorLevantaCritica errorLevnataCritica;
  private ErrorAvanceMedicion errorAvanceMedicion;
  private ErrorCorregirLectura errorCorregirLectura;

  public ExceptionAdministrarPadronLecturas(ErrorCorregirLectura errorCorregirLectura) {
    this.errorCorregirLectura = errorCorregirLectura;
  }


  public ExceptionAdministrarPadronLecturas(ErrorLevantaCritica error) {
    this.errorLevnataCritica = error;
  }

  public ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion errorAvanceMedicion) {
    this.errorAvanceMedicion = errorAvanceMedicion;
  }

  public ExceptionAdministrarPadronLecturas(String msg) {
    super(msg);
  }

  @Override
  public String getMessage() {
    if (errorLevnataCritica != null) {
      return errorLevnataCritica.toString();
    } else if (errorAvanceMedicion != null) {
      return errorAvanceMedicion.toString();
    } else if (errorCorregirLectura != null) {
      return errorCorregirLectura.toString();
    } else {
      return super.getMessage();
    }
  }

  public ErrorLevantaCritica getErrorLevantaCritica() {
    return errorLevnataCritica;
  }

  public ErrorAvanceMedicion getErrorAvanceMedicion() {
    return errorAvanceMedicion;
  }

  public ErrorCorregirLectura getErrorCorregirLectura() {
    return errorCorregirLectura;
  }
}
