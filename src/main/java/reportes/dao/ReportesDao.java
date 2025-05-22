/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.dao;

import comercial.entity.TbMedicionCodigos;
import java.util.List;
import reportes.beans.FactibilidadServicios;
import reportes.beans.Reporte_SolicitudServicios;
import reportes.beans.SolicitudAccesoServicios;
import to.TO_Ticket;
import to.TO_TicketCtaCte;

/**
 *
 * @author pablojesus
 */
public interface ReportesDao {

    public SolicitudAccesoServicios buscarSolicitudAccesoServicio(Long numSolicitud) throws RuntimeException;

    public Reporte_SolicitudServicios buscarSolicitudServicio(Long numSolicitud) throws RuntimeException;

    public FactibilidadServicios buscarFactibilidadServicios(Long numFactibilidad) throws RuntimeException;

    public List<TbMedicionCodigos> buscarCodigosLecturaMedicion() throws RuntimeException;

    public TO_Ticket buscarRecaudacionDiariaTicket(Long idCorrTicket) throws RuntimeException;

    public TO_TicketCtaCte buscarCuentaCorrienteTicket(Long num_inscripcion) throws RuntimeException;
}
