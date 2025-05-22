/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.dao;

import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAmbitoTarifarioCategoria;
import comercial.entity.TbAmbitoTarifarioCategoriaVolumenesAsignados;
import comercial.entity.TbAmbitoTarifarioTarifa;
import comercial.entity.TbAsientosInterface;
import comercial.entity.TbBanco;
import comercial.entity.TbBancoEmpresa;
import comercial.entity.TbBancoEmpresaCuentaCorriente;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbConceptos;
import comercial.entity.TbDistritoAmbitoTarifario;
import comercial.entity.TbParametros;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import java.util.List;
import org.hibernate.Session;
import pojo.AmbitoTarifarioCategoriaVolumenesAsignados_TO;
import pojo.ImporteGeneradosConsumoCategoria;
import pojo.ImporteGeneradosSuministro;
import to.ResponseAfiliaciacionVisanet;
import to.TO_AmbitoTarifario;
import to.TO_AmbitoTarifarioCategoria;
import to.TO_AmbitoTarifarioCategoriaVolumenesAsignados;
import to.TO_AmbitoTarifarioTarifa;

public interface AdministrarTablasDAOLocal {

    public boolean eliminarCategoria(Session s, long tbCategoria) throws Exception;

    public List<TbCategoria> obtenerTodasCategoria(Session s) throws RuntimeException;

    public TbCategoria buscarTbCategoria(Session s, long idCategoria) throws RuntimeException;

    public boolean buscarCategoriaPorDescripcion(Session s, String descripcion) throws Exception;

    public List<TbAmbitoTarifario> obtenerTodosAmbitosTarifarios(Session s) throws RuntimeException;

    public TbAmbitoTarifario buscarAmbitoTarifario(Session s, long idAmbitoTarifario) throws RuntimeException;

    public List<TbAmbitoTarifarioCategoria> buscarAmbTarifarioCatPorAmbTarifario(Session s, long idAmbitoTarifario) throws Exception;

    public List<TbAmbitoTarifarioTarifa> buscarAmbTarifarioTarifPorAmbTarifarioCat(Session s, long idAmbitoTarifarioCat) throws Exception;

    public TbAmbitoTarifarioCategoria buscarAmbitoTarifarioCategoria(Session s, long idAmbitoTarifarioCategoria) throws RuntimeException;

    public TbAmbitoTarifarioTarifa buscarAmbTarifarioTarifa(Session s, long idAmbitoTarifarioTarifa) throws RuntimeException;

    public boolean guardarActualizarAmbitoTarifario(Session s, TO_AmbitoTarifario to_AmbitoTarifario, boolean isNuevo) throws Exception;

    public void actualizarAmbitoTarifarioCategoria(Session s, TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados, int volumenMinimo) throws RuntimeException;

    public void guardarAmbitoTarifarioCategoria(Session s, TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados, int volumenMinimo) throws RuntimeException;

    public boolean eliminarAmbitoTarifarioCategoria(Session s, long idAmbitoTarifarioCategoria) throws Exception;

    public boolean guardaDistritoAmbitoTarifario(Session s, TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception;

    public TbAmbitoTarifario buscaDistritoAmbitoTarifario(Session s, int idProvincia, int idDistrito) throws Exception;

    public boolean modificaDistritoAmbitoTarifario(Session s, int idProvincia, int idDistrito, long nuevoidAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception;

    public void guardarParametro(Session s, TbParametros tbParametros) throws Exception;

    public List<TbConceptos> buscarTodosTbConceptos(Session session) throws RuntimeException;

    public TbConceptos buscarTbConceptos(Session session, Long idConcepto) throws RuntimeException;

    public void actualizarTbConceptos(Session session, TbConceptos tbConceptos) throws RuntimeException;

    public void registrarTbConceptos(Session session, TbConceptos tbConceptos) throws RuntimeException;

    public void eliminarTbConceptos(Session session, TbConceptos tbConceptos) throws RuntimeException;

    public void actualizarParametro(Session s, TbParametros tbParametros) throws Exception;

    public void eliminarParametro(Session s, TbParametros tbParametros) throws Exception;

    public TbParametros obtenerParametro(Session s, String id);

    public List<TbParametros> obtenerListaParametros(Session s);

    public TbPeriodoEstadoDistrito buscarPeriodoEstado(Session s, int id_provincia, int id_distrito, int id_ciclo, int anio, int mes) throws Exception;

    public List<AmbitoTarifarioCategoriaVolumenesAsignados_TO> buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(Session s, int id_provincia, int id_distrito, int id_corr_categoria) throws RuntimeException;

    public void registrarCategoria(Session s, TbCategoria tbCategoria) throws RuntimeException;

    public void actualizarCategoria(Session s, TbCategoria tbCategoria) throws RuntimeException;

    public void registrarAmbitoTarifario(Session s, TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException;

    public void actualizarAmbitoTarifario(Session s, TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException;

    public void actualizarAmbitoTarifarioCategoria(Session s, TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria) throws RuntimeException;

    public TbAmbitoTarifarioCategoriaVolumenesAsignados buscarAmbitoTarifarioCategoriaVolumenesAsignados(Session s, long idCorrCategoriaVolumenAsignado) throws RuntimeException;
    
    public List<TbBanco> buscarTodosTbBanco(Session s)throws RuntimeException;
    
    public List<TbBancoEmpresa> buscarTodosTbBancoEmpresa(Session s) throws RuntimeException;
    
    public List<TbAsientosInterface> buscarConceptosAsientos(Session s,long idConcepto) throws Exception;
    
    public void guardarConceptosAsientos(Session s,List<TbAsientosInterface> listaTbAsientosInterface) throws Exception;

    public List<TbCargosSuministro> buscarTbCargosSuministro(Session s, Long numInscripcion)throws Exception;

    public TbCargosSuministro buscarTbCargo(Session s, Long idCargo)throws Exception;

    public void eliminarCargo(Session s, Long idCargo, String observacion)throws Exception;
    
    public ImporteGeneradosConsumoCategoria calcularImporteConsumoByProvinciaDistritoCategoria(int consumo, int idProvincia,int idDistrito,int idCategoria) throws Exception;
    
    public List<ImporteGeneradosSuministro> calcularImporteConsumoSuministro(int consumo, long num_inscripcion) throws Exception;
    
    public TbPeriodo obtenerPeriodo(Session s,int anio, int mes) throws Exception;
    
    public List<TbBancoEmpresaCuentaCorriente> buscarTodosTbBancoEmpresaCuentaCorriente(Session s);

    public String enviarPeticionQR(Session s, Integer mes, Integer anio, String fechaEmision, Integer cantidad) throws Exception;
    
    public Boolean actualizarAfiliacionesPagoProgramado(Session s) throws Exception;
    
    public Boolean creacionCargosPagoProgramado(Session s) throws Exception;
    
    public String procesarRespuestaQR(Session s, String idProceso) throws Exception;
    
    public ResponseAfiliaciacionVisanet afiliarConTokenPagoProgramado(Session s) throws Exception;
    
    public String obtenerLibreriaJSVisa(Session s) throws Exception;

}
