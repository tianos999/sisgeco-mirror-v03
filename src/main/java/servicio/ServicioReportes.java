/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import comercial.entity.TbMedicionCodigos;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reportes.beans.FactibilidadServicios;
import reportes.beans.Reporte_SolicitudServicios;
import reportes.beans.SolicitudAccesoServicios;
import reportes.dao.ReportesDao;
import to.TO_Ticket;
import to.TO_TicketCtaCte;

/**
 *
 * @author pablojesus
 */
@Service(value = "servicioReportes")
public class ServicioReportes {

    @Autowired
    private ReportesDao reportesDao;

    public SolicitudAccesoServicios buscarSolicitudAccesoServicio(Long numSolicitud) throws RuntimeException {
        SolicitudAccesoServicios solicitudAccesoServicios = null;
        solicitudAccesoServicios = reportesDao.buscarSolicitudAccesoServicio(numSolicitud);
        return solicitudAccesoServicios;
    }
    
    public Reporte_SolicitudServicios buscarSolicitudServicio(Long numSolicitud) throws RuntimeException {
        Reporte_SolicitudServicios solicitudServicios = null;
        solicitudServicios = reportesDao.buscarSolicitudServicio(numSolicitud);
        return solicitudServicios;
    }

    public FactibilidadServicios buscarFactibilidadServicios(Long numFactibilidad) throws RuntimeException {
        FactibilidadServicios factibilidadServicios = null;
        factibilidadServicios = reportesDao.buscarFactibilidadServicios(numFactibilidad);
        return factibilidadServicios;
    }

    public List<TbMedicionCodigos> buscarCodigosLecturaMedicion() throws RuntimeException {
        List<TbMedicionCodigos> lista = reportesDao.buscarCodigosLecturaMedicion();
        return lista;
    }
    
    public TO_Ticket buscarRecaudacionDiariaTicket(Long idCorrTicket) throws RuntimeException {
        return reportesDao.buscarRecaudacionDiariaTicket(idCorrTicket);
    }
    
    public TO_TicketCtaCte buscarCuentaCorrienteTicket(Long num_inscripcion) throws RuntimeException {
        return reportesDao.buscarCuentaCorrienteTicket(num_inscripcion);
    }
}
