/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package incidencias.delegate;

import comercial.entity.TbIncidencia;
import comercial.entity.TbSeguimientoIncidencia;
import comercial.entity.TbTipoIncidencia;
import incidencias.facade.IncidenciasFacadeLocal;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.AccionIncidencia;
import pojo.Incidencia;

/**
 *
 * @author aandres
 */
public class DelegateIncidencias {

    @Autowired
    private IncidenciasFacadeLocal incidenciasFacadeLocal;

    public List<TbTipoIncidencia> getListaIncidenciasPorTipo(String idTipoIncidenciaT) throws Exception {
        return incidenciasFacadeLocal.getListaIncidenciasPorTipo(idTipoIncidenciaT);
    }

    public void registrarIncidencia(TbIncidencia tbIncidencia) throws Exception {
        incidenciasFacadeLocal.registrarIncidencia(tbIncidencia);
    }

    public Incidencia buscarDatosIncidencia(long numIncidencia) throws Exception {
        return incidenciasFacadeLocal.buscarDatosIncidencia(numIncidencia);
    }

    public TbSeguimientoIncidencia registrarAccionIncidencia(AccionIncidencia accionIncidencia) throws Exception {
        return incidenciasFacadeLocal.registrarAccionIncidencia(accionIncidencia);
    }

    public List<Incidencia> obtenerIncidenciasPorRangoFechas(Date fechaInicio, Date fechaFin) throws Exception {
        return incidenciasFacadeLocal.obtenerIncidenciasPorRangoFechas(fechaInicio, fechaFin);
    }

    public List<TbSeguimientoIncidencia> getAccionesPorIncidencia(Long numIncidencia) throws Exception {
        return incidenciasFacadeLocal.getAccionesPorIncidencia(numIncidencia);
    }
    
    public TbTipoIncidencia buscarTbTipoIncidencia(Integer idCorrTipoIncidencia){
        return incidenciasFacadeLocal.buscarTbTipoIncidencia(idCorrTipoIncidencia);
    }
}
