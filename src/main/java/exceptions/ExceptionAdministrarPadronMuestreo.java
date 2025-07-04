/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author jacostap
 */
public class ExceptionAdministrarPadronMuestreo extends ExceptionComercial{
    public static enum ErrorAvanceMuestreo {
        VACIO_TIPO_RESULTADO_MUESTRA("TIPO DE RESULTADO MUESTRA VACÍO"),
        NO_TIPO_RESULTADO_MUESTRA("NO EXISTE EL TIPO DE RESULTADO MUESTRA");
        private String val;

        private ErrorAvanceMuestreo(String val) {
            this.val = val;
        }

        @Override
        public String toString() {
            return val;
        }
    }
    private ErrorAvanceMuestreo errorAvanceMuestreo;

    public ExceptionAdministrarPadronMuestreo() {
    }

    public ExceptionAdministrarPadronMuestreo(ErrorAvanceMuestreo errorAvanceMuestreo) {
        this.errorAvanceMuestreo = errorAvanceMuestreo;
    }

    public ErrorAvanceMuestreo getErrorAvanceMuestreo() {
        return errorAvanceMuestreo;
    }
    @Override
    public String getMessage() {
        if (errorAvanceMuestreo != null) {
            return errorAvanceMuestreo.toString();
        } else {
            return super.getMessage();
        }
    }
}
