package reportes.dao;

import java.util.List;

import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import comercial.entity.TbMedicionCodigos;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import reportes.beans.DatosAdjuntosSolicitud;
import reportes.beans.FactibilidadAguasResiduales;
import reportes.beans.FactibilidadCasosEspeciales;
import reportes.beans.FactibilidadCroquis;
import reportes.beans.FactibilidadPredio;
import reportes.beans.FactibilidadServicios;
import reportes.beans.MaterialesFactibilidad;
import reportes.beans.Reporte_SolicitudServicios;
import reportes.beans.SolicitudAccesoServicios;
import reportes.beans.UnidadesUsoFactibilidad;
import to.TO_Ticket;
import to.TO_TicketCabecera;
import to.TO_TicketCtaCte;
import to.TO_TicketDetalle;

/**
 *
 * @author pablojesus
 */
@Repository
public class ReportesDaoLocal implements ReportesDao {

  private static Logger verlog = LoggerFactory.getLogger(ReportesDaoLocal.class);

  @Override
  public SolicitudAccesoServicios buscarSolicitudAccesoServicio(Long numSolicitud)
      throws RuntimeException {
    Session session = null;
    SolicitudAccesoServicios solicitudAccesoServicios = null;
    List<DatosAdjuntosSolicitud> listaDatosAdjuntosSolicitud = null;
    try {
      session = Sesion.getSesionReporte();
      solicitudAccesoServicios = session
          .createNativeQuery("select * from sp_mac_rep_solicitud_acceso_servicio(:numSolicitud)",
              SolicitudAccesoServicios.class)
          .setParameter("numSolicitud", numSolicitud).uniqueResultOptional().orElse(null);
      if (solicitudAccesoServicios != null) {
        Parametro estadoAtencion = Parametro
            .getEstadoAtencionSolicitud(solicitudAccesoServicios.getId_estado_atencion_t());
        solicitudAccesoServicios.setEstado_atencion(estadoAtencion.getDescripcion());

        listaDatosAdjuntosSolicitud = (List<DatosAdjuntosSolicitud>) session
            .createNativeQuery("select * from sp_mac_rep_doc_adj_solicitud(:numSolicitud)",
                DatosAdjuntosSolicitud.class)
            .setParameter("numSolicitud", numSolicitud.intValue()).getResultList();
        solicitudAccesoServicios.setListaDatosAdjuntosSolicitud(listaDatosAdjuntosSolicitud);
      }
    } finally {
      Sesion.cerrarSession(session);
    }
    return solicitudAccesoServicios;
  }

  @Override
  public Reporte_SolicitudServicios buscarSolicitudServicio(Long numSolicitud)
      throws RuntimeException {
    Session session = null;
    Reporte_SolicitudServicios solicitudServicios;
    try {
      session = Sesion.getSesionReporte();
      solicitudServicios = session
          .createNativeQuery("select * from sp_mac_rep_solicitud_servicio(:numSolicitud)",
              Reporte_SolicitudServicios.class)
          .setParameter("numSolicitud", numSolicitud).uniqueResultOptional().orElse(null);
      if (solicitudServicios != null) {
        Parametro estadoAtencion =
            Parametro.getEstadoAtencionSolicitud(solicitudServicios.getId_estado_atencion_t());
        solicitudServicios.setEstado_atencion(estadoAtencion.getDescripcion());
      }
    } finally {
      Sesion.cerrarSession(session);
    }
    return solicitudServicios;
  }

