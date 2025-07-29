/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.business;

import comercial.entity.TbFileExcelPadronMuestreo;
import exceptions.ExceptionAdministrarPadronMuestreo;
import exceptions.ExceptionComercial;
import java.util.HashMap;
import java.util.List;
import pojo.LevantaMuestreoRechazo;
import pojo.me_TableBeanBindingFileExcelAvanceMuestreos;
import pojo.entity.me_TableBeanBinding_EmitirMuestreo;
import pojo.entity.me_TableBeanBinding_Previo_Muestreo;

/**
 *
 * @author jacostap
 */
public interface MuestreoCASBusinessLocal {
    public Long generarMuestreo(int idPeriodoAnio, int idPeriodoMes,int idProvincia,int idDistrito,int idCiclo, HashMap<Long, String> suministrosParaMuestreo,String tipoMuestreo) throws ExceptionComercial, Exception;
    
    public Long buscarIdMuestreoByIdPeriodoAnioMesIdTipoMuestreoT(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String idTipoMuestreoT) throws ExceptionComercial, Exception;
    
    public List<me_TableBeanBinding_Previo_Muestreo> generarPrevioMuestraRepartoRecibosMuestreo(int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception;
    
    public List<me_TableBeanBinding_EmitirMuestreo> emitirMuestreo(Long idMuestreo) throws ExceptionComercial, Exception;
    
    public boolean guardarTbFileExcelPadronMuestreo(TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo)throws Exception;
    
    public List<me_TableBeanBinding_Previo_Muestreo> generarPrevioMuestraPadronLecturasMuestreo(int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception;
    
    public TbFileExcelPadronMuestreo buscarTbFileExcelPadronMuestreo(Long idArchivo) throws Exception;
    
    public LevantaMuestreoRechazo obtenerAvanceMuestreoRechazados(List<me_TableBeanBindingFileExcelAvanceMuestreos> avanceMuestreos) throws ExceptionAdministrarPadronMuestreo;
    
    public void cargarAvanceMuestreoPorArchivoExcel(List<me_TableBeanBindingFileExcelAvanceMuestreos> muestreos, TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo) throws Exception;
}
