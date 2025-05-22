/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.facade;

import catastro.business.BussinessPredioLocal;
import catastro.recurso.ObjetoRegistrarPredio;
import comercial.entity.TbManzana;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioComplementario;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbProyectoConexiones;
import exceptions.ExceptionAdministrarPredio;
import java.util.List;
import org.hibernate.HibernateException;
import pojo.TableBeanBinding_PredioTitular;
import pojo.ca_FactibilidadToPredio;
import pojo.ca_TableBeanBinding_ManzanasBySectorComercial;
import pojo.ca_TableBeanBinding_PredioPorSuministro;
import pojo.ca_TableBeanBinding_Predio_lote;
import pojo.ca_TableBeanBinding_Predios_x_ViaZona;
import pojo.ca_TableBeanBinding_ViasByProvinciaDistrito;
import pojo.ca_TableBeanBinding_ZonasByProvinciaDistrito;
import to.TO_BeneficiarioProyectoConexiones;
import to.TO_Distrito;
import to.TO_Provincia;
import to.TO_ProyectoConexiones;

/**
 *
 * @author cesar
 */
public class FacadePredio implements FacadePredioLocal {

    public FacadePredio() {
    }
    /***************************************************************************/
    private BussinessPredioLocal bussinessPredioLocal;

    public void setBussinessPredioLocal(BussinessPredioLocal bussinessPredioLocal) {
        this.bussinessPredioLocal = bussinessPredioLocal;
    }

    public BussinessPredioLocal getBussinessPredioLocal() {
        return bussinessPredioLocal;
    }

    /***************************************************************************/
    @Override
    public boolean registrarPredio(ObjetoRegistrarPredio objetoRegistrarPredio) throws ExceptionAdministrarPredio, Exception {
        return bussinessPredioLocal.registrarPredio(objetoRegistrarPredio);
    }

    @Override
    public List<ObjetoRegistrarPredio> registrarPredioMasivo(List<ObjetoRegistrarPredio> objetoRegistrarPredios) throws NullPointerException, Exception {
        return bussinessPredioLocal.registrarPredioMasivo(objetoRegistrarPredios);
    }

    @Override
    public boolean actualizarPredio(TbPredio tbPredio) throws Exception {
        return bussinessPredioLocal.actualizarPredio(tbPredio);
    }

    @Override
    public boolean actualizarPredioComplementario(TbPredioComplementario tbPredioComplementario) throws Exception {
        return bussinessPredioLocal.actualizarPredioComplementario(tbPredioComplementario);
    }

    @Override
    public boolean actualizarDireccion(TbPredioDireccion tbDireccion) throws Exception {
        return bussinessPredioLocal.actualizarDireccion(tbDireccion);
    }

