
/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import exceptions.ExceptionAdministrarSolicitudes;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
import pojo.DataReclamoEmailConfirmacion;
import pojo.DataSolicitudImpugnacion;
import pojo.DataSolicitudServicioWeb;
import pojo.DataSuministroClienteOficinaVirtual;
import pojo.DataSuministroFactibilidad;
import pojo.DataSuministroReclamo;
import pojo.RespuestaData;
import pojo.SolicitudServicioConfirmacionRespuesta;

/**
 *
 * @author cesar
 */
public interface RegistroSolicitudesLocal {

    public void registrarSolicitudServicioFact(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception;
    
    public void registrarSolicitudServicioConfirmación(SolicitudServicioConfirmacionRespuesta solicitudServicioConfirmacionRespuesta) throws Exception;

    public void registrarSolicitudServicioColateral(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception;

    public void registrarSolicitudServicioSinCosto(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception;

    public void registrarSolicitudServicioConCosto(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception;

    public void registrarSolicitudServicioCambioTitular(ObjetoRegistrarSolicitudServicio orss) throws Exception;
    
    public void registrarSolicitudConvenio(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception;
    
    public void registrarSolicitudServicioReclamo(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception;
    
    public void registrarSolicitudServicioFactibilidad(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception;
    
    public void registrarSolicitudServicioImpugnacion(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception;
    
    public RespuestaData confirmarSolicitudConvenio(String tokenParaAfiliacion) throws ExceptionAdministrarSolicitudes, Exception;
    
    public DataSuministroReclamo confirmarSolicitudReclamo(String tokenParaAfiliacion) throws ExceptionAdministrarSolicitudes, Exception;        
    
    public DataReclamoEmailConfirmacion confirmarEmailReclamo(String tokenParaAfiliacion) throws ExceptionAdministrarSolicitudes, Exception;        

    public DataSuministroFactibilidad confirmarSolicitudFactibilidad(String tokenParaAfiliacion) throws ExceptionAdministrarSolicitudes, Exception;        
    
    public DataSolicitudImpugnacion confirmarSolicitudImpugnacion(String tokenParaAfiliacion) throws ExceptionAdministrarSolicitudes, Exception;
    
    public DataSolicitudServicioWeb confirmarSolicitudServicioWeb(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception;
    
    public DataSuministroClienteOficinaVirtual confirmarRegistroClienteOficinaVirtual(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception;
}
