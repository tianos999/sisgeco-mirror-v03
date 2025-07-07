/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacostap
 */
@Embeddable
public class TbRespuestaOseSunatPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "tipo_de_comprobante")
    private int tipoDeComprobante;
    @Basic(optional = false)
    @Column(name = "serie_documento")
    private String serieDocumento;
    @Basic(optional = false)
    @Column(name = "numero_documento")
    private String numeroDocumento;

    public TbRespuestaOseSunatPK() {
    }

    public TbRespuestaOseSunatPK(int tipoDeComprobante, String serieDocumento, String numeroDocumento) {
        this.tipoDeComprobante = tipoDeComprobante;
        this.serieDocumento = serieDocumento;
        this.numeroDocumento = numeroDocumento;
    }

    public int getTipoDeComprobante() {
        return tipoDeComprobante;
    }

    public void setTipoDeComprobante(int tipoDeComprobante) {
        this.tipoDeComprobante = tipoDeComprobante;
    }

    public String getSerieDocumento() {
        return serieDocumento;
    }

    public void setSerieDocumento(String serieDocumento) {
        this.serieDocumento = serieDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) tipoDeComprobante;
        hash += (serieDocumento != null ? serieDocumento.hashCode() : 0);
        hash += (numeroDocumento != null ? numeroDocumento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRespuestaOseSunatPK)) {
            return false;
        }
        TbRespuestaOseSunatPK other = (TbRespuestaOseSunatPK) object;
        if (this.tipoDeComprobante != other.tipoDeComprobante) {
            return false;
        }
        if ((this.serieDocumento == null && other.serieDocumento != null) || (this.serieDocumento != null && !this.serieDocumento.equals(other.serieDocumento))) {
            return false;
        }
        if ((this.numeroDocumento == null && other.numeroDocumento != null) || (this.numeroDocumento != null && !this.numeroDocumento.equals(other.numeroDocumento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbRespuestaOseSunatPK[ tipoDeComprobante=" + tipoDeComprobante + ", serieDocumento=" + serieDocumento + ", numeroDocumento=" + numeroDocumento + " ]";
    }
    
}
