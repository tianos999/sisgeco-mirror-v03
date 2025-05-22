/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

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
import pojo.TableBeanBinding_Predio;
import pojo.TableBeanBinding_PredioComplementario;
import pojo.TableBeanBinding_PredioDireccion;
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
import to.TO_PredioBeanBinding;
import to.TO_Provincia;
import to.TO_ProyectoConexiones;

/**
 *
 * @author cesar
 */
public interface BussinessPredioLocal {

    public boolean registrarPredio(ObjetoRegistrarPredio objetoRegistrarPredio) throws ExceptionAdministrarPredio, Exception;

    public List<ObjetoRegistrarPredio> registrarPredioMasivo(List<ObjetoRegistrarPredio> objetoRegistrarPredios) throws NullPointerException, Exception;

    public boolean evaluarRegistroPredio(ObjetoRegistrarPredio objetoRegistrarPredio) throws NullPointerException, Exception;

    public boolean evaluarRegistroPredioMasivo(List<ObjetoRegistrarPredio> objetoRegistrarPredios) throws NullPointerException, Exception;

    public boolean actualizarPredio(TbPredio tbPredio) throws Exception;

    public boolean actualizarPredioComplementario(TbPredioComplementario tbPredioComplementario) throws Exception;

    public boolean actualizarDireccion(TbPredioDireccion tbDireccion) throws Exception;

    public List<ca_TableBeanBinding_Predios_x_ViaZona> getPrediosxViaZona(int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception;

    public TbPredio buscarPredio(long idPredio) throws Exception;

    public TbPredio buscarPredioxNumFactibilidad(long numFactibilidad) throws Exception;

    public boolean verificarPredio_Disponible(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws HibernateException, Exception;

    public List<TbManzana> getmanzanasbyProviDistriSector(int provincia, int distrito, int sector) throws Exception;

    public TbPredio buscarPredio(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote);

    public List<TbPredio> buscarPredioCodiCatastral(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception;

    public List<TbPredio> buscarPrediobyDireccion(String direccion) throws Exception;

    public TbPredioComplementario buscarPredioComplementario(long numPredio) throws Exception;

    public TbPredioDireccion buscarDireccion(long numPredio) throws Exception;

    public TbPredioTitular buscarPredioTitular(long numPredio) throws Exception;

    public boolean actualizarPredioAll(ObjetoRegistrarPredio objetoRegistrarPredio) throws NullPointerException, Exception;

    public List<ca_TableBeanBinding_Predio_lote> getPrediosxLote(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote) throws Exception;

    public List<ca_TableBeanBinding_Predios_x_ViaZona> getTodosPredios_Direccion(int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception;

    public ca_FactibilidadToPredio getPredioFromFactibilidad(Long numFactibilidad) throws Exception;

    public boolean buscarNumInscripcion_x_NumFactibilidad(Long numFactibilidad) throws Exception;

    public List<ca_TableBeanBinding_PredioPorSuministro> buscarDireccionbyDireccion(int idProvincia, int idDistrito, Integer numZona, Integer numVia, String manzana, String lote, String numero) throws Exception;

    public TO_Provincia buscarProvincia(int idProvincia) throws Exception;

    public TO_Distrito buscarDistrito(int idProvincia, int idDistrito) throws Exception;

    public Long registrarPredioSinComplementario(ObjetoRegistrarPredio objetoRegistrarPredio) throws ExceptionAdministrarPredio, Exception;

    public TableBeanBinding_Predio getTableBeanBinding_Predio(Long numPredio) throws Exception;

    public TableBeanBinding_PredioComplementario getTableBeanBinding_PredioComplementario(Long numPredio) throws Exception;

    public TableBeanBinding_PredioTitular getTableBeanBinding_PredioTitular(Long numPredio) throws Exception;

    public TableBeanBinding_PredioDireccion getTableBeanBinding_PredioDireccion(Long numPredio) throws Exception;

    public TO_PredioBeanBinding getTO_PredioBeanBinding(Long numPredio) throws Exception;

    public List<TbPredio> buscarPredios_AP_Cat(Long numPredio, TbManzana manzana, int lote, int sublote, String direccion, int provincia, int distrito,Long numInscripcion) throws Exception;

    public List<ca_TableBeanBinding_ManzanasBySectorComercial> getManzanasBySectorComercial(int idProvincia, int idDistrito, int idSectorComercial) throws Exception;

    public String actualizarPredio(TbPredio predio, TbPredioComplementario predioComplementario, TbPredioDireccion predioDireccion, TbPredioTitular predioTitular) throws Exception;

    public List<ca_TableBeanBinding_ZonasByProvinciaDistrito> getZonasByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception;

    public List<ca_TableBeanBinding_ViasByProvinciaDistrito> getViasByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception;
    
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception;
    
    public TbProyectoConexiones obtenerProyectoConexionesById(Long idProyectoConexion) throws Exception;
    
    public void guardarProyectoConexiones(TO_ProyectoConexiones toProyectoConexiones) throws Exception ;
    
    public TO_BeneficiarioProyectoConexiones obtenerDatosBeneficiarioProyectoConexiones(Long numPredio) throws Exception;
    
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesDeBeneficiario(String idTipoDocumentoT, String numDocumento, Integer idProvincia, Integer idDistrito) throws Exception;

    public String buscarSuministro_Predio_AP_Cat(Long numPredio) throws Exception;

    public Long buscarNumPredioPorNumContrato(long numContrato) throws Exception;
}
