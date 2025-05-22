/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author cmop
 */
public class TO_TicketDeposito implements Serializable {

    private Long idCorrTicketDeposito;
    private String idUsuarioGeneracion;
    private String usuarioGeneracion;
    private String fechaGeneracion;
    private String fechaRecaudacion;
    private String oficinaCars;
    private String descEstado;

    public TO_TicketDeposito() {
    }

    public TO_TicketDeposito(Long idCorrTicketDeposito, String idUsuarioGeneracion, String usuarioGeneracion, String fechaGeneracion, String fechaRecaudacion) {
        this.idCorrTicketDeposito = idCorrTicketDeposito;
        this.idUsuarioGeneracion = idUsuarioGeneracion;
        this.usuarioGeneracion = usuarioGeneracion;
        this.fechaGeneracion = fechaGeneracion;
        this.fechaRecaudacion = fechaRecaudacion;
    }
    
    public void setIdCorrTicketDeposito(Long idCorrTicketDeposito) {
        this.idCorrTicketDeposito = idCorrTicketDeposito;
    }

    public Long getIdCorrTicketDeposito() {
        return idCorrTicketDeposito;
    }

    public String getIdUsuarioGeneracion() {
        return idUsuarioGeneracion;
    }

    public void setIdUsuarioGeneracion(String idUsuarioGeneracion) {
        this.idUsuarioGeneracion = idUsuarioGeneracion;
    }

    public String getUsuarioGeneracion() {
        return usuarioGeneracion;
    }

    public void setUsuarioGeneracion(String usuarioGeneracion) {
        this.usuarioGeneracion = usuarioGeneracion;
    }

    public String getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(String fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public void setFechaRecaudacion(String fechaRecaudacion) {
        this.fechaRecaudacion = fechaRecaudacion;
    }

    public String getFechaRecaudacion() {
        return fechaRecaudacion;
    }

    public String getOficinaCars() {
        return oficinaCars;
    }

    public void setOficinaCars(String oficinaCars) {
        this.oficinaCars = oficinaCars;
    }

    public String getDescEstado() {
        return descEstado;
    }

    public void setDescEstado(String descEstado) {
        this.descEstado = descEstado;
    }
    
}
