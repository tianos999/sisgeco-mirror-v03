/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import comercial.entity.TbQueja;
import comercial.helper.Parametro;
import java.util.Date;
import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author USUARIO
 */
public class TextoProcesoQueja {
        
    //ID TIPO FINALIZACION: 1
    public static String quejaFinalizadaPorRefacturacion(TbQueja tbQueja, TbUsuario tbUsuario, String recibosRefacturados, String tipoRefacturacion, String numDocumentoFinalizacion, String fecha){
        
       Long numQueja=tbQueja.getIdCorrQueja();
       Long numProblemaReclamo=tbQueja.getIdCorrProblemaReclamo();
       String problemaReclamo = (tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_PROBLEMA.getVal()) ?"PROBLEMA":"RECLAMO") + " Nro " +  numProblemaReclamo;
       return "QUEJA Nro " +numQueja + " DE " + problemaReclamo +  " FINALIZÓ POR " + tipoRefacturacion + " Nro "+ numDocumentoFinalizacion +" DE RECIBOS" + recibosRefacturados + "EL DIA "+ fecha + " POR USUARIO " + tbUsuario.getIdUsuario() + " - "+ tbUsuario.getNombreCalculado();
    }
    
    //ID TIPO FINALIZACION: 2
    public static String quejaFinalizadaPorResolucionSunassNoFundado(TbQueja tbQueja, TbUsuario tbUsuario, String numDocumentoFinalizacion, String fecha){
        
       Long numQueja=tbQueja.getIdCorrQueja();
       Long numProblemaReclamo=tbQueja.getIdCorrProblemaReclamo();
       String problemaReclamo = (tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_PROBLEMA.getVal()) ?"PROBLEMA":"RECLAMO") + " Nro " +  numProblemaReclamo;
       return "QUEJA Nro " +numQueja + " DE " + problemaReclamo + " FINALIZÓ POR RESOLUCIÓN SUNASS NO FUNDADO Nro " + numDocumentoFinalizacion+ " EL DÍA "+ fecha + " REGISTRADO POR USUARIO " + tbUsuario.getIdUsuario() + " - "+ tbUsuario.getNombreCalculado();
    }                   
    
    public static String descripcionQuejaFinalizada(Parametro tipoFinalizacionQueja, TbQueja tbQueja, TbUsuario tbUsuario, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucionAux, Date fecha){
        
        String descripcion; 
        String fechaProceso = Fecha.cambiarFormatoInmediato(fecha, "dd/MM/yyyy hh:mm:ss a");        
        switch(tipoFinalizacionQueja){
            case IdTipoFinalizacionQuejaT_REFACTURACION: 
                descripcion = quejaFinalizadaPorRefacturacion(tbQueja, tbUsuario, recibosRefacturados, Parametro.IdTipoFinalizacionQuejaT_REFACTURACION.getDescripcion(), numDocumentoFinalizacion, fechaProceso); break;                        
            case IdTipoFinalizacionQuejaT_RESOLUCION_SUNASS_NO_FUNDADO:
                descripcion = quejaFinalizadaPorResolucionSunassNoFundado(tbQueja, tbUsuario, numDocumentoFinalizacion, fechaProceso); break;            
            default:                
                descripcion = "NO EXISTE TIPO DE FINALIZACION.";
        }        
        return descripcion;
    }               
}