  @Override
  public FactibilidadServicios buscarFactibilidadServicios(Long numFactibilidad)
      throws RuntimeException {
    Session session = null;
    FactibilidadServicios factibilidadServicios = null;
    List<UnidadesUsoFactibilidad> unidadesUsoFactibilidad;
    List<MaterialesFactibilidad> materialesFactibilidad;
    FactibilidadCasosEspeciales factibilidadCasosEspeciales;
    FactibilidadAguasResiduales factibilidadAguasResiduales;
    FactibilidadPredio factibilidadPredio;
    FactibilidadCroquis factibilidadCroquis;
    try {
      session = Sesion.getSesionReporte();
      factibilidadServicios = session
          .createNativeQuery("select * from sp_cat_rep_factibilidad(:numFactibilidad)",
              FactibilidadServicios.class)
          .setParameter("numFactibilidad", numFactibilidad.intValue()).uniqueResultOptional()
          .orElse(null);
      if (factibilidadServicios != null) {
        materialesFactibilidad = session
            .createNativeQuery("select * from sp_cat_rep_materiales_factibilidad(:numFactibilidad)",
                MaterialesFactibilidad.class)
            .setParameter("numFactibilidad", numFactibilidad.intValue()).getResultList();
        factibilidadServicios.setMaterialFactibilidad(materialesFactibilidad);
        unidadesUsoFactibilidad = session
            .createNativeQuery("select * from sp_cat_rep_uniduso_factibilidad(:numFactibilidad)",
                UnidadesUsoFactibilidad.class)
            .setParameter("numFactibilidad", numFactibilidad.intValue()).getResultList();
        factibilidadServicios.setUnidadesUsoFactibilidad(unidadesUsoFactibilidad);
        factibilidadCasosEspeciales = session
            .createNativeQuery(
                "select * from sp_cat_rep_factibilidad_casos_especiales(:numFactibilidad)",
                FactibilidadCasosEspeciales.class)
            .setParameter("numFactibilidad", numFactibilidad.intValue()).uniqueResultOptional()
            .orElse(null);

        factibilidadServicios.setFactibilidadCasosEspeciales(factibilidadCasosEspeciales);
        factibilidadAguasResiduales = session
            .createNativeQuery(
                "select * from sp_cat_rep_factibilidad_aguas_residuales(:numFactibilidad)",
                FactibilidadAguasResiduales.class)
            .setParameter("numFactibilidad", numFactibilidad.intValue()).uniqueResultOptional()
            .orElse(null);

        factibilidadServicios.setFactibilidadAguasResiduales(factibilidadAguasResiduales);
        factibilidadPredio = (FactibilidadPredio) session
            .createNativeQuery(
                "select * from sp_cat_rep_factibilidad_caracteristicas_predio(:numFactibilidad)",
                FactibilidadPredio.class)
            .setParameter("numFactibilidad", numFactibilidad).uniqueResultOptional().orElse(null);

        factibilidadServicios.setFactibilidadPredio(factibilidadPredio);
        factibilidadCroquis = session
            .createNativeQuery(
                "select * from tb_factibilidad_croquis where num_factibilidad = :numFactibilidad",
                FactibilidadCroquis.class)
            .setParameter("numFactibilidad", numFactibilidad).uniqueResultOptional().orElse(null);
        factibilidadServicios.setFactibilidadCroquis(factibilidadCroquis);
      }

    } finally {
      Sesion.cerrarSession(session);
    }
    return factibilidadServicios;
  }

  @Override
  public List<TbMedicionCodigos> buscarCodigosLecturaMedicion() throws RuntimeException {
    Session session = null;
    List<TbMedicionCodigos> lista;
    try {
      session = Sesion.getSesionReporte();
      CriteriaBuilder cb = session.getCriteriaBuilder();
      CriteriaQuery<TbMedicionCodigos> cq = cb.createQuery(TbMedicionCodigos.class);
      Root<TbMedicionCodigos> root = cq.from(TbMedicionCodigos.class);
      cq.select(root);
      lista = session.createQuery(cq).getResultList();
    } finally {
      Sesion.cerrarSession(session);
    }
    return lista;
  }

  @Override
  public TO_Ticket buscarRecaudacionDiariaTicket(Long idCorrTicket) throws RuntimeException {
    Session session = null;
    TO_Ticket toTicket;
    try {
      session = Sesion.getSesionReporte();
      toTicket = new TO_Ticket();
      // tbRecaudacionDiariaTicket=(TableBeanBinding_Recaudacion_Diaria_Ticket)session.createNamedQuery("TableBeanBinding_Recaudacion_Diaria_Ticket.recaudacionDiariaTicket").setLong(0,idRecaudacionDiaria).uniqueResult();
      // tbRecaudacionDiariaTicket =
      // (TbRecaudacionDiaria)session.get(TbRecaudacionDiaria.class,
      // idRecaudacionDiaria);
      toTicket.setToTicketCabecera((TO_TicketCabecera) session
          .createNativeQuery("select * from sp_rec_obtenerticketcabecera(:idCorrTicket)",
              TO_TicketCabecera.class)
          .setParameter("idCorrTicket", idCorrTicket).uniqueResultOptional().orElse(null));
      toTicket
          .setListRecibosPagados(session
              .createNativeQuery("select * from sp_rec_obtenerticketdetalle(:idCorrTicket)",
                  TO_TicketDetalle.class)
              .setParameter("idCorrTicket", idCorrTicket).getResultList());
    } finally {
      Sesion.cerrarSession(session);
    }
    return toTicket;
  }

  @Override
  public TO_TicketCtaCte buscarCuentaCorrienteTicket(Long num_inscripcion) throws RuntimeException {
    Session session = null;
    TO_TicketCtaCte to_ticketCtaCte;
    try {
      session = Sesion.getSesionReporte();
      to_ticketCtaCte = ((TO_TicketCtaCte) session
          .createNativeQuery("select * from sp_rec_obtenerticket_ctacte_cabecera(:num_inscripcion)",
              TO_TicketCtaCte.class)
          .setParameter("num_inscripcion", num_inscripcion).uniqueResultOptional().orElse(null));
    } finally {
      Sesion.cerrarSession(session);
    }
    return to_ticketCtaCte;
  }
}
