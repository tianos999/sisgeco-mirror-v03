/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package incidencias.facade;

import comercial.entity.TbIncidencia;
import comercial.entity.TbSeguimientoIncidencia;
import comercial.entity.TbTipoIncidencia;
import java.util.Date;
import java.util.List;
import pojo.AccionIncidencia;
import pojo.Incidencia;

/**
 *
 * @author aandres
 */
public interface IncidenciasFacadeLocal {
    
    public void registrarIncidencia(TbIncidencia tbIncidencia) throws Exception;
    
    public List<TbTipoIncidencia> getListaIncidenciasPorTipo(String idTipoIncidenciaT) throws Exception;

    public Incidencia buscarDatosIncidencia(long numIncidencia) throws Exception;

    public TbSeguimientoIncidencia registrarAccionIncidencia(AccionIncidencia accionIncidencia) throws Exception;

    public List<Incidencia> obtenerIncidenciasPorRangoFechas(Date fechaInicio, Date fechaFin) throws Exception;
    
    public List<TbSeguimientoIncidencia> getAccionesPorIncidencia(Long numIncidencia) throws Exception;
    
    public TbTipoIncidencia buscarTbTipoIncidencia(Integer idCorrTipoIncidencia);
}
