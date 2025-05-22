/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.dao;

import java.util.List;
import org.hibernate.Session;
import pojo.CAS_TableBeanBinding_AccionesBySistemaFechaRegistro;
import pojo.CAS_TableBeanBinding_CargaTrabajoGenerada;
import pojo.TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion;
import pojo.TableBeanBinding_SuministroImpedimento;

/**
 *
 * @author JACOSTA
 */
public interface BeanBindingCASDAOLocal {
    
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado(Session s,Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro,int pagActual, int pagTamanno) throws Exception;
    
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion(Session s,Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro) throws Exception;
    
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(Session s,Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro) throws Exception;
    
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesForAprobar(Session s,String fechaInicio,String fechaFin) throws Exception;
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistro(Session s,int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception;
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroPaginado(Session s,int sistema,String fechaRegistro,int pagActual, int pagTamanno) throws Exception;
    
    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajo(Session s,int sistema,String fechaRegistro) throws Exception;
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccion(Session s,int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception;
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccionPaginado(Session s,int sistema,String fechaRegistro,int codTipoAccion,int pagActual, int pagTamanno) throws Exception;
    
    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajoByAccion(Session s,int sistema,String fechaRegistro,int codTipoAccion) throws Exception;
    
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByNumSuministro(Session s,Long numInscripcion) throws Exception;
    
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(Session s,int idProvincia, int idDistrito, int idCiclo, String codImpedimento) throws Exception;
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccionNoEnviadas(Session s,int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception;
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroNoEnviadas(Session s,int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception;
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaDetalleAccionesEnviar(Session s,String idAccionesEnviar) throws Exception;
}
