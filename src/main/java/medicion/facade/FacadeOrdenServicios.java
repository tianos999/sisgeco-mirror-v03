/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.facade;

import comercial.entity.TbGrupo;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbSecuenciaLectura;
import java.util.List;
import medicion.business.BeanBindingMedicionLocal;
import pojo.TableBeanBinding_SuministrosSinMedidoresCateNoDomestica;
import pojo.me_TableBeanBinding_CicloMedicionAbiertos;
import pojo.me_TableBeanBinding_notificaciones_consumos_altos;
import to.TO_Grupo;

/**
 *
 * @author pablojesus
 */
public class FacadeOrdenServicios implements FacadeOrdenServiciosLocal {

    @Override
    public List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> getListaSuministroSinMedidorCateNoDomestica(Integer idProvincia, Integer idDistrito,int id_ciclo) throws Exception {
        return beanBindingMedicionLocal.getListaSuministroSinMedidorCateNoDomestica(idProvincia, idDistrito,id_ciclo);
    } 

    @Override
    public List<TO_Grupo> listarTbGrupoByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        return this.beanBindingMedicionLocal.listarTbGrupoByProvinciaDistrito(idProvincia, idDistrito);
    }

    @Override
    public List<TbGrupo> listarTbGrupos() throws Exception {
        return this.beanBindingMedicionLocal.listarTbGrupos();
    }

    @Override
    public List<TbRutaLectura> listaRutasLecturas(int idProvincia, int idDistrito) throws Exception {
        return beanBindingMedicionLocal.listaRutasLecturas(idProvincia, idDistrito);
    }

    @Override
    public TbRutaLectura buscarRutaLectura(int numCorrelRuta) throws Exception {
        return beanBindingMedicionLocal.buscarRutaLectura(numCorrelRuta);
    }
    
    @Override
     public Integer cantSecuencia_RutaLectura(int numCorre_RutLect)throws Exception{
        return beanBindingMedicionLocal.cantSecuencia_RutaLectura(numCorre_RutLect);
    }
    
    @Override
    public List<me_TableBeanBinding_CicloMedicionAbiertos> listaCiclosMedicionAbiertos(int idProvincia,int idDistrito)throws Exception{
        return beanBindingMedicionLocal.listaCiclosMedicionAbiertos(idProvincia, idDistrito) ;
    }

    @Override
    public List<me_TableBeanBinding_notificaciones_consumos_altos> listaNotificaciones_Consumos_Altos(String fecha, int idProvincia, int idDistrito, int idCiclo,int idSector, int idManzana) throws Exception {
        return beanBindingMedicionLocal.listaNotificaciones_Consumos_Altos(fecha, idProvincia, idDistrito,idCiclo, idSector, idManzana);
    }
    
    @Override
    public TbSecuenciaLectura buscar_TbSecuenciaLectura(long num_inscripcion) throws Exception {
        return beanBindingMedicionLocal.buscar_TbSecuenciaLectura(num_inscripcion);
    }
    @Override
    public List<TbMedicionCodigos> buscarImpedimentosLecturaMedicion() throws RuntimeException{
        return beanBindingMedicionLocal.buscarImpedimentosLecturaMedicion();
    }
    
    @Override
    public List<TbMedicionCodigos> buscarObservacionesLecturaMedicion() throws RuntimeException{
        return beanBindingMedicionLocal.buscarObservacionesLecturaMedicion();
    }
    
    @Override
    public List<TbMedicionCodigos> buscarTiposLecturaMedicion() throws RuntimeException{
        return beanBindingMedicionLocal.buscarTiposLecturaMedicion();
    }
    //--------------------------------------------------------------------------------------------
    public void setBeanBindingMedicionLocal(BeanBindingMedicionLocal beanBindingMedicionLocal) {
        this.beanBindingMedicionLocal = beanBindingMedicionLocal;
    }

    public BeanBindingMedicionLocal getBeanBindingMedicionLocal() {
        return beanBindingMedicionLocal;
    }
    private BeanBindingMedicionLocal beanBindingMedicionLocal;
}
