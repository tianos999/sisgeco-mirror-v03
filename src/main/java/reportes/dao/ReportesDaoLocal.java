/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.dao;

import comercial.entity.TbMedicionCodigos;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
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
    public SolicitudAccesoServicios buscarSolicitudAccesoServicio(Long numSolicitud) throws RuntimeException {
        Session session = null;
        SolicitudAccesoServicios solicitudAccesoServicios = null;
        List<DatosAdjuntosSolicitud> listaDatosAdjuntosSolicitud = null;
        try {
            session = Sesion.getSesionReporte();
            solicitudAccesoServicios = (SolicitudAccesoServicios) session.createSQLQuery("select * from sp_mac_rep_solicitud_acceso_servicio(?)").setLong(0, numSolicitud).setResultTransformer(Transformers.aliasToBean(SolicitudAccesoServicios.class)).uniqueResult();
            if (solicitudAccesoServicios != null) {
                Parametro estadoAtencion = Parametro.getEstadoAtencionSolicitud(solicitudAccesoServicios.getId_estado_atencion_t());
                solicitudAccesoServicios.setEstado_atencion(estadoAtencion.getDescripcion());
                
                listaDatosAdjuntosSolicitud = (List<DatosAdjuntosSolicitud>) session.createSQLQuery("select * from sp_mac_rep_doc_adj_solicitud(?)").setInteger(0, numSolicitud.intValue()).setResultTransformer(Transformers.aliasToBean(DatosAdjuntosSolicitud.class)).list();
                solicitudAccesoServicios.setListaDatosAdjuntosSolicitud(listaDatosAdjuntosSolicitud);
            }
        } finally {
            Sesion.cerrarSession(session);
        }
        return solicitudAccesoServicios;
    }
    
    @Override
    public Reporte_SolicitudServicios buscarSolicitudServicio(Long numSolicitud) throws RuntimeException {
        Session session = null;
        Reporte_SolicitudServicios solicitudServicios;
        try {
            session = Sesion.getSesionReporte();
            solicitudServicios = (Reporte_SolicitudServicios) session.createSQLQuery("select * from sp_mac_rep_solicitud_servicio(?)").setLong(0, numSolicitud).setResultTransformer(Transformers.aliasToBean(Reporte_SolicitudServicios.class)).uniqueResult();
            if (solicitudServicios != null) {
                Parametro estadoAtencion = Parametro.getEstadoAtencionSolicitud(solicitudServicios.getId_estado_atencion_t());
                solicitudServicios.setEstado_atencion(estadoAtencion.getDescripcion());
            }
        } finally {
            Sesion.cerrarSession(session);
        }
        return solicitudServicios;
    }
    
    @Override
    public FactibilidadServicios buscarFactibilidadServicios(Long numFactibilidad) throws RuntimeException {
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
            factibilidadServicios = (FactibilidadServicios) session.createSQLQuery("select * from sp_cat_rep_factibilidad(?)").setInteger(0, numFactibilidad.intValue()).setResultTransformer(Transformers.aliasToBean(FactibilidadServicios.class)).uniqueResult();
            if (factibilidadServicios != null) {
                materialesFactibilidad = session.createSQLQuery("select * from sp_cat_rep_materiales_factibilidad(?)").setInteger(0, numFactibilidad.intValue()).setResultTransformer(Transformers.aliasToBean(MaterialesFactibilidad.class)).list();
                factibilidadServicios.setMaterialFactibilidad(materialesFactibilidad);
                unidadesUsoFactibilidad = session.createSQLQuery("select * from sp_cat_rep_uniduso_factibilidad(?)").setInteger(0, numFactibilidad.intValue()).setResultTransformer(Transformers.aliasToBean(UnidadesUsoFactibilidad.class)).list();
                factibilidadServicios.setUnidadesUsoFactibilidad(unidadesUsoFactibilidad);
                factibilidadCasosEspeciales = (FactibilidadCasosEspeciales)session.createSQLQuery("select * from sp_cat_rep_factibilidad_casos_especiales(?)").setInteger(0, numFactibilidad.intValue()).setResultTransformer(Transformers.aliasToBean(FactibilidadCasosEspeciales.class)).uniqueResult();
                factibilidadServicios.setFactibilidadCasosEspeciales(factibilidadCasosEspeciales);                
                factibilidadAguasResiduales = (FactibilidadAguasResiduales)session.createSQLQuery("select * from sp_cat_rep_factibilidad_aguas_residuales(?)").setInteger(0, numFactibilidad.intValue()).setResultTransformer(Transformers.aliasToBean(FactibilidadAguasResiduales.class)).uniqueResult();
                factibilidadServicios.setFactibilidadAguasResiduales(factibilidadAguasResiduales);                
                factibilidadPredio = (FactibilidadPredio)session.createSQLQuery("select * from sp_cat_rep_factibilidad_caracteristicas_predio(?)").setLong(0, numFactibilidad).setResultTransformer(Transformers.aliasToBean(FactibilidadPredio.class)).uniqueResult();
                factibilidadServicios.setFactibilidadPredio(factibilidadPredio);
                factibilidadCroquis=(FactibilidadCroquis)session.createSQLQuery("select * from tb_factibilidad_croquis where num_factibilidad = ?").setLong(0, numFactibilidad).setResultTransformer(Transformers.aliasToBean(FactibilidadCroquis.class)).uniqueResult();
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
            lista = session.createCriteria(TbMedicionCodigos.class).list();
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }
    
    @Override
    public TO_Ticket buscarRecaudacionDiariaTicket(Long idCorrTicket) throws RuntimeException{
        Session session = null;
        TO_Ticket toTicket;
        try {
            session = Sesion.getSesionReporte();
            toTicket = new TO_Ticket();
            //tbRecaudacionDiariaTicket=(TableBeanBinding_Recaudacion_Diaria_Ticket)session.getNamedQuery("TableBeanBinding_Recaudacion_Diaria_Ticket.recaudacionDiariaTicket").setLong(0,idRecaudacionDiaria).uniqueResult();
            //tbRecaudacionDiariaTicket = (TbRecaudacionDiaria)session.get(TbRecaudacionDiaria.class, idRecaudacionDiaria);
            toTicket.setToTicketCabecera((TO_TicketCabecera)session.createSQLQuery("select * from sp_rec_obtenerticketcabecera(?)").setLong(0, idCorrTicket)
                    .setResultTransformer(Transformers.aliasToBean(TO_TicketCabecera.class)).uniqueResult());
            toTicket.setListRecibosPagados(session.createSQLQuery("select * from sp_rec_obtenerticketdetalle(?)").setLong(0, idCorrTicket)
                    .setResultTransformer(Transformers.aliasToBean(TO_TicketDetalle.class)).list());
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
            to_ticketCtaCte=((TO_TicketCtaCte)session.createSQLQuery("select * from sp_rec_obtenerticket_ctacte_cabecera(?)").setLong(0, num_inscripcion)
                    .setResultTransformer(Transformers.aliasToBean(TO_TicketCtaCte.class)).uniqueResult());
        } finally {
            Sesion.cerrarSession(session);
        }
        return to_ticketCtaCte;
    }
}
