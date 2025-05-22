/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author jacostap
 */
public class ExceptionSuministroCargaTrabajoOperador extends ExceptionComercial{

    public ExceptionSuministroCargaTrabajoOperador() {
    }

    public ExceptionSuministroCargaTrabajoOperador(ErrorAvanceSuministroCargaTrabajoOperador errorAvanceSuministroCargaTrabajoOperador) {
        this.errorAvanceSuministroCargaTrabajoOperador = errorAvanceSuministroCargaTrabajoOperador;
    }
    
    public ErrorAvanceSuministroCargaTrabajoOperador getErrorAvanceSuministroCargaTrabajoOperador() {
        return errorAvanceSuministroCargaTrabajoOperador;
    }

    public void setErrorAvanceSuministroCargaTrabajoOperador(ErrorAvanceSuministroCargaTrabajoOperador errorAvanceSuministroCargaTrabajoOperador) {
        this.errorAvanceSuministroCargaTrabajoOperador = errorAvanceSuministroCargaTrabajoOperador;
    }
    
    @Override
    public String getMessage() {
        if (errorAvanceSuministroCargaTrabajoOperador != null) {
            return errorAvanceSuministroCargaTrabajoOperador.toString();
        } else {
            return super.getMessage();
        }
    }
    public static enum ErrorAvanceSuministroCargaTrabajoOperador {
        SUMINISTRO_NO_ENCONTRADO("SUMINISTRO NO ENCONTRADO"),
        SUMINISTRO_ANULADO("SUMINISTRO SE ENCUENTRA ANULADO"),
        OPERADOR_NO_TIENE_ALCANCE_SUMINISTRO("USUARIO NO TIENE ALCANCE A LA PROVINCIA Y/O DISTRITO DEL SUMINISTRO");
        private String val;

        private ErrorAvanceSuministroCargaTrabajoOperador(String val) {
            this.val = val;
        }

        @Override
        public String toString() {
            return val;
        }
    }
    private ErrorAvanceSuministroCargaTrabajoOperador errorAvanceSuministroCargaTrabajoOperador;
}
