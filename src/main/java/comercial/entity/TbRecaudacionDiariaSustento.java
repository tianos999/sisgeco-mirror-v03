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
 * @author Matrix
 */
@Entity
@Table(name = "tb_recaudacion_diaria_sustento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecaudacionDiariaSustento.findAll", query = "SELECT t FROM TbRecaudacionDiariaSustento t"),
    @NamedQuery(name = "TbRecaudacionDiariaSustento.findByIdCorrRecaudacionDiariaSustento", query = "SELECT t FROM TbRecaudacionDiariaSustento t WHERE t.idCorrRecaudacionDiariaSustento = :idCorrRecaudacionDiariaSustento"),
    @NamedQuery(name = "TbRecaudacionDiariaSustento.findByMontoUtilizado", query = "SELECT t FROM TbRecaudacionDiariaSustento t WHERE t.montoUtilizado = :montoUtilizado"),
    @NamedQuery(name = "TbRecaudacionDiariaSustento.findByNumeroOperacionPos", query = "SELECT t FROM TbRecaudacionDiariaSustento t WHERE t.numeroOperacionPos = :numeroOperacionPos")})
public class TbRecaudacionDiariaSustento implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_corr_recaudacion_diaria_sustento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbRecaudacionDiariaSustento")
    @SequenceGenerator(name="myGeneradorTbRecaudacionDiariaSustento", sequenceName="tb_recaudacion_diaria_sustent_id_corr_recaudacion_diaria_su_seq",allocationSize=1)
    private Long idCorrRecaudacionDiariaSustento;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_utilizado")
    private BigDecimal montoUtilizado;
    @Column(name = "numero_operacion_pos")
    private Long numeroOperacionPos;
    @JoinColumn(name = "id_corr_tipo_pago_recibo", referencedColumnName = "id_corr_tipo_pago_recibo")
    @ManyToOne(optional = false)
    private TbTipoPagoRecibo tbTipoPagoRecibo;
    @JoinColumn(name = "id_corr_recaudacion_diaria", referencedColumnName = "id_corr_recaudacion_diaria")
    @ManyToOne(optional = false)
    private TbRecaudacionDiaria tbRecaudacionDiaria;
    @JoinColumn(name = "id_corr_cheque", referencedColumnName = "id_corr_cheque")
    @ManyToOne
    private TbCheque tbCheque;

    public TbRecaudacionDiariaSustento() {
    }

    public TbRecaudacionDiariaSustento(Long idCorrRecaudacionDiariaSustento) {
        this.idCorrRecaudacionDiariaSustento = idCorrRecaudacionDiariaSustento;
    }

    public TbRecaudacionDiariaSustento(Long idCorrRecaudacionDiariaSustento, BigDecimal montoUtilizado) {
        this.idCorrRecaudacionDiariaSustento = idCorrRecaudacionDiariaSustento;
        this.montoUtilizado = montoUtilizado;
    }

    public Long getIdCorrRecaudacionDiariaSustento() {
        return idCorrRecaudacionDiariaSustento;
    }

    public void setIdCorrRecaudacionDiariaSustento(Long idCorrRecaudacionDiariaSustento) {
        this.idCorrRecaudacionDiariaSustento = idCorrRecaudacionDiariaSustento;
    }

    public BigDecimal getMontoUtilizado() {
        return montoUtilizado;
    }

    public void setMontoUtilizado(BigDecimal montoUtilizado) {
        this.montoUtilizado = montoUtilizado;
    }

    public Long getNumeroOperacionPos() {
        return numeroOperacionPos;
    }

    public void setNumeroOperacionPos(Long numeroOperacionPos) {
        this.numeroOperacionPos = numeroOperacionPos;
    }

    public TbTipoPagoRecibo getTbTipoPagoRecibo() {
        return tbTipoPagoRecibo;
    }

    public void setTbTipoPagoRecibo(TbTipoPagoRecibo tbTipoPagoRecibo) {
        this.tbTipoPagoRecibo = tbTipoPagoRecibo;
    }

    public TbRecaudacionDiaria getTbRecaudacionDiaria() {
        return tbRecaudacionDiaria;
    }

    public void setTbRecaudacionDiaria(TbRecaudacionDiaria tbRecaudacionDiaria) {
        this.tbRecaudacionDiaria = tbRecaudacionDiaria;
    }

    public TbCheque getTbCheque() {
        return tbCheque;
    }

    public void setTbCheque(TbCheque tbCheque) {
        this.tbCheque = tbCheque;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecaudacionDiariaSustento != null ? idCorrRecaudacionDiariaSustento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecaudacionDiariaSustento)) {
            return false;
        }
        TbRecaudacionDiariaSustento other = (TbRecaudacionDiariaSustento) object;
        if ((this.idCorrRecaudacionDiariaSustento == null && other.idCorrRecaudacionDiariaSustento != null) || (this.idCorrRecaudacionDiariaSustento != null && !this.idCorrRecaudacionDiariaSustento.equals(other.idCorrRecaudacionDiariaSustento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgecopruebas.TbRecaudacionDiariaSustento[ idCorrRecaudacionDiariaSustento=" + idCorrRecaudacionDiariaSustento + " ]";
    }
    
}
