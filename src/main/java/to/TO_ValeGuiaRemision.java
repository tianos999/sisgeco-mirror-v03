/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author christian
 */
public class TO_ValeGuiaRemision implements Serializable{
    
    private Long idCorrGuiaRemision;
    private String fechaTramite;
    private String destinatario;
    private String ruc;
    private String docIdentidad;
    private String puntoPartida;
    private String puntoLlegada;
    private String idMotivoTrasladoAguaT;
    private String descMotivoTrasladoAguaT;
    private boolean flagOtroMotivoTrasladoAgua;
    private String otroMotivoTrasladoAgua;
    private int cantidadBien;
    private String rucTransportista;
    private String denominacionTransportista;
    private String marcaPlacaTransporte;
    private String licenciaConducirTransporte;    

    public int getCantidadBien() {
        return cantidadBien;
    }

    public void setCantidadBien(int cantidadBien) {
        this.cantidadBien = cantidadBien;
    }

    public String getDenominacionTransportista() {
        return denominacionTransportista;
    }

    public void setDenominacionTransportista(String denominacionTransportista) {
        this.denominacionTransportista = denominacionTransportista;
    }

    public String getDescMotivoTrasladoAguaT() {
        return descMotivoTrasladoAguaT;
    }

    public void setDescMotivoTrasladoAguaT(String descMotivoTrasladoAguaT) {
        this.descMotivoTrasladoAguaT = descMotivoTrasladoAguaT;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getDocIdentidad() {
        return docIdentidad;
    }

    public void setDocIdentidad(String docIdentidad) {
        this.docIdentidad = docIdentidad;
    }

    public String getFechaTramite() {
        return fechaTramite;
    }

    public void setFechaTramite(String fechaTramite) {
        this.fechaTramite = fechaTramite;
    }

    public boolean isFlagOtroMotivoTrasladoAgua() {
        return flagOtroMotivoTrasladoAgua;
    }

    public void setFlagOtroMotivoTrasladoAgua(boolean flagOtroMotivoTrasladoAgua) {
        this.flagOtroMotivoTrasladoAgua = flagOtroMotivoTrasladoAgua;
    }

    public Long getIdCorrGuiaRemision() {
        return idCorrGuiaRemision;
    }

    public void setIdCorrGuiaRemision(Long idCorrGuiaRemision) {
        this.idCorrGuiaRemision = idCorrGuiaRemision;
    }

    public String getIdMotivoTrasladoAguaT() {
        return idMotivoTrasladoAguaT;
    }

    public void setIdMotivoTrasladoAguaT(String idMotivoTrasladoAguaT) {
        this.idMotivoTrasladoAguaT = idMotivoTrasladoAguaT;
    }

    public String getLicenciaConducirTransporte() {
        return licenciaConducirTransporte;
    }

    public void setLicenciaConducirTransporte(String licenciaConducirTransporte) {
        this.licenciaConducirTransporte = licenciaConducirTransporte;
    }

    public String getMarcaPlacaTransporte() {
        return marcaPlacaTransporte;
    }

    public void setMarcaPlacaTransporte(String marcaPlacaTransporte) {
        this.marcaPlacaTransporte = marcaPlacaTransporte;
    }

    public String getOtroMotivoTrasladoAgua() {
        return otroMotivoTrasladoAgua;
    }

    public void setOtroMotivoTrasladoAgua(String otroMotivoTrasladoAgua) {
        this.otroMotivoTrasladoAgua = otroMotivoTrasladoAgua;
    }

    public String getPuntoLlegada() {
        return puntoLlegada;
    }

    public void setPuntoLlegada(String puntoLlegada) {
        this.puntoLlegada = puntoLlegada;
    }

    public String getPuntoPartida() {
        return puntoPartida;
    }

    public void setPuntoPartida(String puntoPartida) {
        this.puntoPartida = puntoPartida;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRucTransportista() {
        return rucTransportista;
    }

    public void setRucTransportista(String rucTransportista) {
        this.rucTransportista = rucTransportista;
    }

}
