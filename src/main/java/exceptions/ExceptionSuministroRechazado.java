/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

import javassist.bytecode.Descriptor;

/**
 *
 * @author Roberto Carlos
 */
public class ExceptionSuministroRechazado extends ExceptionComercial {

    public static enum ErrorSuministro {
        SUMINISTRO_NO_ENCONTRADO("1", "SUMINISTRO NO ENCONTRADO"),
        SUMINISTRO_ANULADO("2", "SUMINISTRO ANULADO"),
        USUARIO_NO_TIENE_ALCANCE_SUMINISTRO("3", "USUARIO NO TIENE ALCANCE A SUMINISTRO");
        private String val;
        private String descripcion;

        private ErrorSuministro(String val, String descripcion) {
            this.val = val;
            this.descripcion = descripcion;
        }

        public String getVal() {
            return val;
        }

        public void setVal(String val) {
            this.val = val;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
        }

        @Override
        public String toString() {
            return "ErrorSuministro{" + "val=" + val + ", descripcion=" + descripcion + '}';
        }
    }
    private ErrorSuministro errorSuministro;

    public ExceptionSuministroRechazado() {
    }

    public ExceptionSuministroRechazado(ErrorSuministro errorSuministro) {
        this.errorSuministro = errorSuministro;
    }

    public ErrorSuministro getErrorSuministro() {
        return errorSuministro;
    }

    public void setErrorSuministro(ErrorSuministro errorSuministro) {
        this.errorSuministro = errorSuministro;
    }

    @Override
    public String getMessage() {
        if (errorSuministro != null) {
            return errorSuministro.toString();
        } else {
            return super.getMessage();
        }
    }
}
