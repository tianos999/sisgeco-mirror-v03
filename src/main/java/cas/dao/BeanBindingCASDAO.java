/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import pojo.CAS_TableBeanBinding_AccionesBySistemaFechaRegistro;
import pojo.CAS_TableBeanBinding_CargaTrabajoGenerada;
import pojo.TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion;
import pojo.TableBeanBinding_SuministroImpedimento;

/**
 *
 * @author JACOSTA
 */
public class BeanBindingCASDAO  implements BeanBindingCASDAOLocal{
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado(Session s,Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro,int pagActual, int pagTamanno) throws Exception {
        List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
        try{
            Query consulta = s.getNamedQuery("TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado")
                    .setLong(0, numInscripcion).setInteger(1, codTipoAccion).setInteger(2, codSistema).setString(3, fechaRegistro).setInteger(4, pagTamanno).setInteger(5, (pagActual * pagTamanno));
            if(consulta != null){
                lista = consulta.list();
            }            
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion(Session s,Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro) throws Exception {
        List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
        try{
            Query consulta = s.getNamedQuery("TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion")
                    .setLong(0, numInscripcion).setInteger(1, codTipoAccion).setInteger(2, codSistema).setString(3, fechaRegistro);
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(Session s,Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro) throws Exception {
        List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
        try{
            Query consulta = s.getNamedQuery("TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesForAnular")
                    .setLong(0, numInscripcion).setInteger(1, codTipoAccion).setInteger(2, codSistema).setString(3, fechaRegistro);
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesForAprobar(Session s,String fechaInicio,String fechaFin) throws Exception {
        List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
        try{            
            Query consulta = s.getNamedQuery("TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesForAprobar")
                    .setString(0, fechaInicio).setString(1, fechaFin);
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistro(Session s,int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception {
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
        try{            
            Query consulta = s.getNamedQuery("CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistro")
                    .setInteger(0, sistema).setString(1, fechaRegistro)
                    .setInteger(2, idProvincia).setInteger(3, idDistrito)
                    .setInteger(4, idCiclo).setString(5, idTipoService);
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroPaginado(Session s,int sistema,String fechaRegistro,int pagActual, int pagTamanno) throws Exception {
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
        try{            
            Query consulta = s.getNamedQuery("CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroPaginado")
                    .setInteger(0, sistema).setString(1, fechaRegistro).setInteger(2, pagTamanno).setInteger(3, (pagActual * pagTamanno));
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    @Override
    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajo(Session s,int sistema,String fechaRegistro) throws Exception {
        List<CAS_TableBeanBinding_CargaTrabajoGenerada> lista = null;
        try{            
            Query consulta = s.getNamedQuery("CAS_TableBeanBinding_CargaTrabajoGenerada.getCargaTrabajo")
                    .setInteger(0, sistema).setString(1, fechaRegistro);
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccion(Session s,int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception {
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
        try{            
            Query consulta = s.getNamedQuery("CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroAccion")
                    .setInteger(0, sistema).setString(1, fechaRegistro).setInteger(2, codTipoAccion)
                    .setInteger(3, idProvincia).setInteger(4, idDistrito).setInteger(5, idCiclo)
                    .setString(6, idTipoService);
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccionPaginado(Session s,int sistema,String fechaRegistro,int codTipoAccion,int pagActual, int pagTamanno) throws Exception {
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
        try{            
            Query consulta = s.getNamedQuery("CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroAccionPaginado")
                    .setInteger(0, sistema).setString(1, fechaRegistro).setInteger(2, codTipoAccion).setInteger(3, pagTamanno).setInteger(4, (pagActual * pagTamanno));
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    @Override
    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajoByAccion(Session s,int sistema,String fechaRegistro,int codTipoAccion) throws Exception {
        List<CAS_TableBeanBinding_CargaTrabajoGenerada> lista = null;
        try{            
            Query consulta = s.getNamedQuery("CAS_TableBeanBinding_CargaTrabajoGenerada.getCargaTrabajoByAccion")
                    .setInteger(0, sistema).setString(1, fechaRegistro).setInteger(2, codTipoAccion);
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByNumSuministro(Session s,Long numInscripcion) throws Exception {
        List<TableBeanBinding_SuministroImpedimento> lista = null;
        lista = s.getNamedQuery("TableBeanBinding_SuministroImpedimento.sp_cas_getimpedimentosbysuministro")
                    .setLong(0, numInscripcion).list();
        return lista;
    }
    @Override
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(Session s,int idProvincia, int idDistrito, int idCiclo, String codImpedimento) throws Exception {
        List<TableBeanBinding_SuministroImpedimento> lista = null;
        lista = s.getNamedQuery("TableBeanBinding_SuministroImpedimento.sp_cas_getimpedimentosbyprovinciadistritociclo")
                    .setInteger(0, idProvincia).setInteger(1, idDistrito).setInteger(2, idCiclo).setString(3,codImpedimento).list();
        return lista;
    }
    
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccionNoEnviadas(Session s,int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception {
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
        try{            
            Query consulta = s.getNamedQuery("CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroAccionNoEnviadas")
                    .setInteger(0, sistema).setString(1, fechaRegistro).setInteger(2, codTipoAccion)
                    .setInteger(3, idProvincia).setInteger(4, idDistrito).setInteger(5, idCiclo)
                    .setString(6, idTipoService);
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroNoEnviadas(Session s,int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception {
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
        try{            
            Query consulta = s.getNamedQuery("CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroNoEnviadas")
                    .setInteger(0, sistema).setString(1, fechaRegistro)
                    .setInteger(2, idProvincia).setInteger(3, idDistrito)
                    .setInteger(4, idCiclo).setString(5, idTipoService);
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaDetalleAccionesEnviar(Session s,String idAccionesEnviar) throws Exception {
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
        try{
            Query consulta = s.getNamedQuery("CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getDetalleAccionesEnviar")
                    .setString(0, idAccionesEnviar);
            lista = consulta.list();
        }catch( Exception e ){            
            throw e;
        }
        return lista;
    }
}
