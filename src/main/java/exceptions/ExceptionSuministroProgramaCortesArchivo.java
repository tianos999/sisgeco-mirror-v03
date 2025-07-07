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
public class ExceptionSuministroProgramaCortesArchivo extends ExceptionComercial{

    public ExceptionSuministroProgramaCortesArchivo() {
    }

    public ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo errorAvanceSuministroProgramaCortesArchivo) {
        this.errorAvanceSuministroProgramaCortesArchivo = errorAvanceSuministroProgramaCortesArchivo;
    }
    
    public ErrorAvanceSuministroProgramaCortesArchivo getErrorAvanceSuministroProgramaCortesArchivo() {
        return errorAvanceSuministroProgramaCortesArchivo;
    }

    public void setErrorAvanceSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo errorAvanceSuministroProgramaCortesArchivo) {
        this.errorAvanceSuministroProgramaCortesArchivo = errorAvanceSuministroProgramaCortesArchivo;
    }
    
    @Override
     public String getMessage() {
        if (errorAvanceSuministroProgramaCortesArchivo != null) {
            return errorAvanceSuministroProgramaCortesArchivo.toString();
        } else {
            return super.getMessage();
        }
    }
    public static enum ErrorAvanceSuministroProgramaCortesArchivo {
        SUMINISTRO_NO_ENCONTRADO("SUMINISTRO NO ENCONTRADO"),
        SUMINISTRO_ANULADO("SUMINISTRO SE ENCUENTRA ANULADO"),
        SUMINISTRO_NO_TIENE_CONEXION_AGUA("SUMINISTRO NO TIENE CONEXIÓN DE AGUA"),
        SUMINISTRO_NO_TIENE_RECIBOS_DEUDORES("EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE NO TIENE RECIBOS DEUDORES"),
        SUMINISTRO_TIENE_UN_RECIBOS_DEUDORES("EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE SÓLO TIENE UN RECIBO DEUDOR"),
        SUMINISTRO_CUENTA_CORTE_SIMPLE("SUMINISTRO YA CUENTA CON TIPO DE ACCIÓN: CIERRE SIMPLE DE AGUA ACTIVOS, REGISTRADA."),
        SUMINISTRO_CUENTA_CORTE_DRASTICO("SUMINISTRO YA CUENTA CON TIPO DE ACCIÓN: CIERRE DE 1/2 METRO DE TUBERÍA ANTES DE LA CAJA DE AGUA POTABLE, REGISTRADA."),
        SUMINISTRO_TIENE_IMPEDIMENTO_PERMANENTE("SUMINISTRO TIENE IMPEDIMENTO PERMANENTE"),
        SUMINISTRO_CONEXION_AGUA_CLAUSURADA("EL SUMINISTRO TIENE SITUACIÓN DE LA CONEXIÓN DE AGUA CLAUSURADA"),
        SUMINISTRO_CONEXION_AGUA_LEVANTADA("EL SUMINISTRO TIENE SITUACIÓN DE LA CONEXIÓN DE AGUA LEVANTADA"),
        SUMINISTRO_CONEXION_AGUA_SIN_CONEXION("EL SUMINISTRO TIENE SITUACIÓN DE LA CONEXIÓN DE AGUA SIN CONEXIÓN"),
        SUMINISTRO_CONEXION_AGUA_NN("EL SUMINISTRO TIENE SITUACIÓN DE LA CONEXIÓN DE AGUA DESCONOCIDA"),
        OPERADOR_NO_TIENE_ALCANCE_SUMINISTRO("USUARIO NO TIENE ALCANCE A LA PROVINCIA Y/O DISTRITO DEL SUMINISTRO");
        private String val;

        private ErrorAvanceSuministroProgramaCortesArchivo(String val) {
            this.val = val;
        }

        @Override
        public String toString() {
            return val;
        }
    }
    private ErrorAvanceSuministroProgramaCortesArchivo errorAvanceSuministroProgramaCortesArchivo;
}
