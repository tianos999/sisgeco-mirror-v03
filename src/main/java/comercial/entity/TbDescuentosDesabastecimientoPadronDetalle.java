/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_descuentos_desabastecimiento_padron_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadronDetalle.findAll", query = "SELECT t FROM TbDescuentosDesabastecimientoPadronDetalle t"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadronDetalle.findByIdPadronDetalle", query = "SELECT t FROM TbDescuentosDesabastecimientoPadronDetalle t WHERE t.idPadronDetalle = :idPadronDetalle"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadronDetalle.findByNumInscripcion", query = "SELECT t FROM TbDescuentosDesabastecimientoPadronDetalle t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadronDetalle.findByPorcentajeDescuento", query = "SELECT t FROM TbDescuentosDesabastecimientoPadronDetalle t WHERE t.porcentajeDescuento = :porcentajeDescuento")})
public class TbDescuentosDesabastecimientoPadronDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_padron_detalle")
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="myGeneradorTbDescuentosDesabastecimientoPadronDetalle")
    @SequenceGenerator(name="myGeneradorTbDescuentosDesabastecimientoPadronDetalle", sequenceName="se_tb_descuentos_desabastecimiento_padron_detalle", allocationSize=1)
    private Long idPadronDetalle;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "porcentaje_descuento")
    private BigDecimal porcentajeDescuento;
    @Column(name = "flag_procesado")
    private boolean flagProcesado;
    @JoinColumn(name = "id_padron", referencedColumnName = "id_padron")
    @ManyToOne(optional = false)
    private TbDescuentosDesabastecimientoPadron tbDescuentosDesabastecimientoPadron;

    public TbDescuentosDesabastecimientoPadronDetalle() {
    }

    public TbDescuentosDesabastecimientoPadronDetalle(Long idPadronDetalle) {
        this.idPadronDetalle = idPadronDetalle;
    }

    public Long getIdPadronDetalle() {
        return idPadronDetalle;
    }

    public void setIdPadronDetalle(Long idPadronDetalle) {
        this.idPadronDetalle = idPadronDetalle;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(BigDecimal porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public boolean getFlagProcesado() {
        return flagProcesado;
    }

    public void setFlagProcesado(boolean flagProcesado) {
        this.flagProcesado = flagProcesado;
    }
    
    public TbDescuentosDesabastecimientoPadron getTbDescuentosDesabastecimientoPadron() {
        return tbDescuentosDesabastecimientoPadron;
    }

    public void setTbDescuentosDesabastecimientoPadron(TbDescuentosDesabastecimientoPadron tbDescuentosDesabastecimientoPadron) {
        this.tbDescuentosDesabastecimientoPadron = tbDescuentosDesabastecimientoPadron;
    }    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPadronDetalle != null ? idPadronDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDescuentosDesabastecimientoPadronDetalle)) {
            return false;
        }
        TbDescuentosDesabastecimientoPadronDetalle other = (TbDescuentosDesabastecimientoPadronDetalle) object;
        if ((this.idPadronDetalle == null && other.idPadronDetalle != null) || (this.idPadronDetalle != null && !this.idPadronDetalle.equals(other.idPadronDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbDescuentosDesabastecimientoPadronDetalle[ idPadronDetalle=" + idPadronDetalle + " ]";
    }
    
}
