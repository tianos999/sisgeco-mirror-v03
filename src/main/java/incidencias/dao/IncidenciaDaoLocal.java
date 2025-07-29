/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package incidencias.dao;

import comercial.entity.TbIncidencia;
import comercial.entity.TbSeguimientoIncidencia;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import pojo.Incidencia;
import pojo.entity.mac_TableBeanBinding_Incidencia;

/**
 *
 * @author aandres
 */
public interface IncidenciaDaoLocal {

    public void registrarIncidencia(Session s, TbIncidencia tbIncidencia);
    
    public void derivarIncidencia(Session s, TbSeguimientoIncidencia tbSeguimientoIncidencia);

    public void registrarAccionIncidencia(Session s, TbSeguimientoIncidencia tbSeguimientoIncidencia);

    public List<Incidencia> obtenerIncidenciasPorRangoFechas(Session s, Date fechaInicio, Date fechaFin);
    
    public List<mac_TableBeanBinding_Incidencia> buscarIncidencia(Session s, Integer idProvincia, Integer idDistrito, String idEstadoAtencion) ;
}
