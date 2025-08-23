package cas.business;

import comercial.entity.TbResultados;
import exceptions.ExceptionAdministrarResultadoAcciones;
import java.util.List;
import pojo.CAS_TableBeanBindingFileExcelResultadoAcciones;
import pojo.LevantaResultadoAccionesRechazo;

/**
 *
 * @author jacostap
 */
public interface ResultadoAccionesBusinessLocal {
    public LevantaResultadoAccionesRechazo obtenerAvanceResultadoAccionesRechazadas(List<CAS_TableBeanBindingFileExcelResultadoAcciones> resultadoAcciones) throws ExceptionAdministrarResultadoAcciones;
    
    public void cargarAvanceResultadoAccionesPorArchivoExcel(List<CAS_TableBeanBindingFileExcelResultadoAcciones> acciones) throws Exception;
    
    public void actualizarTbResultados(TbResultados tbResultados) throws Exception;
}
