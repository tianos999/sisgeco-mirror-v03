/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.dao;

import jakarta.data.repository.Repository;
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
@Repository
public class BeanBindingCASDAO implements BeanBindingCASDAOLocal {

  @Override
  public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado(
      Session s, Long numInscripcion, int codTipoAccion, int codSistema, String fechaRegistro,
      int pagActual, int pagTamanno) {
    List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
    try {
      lista = s.createNamedQuery(
              "TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado",
              TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.class)
          .setParameter(0, numInscripcion)
          .setParameter(1, codTipoAccion)
          .setParameter(2, codSistema)
          .setParameter(3, fechaRegistro)
          .setParameter(4, pagTamanno)
          .setParameter(5, (pagActual * pagTamanno))
          .getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion(
      Session s, Long numInscripcion, int codTipoAccion, int codSistema, String fechaRegistro) {
    List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
    try {
      lista = s.createNamedQuery(
              "TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion",
              TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.class)
          .setParameter(0, numInscripcion)
          .setParameter(1, codTipoAccion)
          .setParameter(2, codSistema)
          .setParameter(3, fechaRegistro)
          .getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(
      Session s, Long numInscripcion, int codTipoAccion, int codSistema, String fechaRegistro) {
    List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
    try {
      lista = s.createNamedQuery(
              "TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesForAnular",
              TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.class)
          .setParameter(0, numInscripcion)
          .setParameter(1, codTipoAccion)
          .setParameter(2, codSistema)
          .setParameter(3, fechaRegistro)
          .getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesForAprobar(
      Session s, String fechaInicio, String fechaFin) {
    List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
    try {
      lista = s.createNamedQuery(
              "TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesForAprobar",
              TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.class)
          .setParameter(0, fechaInicio)
          .setParameter(1, fechaFin)
          .getResultList();

    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistro(
      Session s, int sistema, String fechaRegistro, int idProvincia, int idDistrito, int idCiclo,
      String idTipoService) {
    List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
    try {
      lista = s.createNamedQuery(
              "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistro",
              CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.class)
    		  .setParameter(0, sistema)
          .setParameter(1, fechaRegistro)
          .setParameter(2, idProvincia)
          .setParameter(3, idDistrito)
          .setParameter(4, idCiclo)
          .setParameter(5, idTipoService)
          .getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroPaginado(
      Session s, int sistema, String fechaRegistro, int pagActual, int pagTamanno) {
    List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
    try {
      lista = s.createNamedQuery(
              "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroPaginado",
              CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.class)
    		  .setParameter(0, sistema)
          .setParameter(1, fechaRegistro)
          .setParameter(2, pagTamanno)
          .setParameter(3, (pagActual * pagTamanno))
          .getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajo(Session s, int sistema,
      String fechaRegistro) {
    List<CAS_TableBeanBinding_CargaTrabajoGenerada> lista = null;
    try {
      lista = s.createNamedQuery("CAS_TableBeanBinding_CargaTrabajoGenerada.getCargaTrabajo",
              CAS_TableBeanBinding_CargaTrabajoGenerada.class)
		  .setParameter(0, sistema)
          .setParameter(1, fechaRegistro)
          .getResultList();

    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccion(
      Session s, int sistema, String fechaRegistro, int codTipoAccion, int idProvincia,
      int idDistrito, int idCiclo, String idTipoService) {
    List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
    try {
      lista = s.createNamedQuery(
              "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroAccion",
              CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.class)
		  .setParameter(0, sistema)
          .setParameter(1, fechaRegistro)
          .setParameter(2, codTipoAccion)
          .setParameter(3, idProvincia)
          .setParameter(4, idDistrito)
          .setParameter(5, idCiclo)
          .setParameter(6, idTipoService)
          .getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccionPaginado(
      Session s, int sistema, String fechaRegistro, int codTipoAccion, int pagActual,
      int pagTamanno) {
    List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
    try {
      lista = s.createNamedQuery(
              "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroAccionPaginado",
              CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.class)
    		  .setParameter(0, sistema)
          .setParameter(1, fechaRegistro)
          .setParameter(2, codTipoAccion)
          .setParameter(3, pagTamanno)
          .setParameter(4, (pagActual * pagTamanno))
          .getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajoByAccion(Session s,
      int sistema, String fechaRegistro, int codTipoAccion) {
    List<CAS_TableBeanBinding_CargaTrabajoGenerada> lista = null;
    try {
      lista = s.createNamedQuery(
              "CAS_TableBeanBinding_CargaTrabajoGenerada.getCargaTrabajoByAccion",
              CAS_TableBeanBinding_CargaTrabajoGenerada.class)
    		  .setParameter(0, sistema)
          .setParameter(1, fechaRegistro)
          .setParameter(2, codTipoAccion)
          .getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByNumSuministro(
      Session s, Long numInscripcion) {
    List<TableBeanBinding_SuministroImpedimento> lista = null;
    lista = s.createNamedQuery(
            "TableBeanBinding_SuministroImpedimento.sp_cas_getimpedimentosbysuministro",
            TableBeanBinding_SuministroImpedimento.class)
    		.setParameter(0, numInscripcion)
        .getResultList();
    return lista;
  }

  @Override
  public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(
      Session s, int idProvincia, int idDistrito, int idCiclo, String codImpedimento) {
    List<TableBeanBinding_SuministroImpedimento> lista = null;
    lista = s.createNamedQuery(
            "TableBeanBinding_SuministroImpedimento.sp_cas_getimpedimentosbyprovinciadistritociclo",
            TableBeanBinding_SuministroImpedimento.class)
    		.setParameter(0, idProvincia)
        .setParameter(1, idDistrito)
        .setParameter(2, idCiclo)
        .setParameter(3, codImpedimento)
        .getResultList();
    return lista;
  }

  @Override
  public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccionNoEnviadas(
      Session s, int sistema, String fechaRegistro, int codTipoAccion, int idProvincia,
      int idDistrito, int idCiclo, String idTipoService) {
    List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
    try {
      lista = s.createNamedQuery(
              "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroAccionNoEnviadas",
              CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.class)
    		  .setParameter(0, sistema)
          .setParameter(1, fechaRegistro)
          .setParameter(2, codTipoAccion)
          .setParameter(3, idProvincia)
          .setParameter(4, idDistrito)
          .setParameter(5, idCiclo)
          .setParameter(6, idTipoService)
          .getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroNoEnviadas(
      Session s, int sistema, String fechaRegistro, int idProvincia, int idDistrito, int idCiclo,
      String idTipoService) {
    List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
    try {
      lista = s.createNamedQuery(
              "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroNoEnviadas",
              CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.class)
    		  .setParameter(0, sistema)
          .setParameter(1, fechaRegistro)
          .setParameter(2, idProvincia)
          .setParameter(3, idDistrito)
          .setParameter(4, idCiclo)
          .setParameter(5, idTipoService)
          .getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaDetalleAccionesEnviar(
      Session s, String idAccionesEnviar) {
    List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
    try {
      lista = s.createNamedQuery(
			"CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getDetalleAccionesEnviar",
			CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.class)
			.setParameter(0, idAccionesEnviar)
			.getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }
}
