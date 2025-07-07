/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 *
 * @author test
 */
@Entity
@Table(name = "tb_reclamo_inspeccion_interna_instalaciones")
@NamedQueries({
    @NamedQuery(name = "TbReclamoInspeccionInternaInstalaciones.findAll", query = "SELECT t FROM TbReclamoInspeccionInternaInstalaciones t"),
    @NamedQuery(name = "TbReclamoInspeccionInternaInstalaciones.findByIdCorrReclamoInspeccionInternaInstalaciones", query = "SELECT t FROM TbReclamoInspeccionInternaInstalaciones t WHERE t.idCorrReclamoInspeccionInternaInstalaciones = :idCorrReclamoInspeccionInternaInstalaciones"),
    @NamedQuery(name = "TbReclamoInspeccionInternaInstalaciones.findByIdTipoInstalacionT", query = "SELECT t FROM TbReclamoInspeccionInternaInstalaciones t WHERE t.idTipoInstalacionT = :idTipoInstalacionT"),
    @NamedQuery(name = "TbReclamoInspeccionInternaInstalaciones.findByCantidad", query = "SELECT t FROM TbReclamoInspeccionInternaInstalaciones t WHERE t.cantidad = :cantidad"),
    @NamedQuery(name = "TbReclamoInspeccionInternaInstalaciones.findByIdTipoEstadoInstalacionT", query = "SELECT t FROM TbReclamoInspeccionInternaInstalaciones t WHERE t.idTipoEstadoInstalacionT = :idTipoEstadoInstalacionT")})
public class TbReclamoInspeccionInternaInstalaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneratorTbReclamoInpeccionInternaInstalaciones")
    @SequenceGenerator(name = "myGeneratorTbReclamoInpeccionInternaInstalaciones", sequenceName = "tb_reclamo_inspeccion_interna_id_corr_reclamo_inspeccion_i_seq1",allocationSize=1)
    @Column(name = "id_corr_reclamo_inspeccion_interna_instalaciones", nullable = false)
    private Long idCorrReclamoInspeccionInternaInstalaciones;
    @Basic(optional = false)
    @Column(name = "id_tipo_instalacion_t")
    private String idTipoInstalacionT;
    @Basic(optional = false)
    @Column(name = "cantidad")
    private int cantidad;
    @Basic(optional = false)
    @Column(name = "id_tipo_estado_instalacion_t")
    private String idTipoEstadoInstalacionT;
    @JoinColumn(name = "id_corr_reclamo_inspeccion_interna", referencedColumnName = "id_corr_reclamo_inspeccion_interna")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbReclamoInspeccionInterna tbReclamoInspeccionInterna;

    public TbReclamoInspeccionInternaInstalaciones() {
    }

    public TbReclamoInspeccionInternaInstalaciones(Long idCorrReclamoInspeccionInternaInstalaciones) {
        this.idCorrReclamoInspeccionInternaInstalaciones = idCorrReclamoInspeccionInternaInstalaciones;
    }

    public TbReclamoInspeccionInternaInstalaciones(Long idCorrReclamoInspeccionInternaInstalaciones, String idTipoInstalacionT, int cantidad, String idTipoEstadoInstalacionT) {
        this.idCorrReclamoInspeccionInternaInstalaciones = idCorrReclamoInspeccionInternaInstalaciones;
        this.idTipoInstalacionT = idTipoInstalacionT;
        this.cantidad = cantidad;
        this.idTipoEstadoInstalacionT = idTipoEstadoInstalacionT;
    }

    public Long getIdCorrReclamoInspeccionInternaInstalaciones() {
        return idCorrReclamoInspeccionInternaInstalaciones;
    }

    public void setIdCorrReclamoInspeccionInternaInstalaciones(Long idCorrReclamoInspeccionInternaInstalaciones) {
        this.idCorrReclamoInspeccionInternaInstalaciones = idCorrReclamoInspeccionInternaInstalaciones;
    }

    public String getIdTipoInstalacionT() {
        return idTipoInstalacionT;
    }

    public void setIdTipoInstalacionT(String idTipoInstalacionT) {
        this.idTipoInstalacionT = idTipoInstalacionT;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getIdTipoEstadoInstalacionT() {
        return idTipoEstadoInstalacionT;
    }

    public void setIdTipoEstadoInstalacionT(String idTipoEstadoInstalacionT) {
        this.idTipoEstadoInstalacionT = idTipoEstadoInstalacionT;
    }

    public TbReclamoInspeccionInterna getTbReclamoInspeccionInterna() {
        return tbReclamoInspeccionInterna;
    }

    public void setTbReclamoInspeccionInterna(TbReclamoInspeccionInterna tbReclamoInspeccionInterna) {
        this.tbReclamoInspeccionInterna = tbReclamoInspeccionInterna;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoInspeccionInternaInstalaciones != null ? idCorrReclamoInspeccionInternaInstalaciones.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoInspeccionInternaInstalaciones)) {
            return false;
        }
        TbReclamoInspeccionInternaInstalaciones other = (TbReclamoInspeccionInternaInstalaciones) object;
        if ((this.idCorrReclamoInspeccionInternaInstalaciones == null && other.idCorrReclamoInspeccionInternaInstalaciones != null) || (this.idCorrReclamoInspeccionInternaInstalaciones != null && !this.idCorrReclamoInspeccionInternaInstalaciones.equals(other.idCorrReclamoInspeccionInternaInstalaciones))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbReclamoInspeccionInternaInstalaciones{" + "idCorrReclamoInspeccionInternaInstalaciones=" + idCorrReclamoInspeccionInternaInstalaciones + ", idTipoInstalacionT=" + idTipoInstalacionT + ", cantidad=" + cantidad + ", idTipoEstadoInstalacionT=" + idTipoEstadoInstalacionT + ", tbReclamoInspeccionInterna=" + tbReclamoInspeccionInterna.getIdCorrReclamoInspeccionInterna() + '}';
    }       
}
