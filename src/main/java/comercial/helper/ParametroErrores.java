/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.helper;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public enum ParametroErrores implements Serializable{
    idError_SUMINISTRO_NO_ENCONTRADO("1","SUMINISTRO NO ENCONTRADO"),
    idError_RECAUDADOR_NO_ENCONTRADO("2","RECAUDADOR NO ENCONTRADO"),
    idError_CAJA_RECAUDACIÓN_CERRADA("3","CAJA DE RECAUDACIÓN CERRADA"),
    idError_TICKET_PAGO_NO_GENERADO("4","TICKET DE PAGO NO GENERADO"),
    idError_TIPO_PAGO_ELECTRONICO_NO_ENCONTRADO("5","TIPO DE PAGO ELECTRÓNICO NO ENCONTRADO"),
    idError_TRANSACCION_PAGO_EXTERNA_NO_ENCONTRADA("6","TRANSACCIÓN DE PAGO EXTERNA NO ENCONTRADA"),
    idError_USUARIO_SISTEMA_NO_ENCONTRADO("7","USUARIO DE SISTEMA NO ENCONTRADO"),
    idError_SISTEMA_NO_ENCONTRADO("8","SISTEMA NO ENCONTRADO"),
    idError_SISTEMA_EN_ESTADO_FACTURACION("9","SISTEMA EN ESTADO FACTURACION"),
    idError_REVERSO_NO_TERMINADO_DE_TRANSACCION_PAGO_EXTERNA("10","REGISTRANDO REVERSO NO TERMINADO DE TRANSACCIÓN DE PAGO EXTERNA"),
    idError_EXCEPTION_ENCONTRADA("500","EXCEPCIÓN ENCONTRADA"),
    IdError_SOLICITUD_CONVENIO_RECIBOS_PARA_DU("1","EL SUMINISTRO TIENE RECIBOS PARA CONVENIO POR DU"),
    IdError_SOLICITUD_CONVENIO_CLASE_NO_TIENE_CARTERA_PARA_ESE_MUMERO_RECIBOS("1","EL SUMINISTRO ESTÁ EN UN CLASE DONDE NO CON ESA CANTIDAD DE RECIBOS NO PUEDE HACER");
    
    private final String val;
    private final String descripcion;

    private ParametroErrores(String val) {
        this.val = val;
        this.descripcion = null;
    }

    private ParametroErrores(String val, String descripcion) {
        this.val = val;
        this.descripcion = descripcion;
    }

    public String getVal() {
        return val;
    }

    public String getDescripcion() {
        return descripcion;
    }
    
    public int getInt() {
        return Integer.parseInt(val);
    }
    
    @Override
    public String toString() {
        return val;
    }
    
    public boolean compare(String string) {
        return val.trim().compareToIgnoreCase(string.trim()) == 0;
    }
    
    private static ParametroErrores getParametroErrores(String idParametro, ParametroErrores... postulantes) {
        ParametroErrores parametroErrores = null;
        for (ParametroErrores postulante : postulantes) {
            if (postulante.compare(idParametro)) {
                parametroErrores = postulante;
                break;
            }
        }
        return parametroErrores;
    }
    
    public static ParametroErrores getTipoParametroErrores(String idCodeError) {
        if (idCodeError != null && !idCodeError.isEmpty()) {
            return getParametroErrores(idCodeError,
                    idError_SUMINISTRO_NO_ENCONTRADO,
                    idError_RECAUDADOR_NO_ENCONTRADO,
                    idError_CAJA_RECAUDACIÓN_CERRADA,
                    idError_TICKET_PAGO_NO_GENERADO,
                    idError_TIPO_PAGO_ELECTRONICO_NO_ENCONTRADO,
                    idError_TRANSACCION_PAGO_EXTERNA_NO_ENCONTRADA,
                    idError_USUARIO_SISTEMA_NO_ENCONTRADO,
                    idError_EXCEPTION_ENCONTRADA);
        }
        return null;
    }
}
