/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package incidencias.business;

import comercial.entity.TbIncidencia;
import comercial.entity.TbSeguimientoIncidencia;
import comercial.entity.TbTipoIncidencia;
import java.util.Date;
import java.util.List;
import pojo.AccionIncidencia;
import pojo.DatosDerivarReclamo;
import pojo.Incidencia;
import pojo.ReclamoAtencion;
import to.TO_SeguimientoReclamo;
import pojo.entity.mac_TableBeanBinding_Incidencia;

/**
 *
 * @author aandres
 */
public interface IncidenciasBusinessLocal {
    
    public void registrarIncidencia(TbIncidencia tbIncidencia) throws Exception;

    public Incidencia buscarDatosIncidencia(long numIncidencia) throws Exception;

    public TbSeguimientoIncidencia registrarAccionIncidencia(AccionIncidencia accionIncidencia) throws Exception;
    
    public List<Incidencia> obtenerIncidenciasPorRangoFechas(Date fechaInicio, Date fechaFin) throws Exception;
    
    public List<TbSeguimientoIncidencia> getAccionesPorIncidencia(Long numIncidencia) throws Exception;
    
    public List<TbTipoIncidencia> getListaIncidenciasPorTipo(String idTipoIncidenciaT) throws Exception;
    
    public ReclamoAtencion buscarDatosIncidenciaParaDerivar(int idArea, long numProblema);
    
    public TbSeguimientoIncidencia derivarIncidencia(DatosDerivarReclamo ddr) throws Exception;
    
    public TO_SeguimientoReclamo buscarSeguimientoIncidencia(long numIncidencia);
    
    public List<mac_TableBeanBinding_Incidencia> buscarIncidencia(Integer idProvincia, Integer idDistrito, String idEstadoAtencion);
    
    public TbTipoIncidencia buscarTbTipoIncidencia(Integer idCorrTipoIncidencia);

}
