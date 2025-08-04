package cas.dao;

import jakarta.data.repository.Repository;
import java.util.List;
import org.hibernate.Session;
import pojo.entity.CAS_TableBeanBinding_AccionesBySistemaFechaRegistro;
import pojo.entity.CAS_TableBeanBinding_CargaTrabajoGenerada;
import pojo.entity.TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion;
import pojo.entity.TableBeanBinding_SuministroImpedimento;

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
          .setParameter("numInscripcion", numInscripcion)
          .setParameter("codTipoAccion", codTipoAccion).setParameter("codSistema", codSistema)
          .setParameter("fechaRegistro", fechaRegistro).setParameter("pagTamanno", pagTamanno)
          .setParameter("pagActual", (pagActual * pagTamanno)).getResultList();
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
          .setParameter("numInscripcion", numInscripcion)
          .setParameter("codTipoAccion", codTipoAccion).setParameter("codSistema", codSistema)
          .setParameter("fechaRegistro", fechaRegistro).getResultList();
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
          .setParameter("numInscripcion", numInscripcion)
          .setParameter("codTipoAccion", codTipoAccion).setParameter("codSistema", codSistema)
          .setParameter("fechaRegistro", fechaRegistro).getResultList();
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
          .setParameter("fechaInicio", fechaInicio).setParameter("fechaFin", fechaFin)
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
          .setParameter("sistema", sistema).setParameter("fechaRegistro", fechaRegistro)
          .setParameter("idProvincia", idProvincia).setParameter("idDistrito", idDistrito)
          .setParameter("idCiclo", idCiclo).setParameter("idTipoService", idTipoService)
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
          .setParameter("sistema", sistema).setParameter("fechaRegistro", fechaRegistro)
          .setParameter("pagTamanno", pagTamanno)
          .setParameter("pagActual", (pagActual * pagTamanno)).getResultList();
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
      lista = s
          .createNamedQuery("CAS_TableBeanBinding_CargaTrabajoGenerada.getCargaTrabajo",
              CAS_TableBeanBinding_CargaTrabajoGenerada.class)
          .setParameter("sistema", sistema).setParameter("fechaRegistro", fechaRegistro)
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
          .setParameter("sistema", sistema).setParameter("fechaRegistro", fechaRegistro)
          .setParameter("codTipoAccion", codTipoAccion).setParameter("idProvincia", idProvincia)
          .setParameter("idDistrito", idDistrito).setParameter("idCiclo", idCiclo)
          .setParameter("idTipoService", idTipoService).getResultList();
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
          .setParameter("sistema", sistema).setParameter("fechaRegistro", fechaRegistro)
          .setParameter("codTipoAccion", codTipoAccion).setParameter("pagTamanno", pagTamanno)
          .setParameter("pagActual", (pagActual * pagTamanno)).getResultList();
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
      lista = s
          .createNamedQuery("CAS_TableBeanBinding_CargaTrabajoGenerada.getCargaTrabajoByAccion",
              CAS_TableBeanBinding_CargaTrabajoGenerada.class)
          .setParameter("sistema", sistema).setParameter("fechaRegistro", fechaRegistro).setParameter("codTipoAccion", codTipoAccion)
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
    lista = s
        .createNamedQuery(
            "TableBeanBinding_SuministroImpedimento.sp_cas_getimpedimentosbysuministro",
            TableBeanBinding_SuministroImpedimento.class)
        .setParameter("numInscripcion", numInscripcion).getResultList();
    return lista;
  }

  @Override
  public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(
      Session s, int idProvincia, int idDistrito, int idCiclo, String codImpedimento) {
    List<TableBeanBinding_SuministroImpedimento> lista = null;
    lista = s
        .createNamedQuery(
            "TableBeanBinding_SuministroImpedimento.sp_cas_getimpedimentosbyprovinciadistritociclo",
            TableBeanBinding_SuministroImpedimento.class)
        .setParameter("idProvincia", idProvincia).setParameter("idDistrito", idDistrito).setParameter("idCiclo", idCiclo)
        .setParameter("codImpedimento", codImpedimento).getResultList();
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
          .setParameter("sistema", sistema)
          .setParameter("fechaRegistro", fechaRegistro)
          .setParameter("codTipoAccion", codTipoAccion)
          .setParameter("idProvincia", idProvincia)
          .setParameter("idDistrito", idDistrito)
          .setParameter("idCiclo", idCiclo)
          .setParameter("idTipoService", idTipoService)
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
          .setParameter("sistema", sistema)
          .setParameter("fechaRegistro", fechaRegistro)
          .setParameter("idProvincia", idProvincia)
          .setParameter("idDistrito", idDistrito)
          .setParameter("idCiclo", idCiclo)
          .setParameter("idTipoService", idTipoService)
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
      lista = s
          .createNamedQuery(
              "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getDetalleAccionesEnviar",
              CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.class)
          .setParameter("idAccionesEnviar", idAccionesEnviar).getResultList();
    } catch (Exception e) {
      throw e;
    }
    return lista;
  }
}
