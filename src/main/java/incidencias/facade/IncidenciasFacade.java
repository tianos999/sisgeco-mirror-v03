package incidencias.facade;

import comercial.entity.TbIncidencia;
import comercial.entity.TbSeguimientoIncidencia;
import comercial.entity.TbTipoIncidencia;
import incidencias.business.IncidenciasBusinessLocal;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.AccionIncidencia;
import pojo.Incidencia;

/**
 *
 * @author aandres
 */

@Service("incidenciasFacade")
public class IncidenciasFacade implements IncidenciasFacadeLocal {
	
	private static final long serialVersionUID = 1L;
	
	@Autowired
    private IncidenciasBusinessLocal incidenciasBusinessLocal;

    @Override
    public List<TbTipoIncidencia> getListaIncidenciasPorTipo(String idTipoIncidenciaT) throws Exception {
        return incidenciasBusinessLocal.getListaIncidenciasPorTipo(idTipoIncidenciaT);
    }

    @Override
    public void registrarIncidencia(TbIncidencia tbIncidencia) throws Exception {
        this.incidenciasBusinessLocal.registrarIncidencia(tbIncidencia);
    }

    @Override
    public Incidencia buscarDatosIncidencia(long numIncidencia) throws Exception {
        return this.incidenciasBusinessLocal.buscarDatosIncidencia(numIncidencia);
    }

    @Override
    public TbSeguimientoIncidencia registrarAccionIncidencia(AccionIncidencia accionIncidencia) throws Exception {
        return incidenciasBusinessLocal.registrarAccionIncidencia(accionIncidencia);
    }

    @Override
    public List<Incidencia> obtenerIncidenciasPorRangoFechas(Date fechaInicio, Date fechaFin) throws Exception {
        return incidenciasBusinessLocal.obtenerIncidenciasPorRangoFechas(fechaInicio, fechaFin);
    }

    @Override
    public List<TbSeguimientoIncidencia> getAccionesPorIncidencia(Long numIncidencia) throws Exception {
        return incidenciasBusinessLocal.getAccionesPorIncidencia(numIncidencia);    
    }
    
    @Override
    public TbTipoIncidencia buscarTbTipoIncidencia(Integer idCorrTipoIncidencia){
        return incidenciasBusinessLocal.buscarTbTipoIncidencia(idCorrTipoIncidencia);
    }
}
