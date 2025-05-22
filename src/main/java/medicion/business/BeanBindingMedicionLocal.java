/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.business;

import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbSecuenciaLectura;
import java.util.List;
import pojo.TableBeanBinding_SuministrosSinMedidoresCateNoDomestica;
import pojo.me_TableBeanBinding_CicloMedicionAbiertos;
import pojo.me_TableBeanBinding_notificaciones_consumos_altos;
import to.TO_Grupo;

/**
 *
 * @author pablojesus
 */
public interface BeanBindingMedicionLocal {

    public List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> getListaSuministroSinMedidorCateNoDomestica(Integer idProvincia, Integer idDistrito,int id_ciclo) throws Exception;
 
    public List<TO_Grupo> listarTbGrupoByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception;

    public List<TbGrupo> listarTbGrupos() throws Exception;

    public List<TbRutaLectura> listaRutasLecturas(int idProvincia, int idDistrito) throws Exception;

    public TbRutaLectura buscarRutaLectura(int numCorrelRuta) throws RuntimeException;
    
    public TbCicloMedicion buscarCicloMedicion(TbCicloMedicionPK tbCicloMedicionPK) throws RuntimeException;

    public Integer cantSecuencia_RutaLectura(int numCorre_RutLect) throws Exception;

    public List<me_TableBeanBinding_CicloMedicionAbiertos> listaCiclosMedicionAbiertos(int idProvincia, int idDistrito) throws Exception;

    public List<me_TableBeanBinding_notificaciones_consumos_altos> listaNotificaciones_Consumos_Altos(String fecha, int idProvincia, int idDistrito,int idCiclo, int idSector, int idManzana) throws Exception;
    
    public TbSecuenciaLectura buscar_TbSecuenciaLectura(long num_inscripcion) throws Exception ;
    
    public List<TbMedicionCodigos> buscarImpedimentosLecturaMedicion() throws RuntimeException;
    
    public List<TbMedicionCodigos> buscarObservacionesLecturaMedicion() throws RuntimeException;
    
    public List<TbMedicionCodigos> buscarTiposLecturaMedicion() throws RuntimeException;
}
