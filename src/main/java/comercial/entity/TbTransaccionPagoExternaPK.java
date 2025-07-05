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
public class TbTransaccionPagoExternaPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "id_transaccion_pago_externa")
    private String idTransaccionPagoExterna;
    @Basic(optional = false)
    @Column(name = "dni_recaudador")
    private String dniRecaudador;

    public TbTransaccionPagoExternaPK() {
    }

    public TbTransaccionPagoExternaPK(String idTransaccionPagoExterna, String dniRecaudador) {
        this.idTransaccionPagoExterna = idTransaccionPagoExterna;
        this.dniRecaudador = dniRecaudador;
    }

    public String getIdTransaccionPagoExterna() {
        return idTransaccionPagoExterna;
    }

    public void setIdTransaccionPagoExterna(String idTransaccionPagoExterna) {
        this.idTransaccionPagoExterna = idTransaccionPagoExterna;
    }

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTransaccionPagoExterna != null ? idTransaccionPagoExterna.hashCode() : 0);
        hash += (dniRecaudador != null ? dniRecaudador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTransaccionPagoExternaPK)) {
            return false;
        }
        TbTransaccionPagoExternaPK other = (TbTransaccionPagoExternaPK) object;
        if ((this.idTransaccionPagoExterna == null && other.idTransaccionPagoExterna != null) || (this.idTransaccionPagoExterna != null && !this.idTransaccionPagoExterna.equals(other.idTransaccionPagoExterna))) {
            return false;
        }
        if ((this.dniRecaudador == null && other.dniRecaudador != null) || (this.dniRecaudador != null && !this.dniRecaudador.equals(other.dniRecaudador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbTransaccionPagoExternaPK[ idTransaccionPagoExterna=" + idTransaccionPagoExterna + ", dniRecaudador=" + dniRecaudador + " ]";
    }
    
}
