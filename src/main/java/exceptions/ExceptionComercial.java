/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

import comercial.helper.Constantes;
import comercial.helper.Parametro;
import comercial.helper.ParametroErrores;
import seguridad.servicios.ServicioUsuario;

/**
 *
 * @author pablojesus
 */
public class ExceptionComercial extends RuntimeException {
    
    private String idExcepcion;
    private ParametroErrores parametroErrores;
    
    public ExceptionComercial() {
    }    
    public ExceptionComercial(String msg) {
        super(msg);
    }
    
    public ExceptionComercial(String msg, String idExcepcion){
        super(msg);
        this.idExcepcion=idExcepcion;
    }
    
    public ExceptionComercial(String msg, Parametro parametroException){
        super(formatearMensajeFracaso(msg, parametroException, null));
    }
    
    public ExceptionComercial(String msg, Parametro parametroException, String valorAdicional){
        super(formatearMensajeFracaso(msg, parametroException, valorAdicional));
    }

    public String getIdExcepcion() {
        return idExcepcion;
    }

    public void setIdExcepcion(String idExcepcion) {
        this.idExcepcion = idExcepcion;
    }

    public ParametroErrores getParametroErrores() {
        return parametroErrores;
    }

    public void setParametroErrores(ParametroErrores parametroErrores) {
        this.parametroErrores = parametroErrores;
    }
    
    @Override
    public String toString() {
        String message = getMessage();
        return message==null? "":message;
    }
    
    private static String formatearMensajeFracaso(String mensajeExcepcionSisgeco, Parametro parametroExcepcion, String valorAdicional){
        if(ServicioUsuario.isUsuarioSisgeco()) return mensajeExcepcionSisgeco;
        else{                
        String mensajeFormateado = mensajeExcepcionSisgeco;
        switch (parametroExcepcion) {
            case idException_SOLICITUD_CONVENIO_RECIBOS_PARA_DU:
                String mjeAreemplazar =  Constantes.MENSAJE_GET_INDICAR_DEBE_REGISTRARSE_CONVENIO_DU;
                mensajeFormateado = mensajeExcepcionSisgeco.replace(mjeAreemplazar, Constantes.MENSAJE_SET_INDICAR_DEBE_REGISTRARSE_CONVENIO_DU);                
                break;            
            case idException_SOLICITUD_CONVENIO_CARTERA_SUMINISTRO_NO_PERMITE_ESA_CANTIDAD_RECIBOS:                
                mensajeFormateado = Constantes.MENSAJE_SET_INDICAR_CARTERA_SUMINISTRO_NO_PERMITE_ESA_CANTIDAD_RECIBOS + valorAdicional;
                break;            
            }
            return mensajeFormateado;
        }        
    }
}
