/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.entity.TbManzana;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioComplementario;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import pojo.TableBeanBinding_Predio;
import pojo.TableBeanBinding_PredioComplementario;
import pojo.TableBeanBinding_PredioDireccion;
import pojo.TableBeanBinding_PredioTitular;
import pojo.ca_FactibilidadToPredio;
import pojo.ca_TableBeanBinding_PredioPorSuministro;
import pojo.ca_TableBeanBinding_Predio_lote;
import pojo.ca_TableBeanBinding_Predios_x_ViaZona;
import to.TO_Distrito;
import to.TO_Provincia;

/**
 *
 * @author Propietario
 */
public interface AdministrarPredioDAOLocal {

    public boolean registrarPredio(Session s, TbPredio tbPredio, TbPredioComplementario tbPredioComplementario, TbPredioDireccion tbDireccion, TbPredioTitular tbPredioTitular) throws Exception;

    public void actualizarDireccion(Session s, TbPredioDireccion tbDireccion) throws Exception;

    public void actualizarPredioComplementario(Session s, TbPredioComplementario tbPredioComplementario) throws Exception;

    public void actualizarPredio(Session s, TbPredio tbPredio) throws RuntimeException;

    public void actualizarPredioConFactilidad(Session s, long numPredio, long numFactibilidad) throws HibernateException;

    public List<ca_TableBeanBinding_Predios_x_ViaZona> getPrediosxViaZona(Session s, int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception;

    public List<ca_TableBeanBinding_Predios_x_ViaZona> getTodosPredios_Direccion(Session s, int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception;

    public TbPredio buscarPredio_E(Session s, long num_predio) throws RuntimeException;

    public TbPredio buscarPredioxNumFactibilidad(Session s, long numFactibilidad) throws Exception;

    public Long buscarNumPredioPorNumContrato(Session s, long numContrato) throws RuntimeException;

    public boolean verificarPredio_Disponible(Session s, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception;

    public TbPredio buscarPredio(Session s, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws RuntimeException;

    public List<TbPredio> buscarPredioCodiCatastral(Session s, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception;

    public List<TbPredio> buscarPrediobyDireccion(Session s, String direccion) throws Exception;

    public TbPredioComplementario buscarPredioComplementario(Session s, long numPredio) throws Exception;

    public TbPredioDireccion buscarDireccion(Session s, long numPredio) throws Exception;

    public TbPredioTitular buscarPredioTitular(Session s, long numPredio) throws Exception;

    public void actualizarPredioAll(Session s, TbPredio tbPredio, TbPredioComplementario tbPredioComplementario, TbPredioDireccion tbDireccion) throws Exception;

    public List<ca_TableBeanBinding_Predio_lote> getPrediosxLote(Session s, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote) throws Exception;

    public ca_FactibilidadToPredio getPredioFromFactibilidad(Session s, Long numFactibilidad) throws Exception;

    public boolean buscarNumInscripcion_x_NumFactibilidad(Session s, Long numFactibilidad) throws Exception;

    public List<ca_TableBeanBinding_PredioPorSuministro> buscarDireccionbyDireccion(Session s, int idProvincia, int idDistrito, Integer numZona, Integer numVia, String manzana, String lote, String numero) throws Exception;

    public boolean verificarPrediosConNumFactibilidad(Session s, Long numFactibilidad) throws Exception;

    public TbZona buscarTbZona(Session s, Integer numZona) throws Exception;

    public TbVia buscarTbVia(Session s, Integer numVia) throws Exception;

    public TO_Provincia buscarProvincia(Session s, int idProvincia) throws Exception;

    public TO_Distrito buscarDistrito(Session s, int idProvincia, int idDistrito) throws Exception;

    public boolean existeVia(Session s, Integer numVia) throws Exception;

    public boolean existeZona(Session s, Integer numVia) throws Exception;

    public Long registrarPredioSinComplementario(Session s, TbPredio tbPredio, TbPredioDireccion tbPredioDireccion, TbPredioTitular tbPredioTitular) throws Exception;

    public Long actualizarPredioSinComplementario(Session s, TbPredio tbPredio, TbPredioDireccion tbPredioDireccion, TbPredioTitular tbPredioTitular) throws Exception;

    public TableBeanBinding_Predio getTableBeanBinding_Predio(Session s, Long numPredio) throws Exception;

    public TableBeanBinding_PredioTitular getTableBeanBinding_PredioTitular(Session s, Long numPredio) throws Exception;

    public TableBeanBinding_PredioComplementario getTableBeanBinding_PredioComplementario(Session s, Long numPredio) throws Exception;

    public TableBeanBinding_PredioDireccion getTableBeanBinding_PredioDireccion(Session s, Long numPredio) throws Exception;

    public List<TbPredio> buscarPredios_AP_Cat(Session s, Long numPredio, TbManzana manzana, int lote, int sublote, String direccion, int provincia, int distrito,Long numInscripcion) throws Exception;

    public String actualizarPredio(Session s, TbPredio predio, TbPredioComplementario predioComplementario, TbPredioDireccion predioDireccion, TbPredioTitular predioTitular) throws Exception;

    public String buscarSuministro_Predio_AP_Cat(Session s, Long numPredio) throws Exception;
}