    @Override
    public List<ca_TableBeanBinding_Predios_x_ViaZona> buscaPredioPorDireccion(int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception {
        return bussinessPredioLocal.getPrediosxViaZona(id_provincia, id_distrito, num_via, num_zona, id_manzana, id_lote, id_subLote);
    }

    @Override
    public TbPredio buscarPredio(long idPredio) throws HibernateException, Exception {
        return bussinessPredioLocal.buscarPredio(idPredio);
    }

    @Override
    public TbPredio buscarPredioxNumFactibilidad(long numFactibilidad) throws Exception {
        return bussinessPredioLocal.buscarPredioxNumFactibilidad(numFactibilidad);
    }

    @Override
    public boolean verificarPredio_Disponible(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws HibernateException, Exception {
        return bussinessPredioLocal.verificarPredio_Disponible(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    @Override
    public List<TbManzana> getmanzanasbyProviDistriSector(int provincia, int distrito, int sector) throws Exception {
        return bussinessPredioLocal.getmanzanasbyProviDistriSector(provincia, distrito, sector);
    }

    @Override
    public TbPredio buscarPredio(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) {
        return bussinessPredioLocal.buscarPredio(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    @Override
    public List<TbPredio> buscarPredioCodiCatastral(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        return this.bussinessPredioLocal.buscarPredioCodiCatastral(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    @Override
    public List<TbPredio> buscarPrediobyDireccion(String direccion) throws Exception {
        return this.bussinessPredioLocal.buscarPrediobyDireccion(direccion);
    }

    @Override
    public TbPredioComplementario buscarPredioComplementario(long numPredio) throws Exception {
        return this.bussinessPredioLocal.buscarPredioComplementario(numPredio);
    }

    @Override
    public TbPredioDireccion buscarDireccion(long numPredio) throws Exception {
        return this.bussinessPredioLocal.buscarDireccion(numPredio);
    }

    @Override
    public TbPredioTitular buscarPredioTitular(long numPredio) throws Exception {
        return this.bussinessPredioLocal.buscarPredioTitular(numPredio);
    }

    @Override
    public boolean actualizarPredioAll(ObjetoRegistrarPredio objetoRegistrarPredio) throws NullPointerException, Exception {
        return this.bussinessPredioLocal.actualizarPredioAll(objetoRegistrarPredio);
    }

    @Override
    public List<ca_TableBeanBinding_Predio_lote> getPrediosxLote(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote) throws HibernateException, Exception {
        return bussinessPredioLocal.getPrediosxLote(id_provincia, id_distrito, id_sector, id_manzana, id_lote);
    }

    @Override
    public List<ca_TableBeanBinding_Predios_x_ViaZona> getTodosPredios_Direccion(int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception {
        return bussinessPredioLocal.getTodosPredios_Direccion(id_provincia, id_distrito, num_via, num_zona, id_manzana, id_lote, id_subLote);
    }

    @Override
    public ca_FactibilidadToPredio getPredioFromFactibilidad(Long numFactibilidad) throws Exception {
        return bussinessPredioLocal.getPredioFromFactibilidad(numFactibilidad);
    }

    @Override
    public boolean buscarNumInscripcion_x_NumFactibilidad(Long numFactibilidad) throws Exception {
        return bussinessPredioLocal.buscarNumInscripcion_x_NumFactibilidad(numFactibilidad);
    }

    @Override
    public List<ca_TableBeanBinding_PredioPorSuministro> buscarDireccionbyDireccion(int idProvincia, int idDistrito, Integer numZona, Integer numVia, String manzana, String lote, String numero) throws Exception {
        return bussinessPredioLocal.buscarDireccionbyDireccion(idProvincia, idDistrito, numZona, numVia, manzana, lote, numero);
    }

    @Override
    public List<TbPredio> buscarPredios_AP_Cat(Long numPredio, TbManzana manzana, int lote, int sublote, String direccion, int provincia, int distrito,Long numInscripcion) throws Exception {
        return bussinessPredioLocal.buscarPredios_AP_Cat(numPredio, manzana, lote, sublote, direccion, provincia, distrito,numInscripcion);
    }

    @Override
    public TableBeanBinding_PredioTitular getTableBeanBinding_PredioTitular(Long numPredio) throws Exception {
        return bussinessPredioLocal.getTableBeanBinding_PredioTitular(numPredio);
    }

    @Override
    public List<ca_TableBeanBinding_ManzanasBySectorComercial> getManzanasBySectorComercial(int idProvincia, int idDistrito, int idSectorComercial) throws Exception {
        return bussinessPredioLocal.getManzanasBySectorComercial(idProvincia, idDistrito, idSectorComercial);
    }

    @Override
    public String actualizarPredio(TbPredio predio, TbPredioComplementario predioComplementario, TbPredioDireccion predioDireccion, TbPredioTitular predioTitular) throws Exception {
        return bussinessPredioLocal.actualizarPredio(predio, predioComplementario, predioDireccion, predioTitular);
    }

    @Override
    public List<ca_TableBeanBinding_ZonasByProvinciaDistrito> getZonasByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        return bussinessPredioLocal.getZonasByProvinciaDistrito(idProvincia, idDistrito);
    }

    @Override
    public List<ca_TableBeanBinding_ViasByProvinciaDistrito> getViasByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        return bussinessPredioLocal.getViasByProvinciaDistrito(idProvincia, idDistrito);
    }
    
    @Override
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        return bussinessPredioLocal.obtenerProyectoConexionesByProvinciaDistrito(idProvincia, idDistrito);
    }
    
    @Override
    public TbProyectoConexiones obtenerProyectoConexionesById(Long idProyectoConexion) throws Exception{
        return bussinessPredioLocal.obtenerProyectoConexionesById(idProyectoConexion);
    }
    
    @Override
    public void guardarProyectoConexiones(TO_ProyectoConexiones toProyectoConexiones) throws Exception {
        bussinessPredioLocal.guardarProyectoConexiones(toProyectoConexiones);
    }
    
    @Override
    public TO_BeneficiarioProyectoConexiones obtenerDatosBeneficiarioProyectoConexiones(Long numPredio) throws Exception{
        return bussinessPredioLocal.obtenerDatosBeneficiarioProyectoConexiones(numPredio);
    }
    
    @Override
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesDeBeneficiario(String idTipoDocumentoT, String numDocumento, Integer idProvincia, Integer idDistrito) throws Exception{
        return bussinessPredioLocal.obtenerProyectoConexionesDeBeneficiario(idTipoDocumentoT, numDocumento, idProvincia, idDistrito);
    }

    @Override
    public String buscarSuministro_Predio_AP_Cat(Long numPredio) throws Exception {
        return bussinessPredioLocal.buscarSuministro_Predio_AP_Cat(numPredio);
    }

    @Override
    public TO_Provincia buscarProvincia(int idProvincia) throws Exception {
        return this.bussinessPredioLocal.buscarProvincia(idProvincia);
    }

    @Override
    public TO_Distrito buscarDistrito(int idProvincia, int idDistrito) throws Exception {
        return this.bussinessPredioLocal.buscarDistrito(idProvincia, idDistrito);
    }
}
