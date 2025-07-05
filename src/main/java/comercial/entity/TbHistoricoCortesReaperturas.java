/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.entity;

import java.io.Serializable;
import java.util.Date;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_historico_cortes_reaperturas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoCortesReaperturas.findAll", query = "SELECT t FROM TbHistoricoCortesReaperturas t"),
    @NamedQuery(name = "TbHistoricoCortesReaperturas.findByIdCorrHistoricoCortesReaperturas", query = "SELECT t FROM TbHistoricoCortesReaperturas t WHERE t.idCorrHistoricoCortesReaperturas = :idCorrHistoricoCortesReaperturas"),
    @NamedQuery(name = "TbHistoricoCortesReaperturas.findByCodTipoAccion", query = "SELECT t FROM TbHistoricoCortesReaperturas t WHERE t.codTipoAccion = :codTipoAccion"),
    @NamedQuery(name = "TbHistoricoCortesReaperturas.findByNumeroProgramaCorte", query = "SELECT t FROM TbHistoricoCortesReaperturas t WHERE t.numeroProgramaCorte = :numeroProgramaCorte"),
    @NamedQuery(name = "TbHistoricoCortesReaperturas.findByFechaCorteReapertura", query = "SELECT t FROM TbHistoricoCortesReaperturas t WHERE t.fechaCorteReapertura = :fechaCorteReapertura"),
    @NamedQuery(name = "TbHistoricoCortesReaperturas.findByFechaRegistro", query = "SELECT t FROM TbHistoricoCortesReaperturas t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbHistoricoCortesReaperturas.findByMotivoSumilla", query = "SELECT t FROM TbHistoricoCortesReaperturas t WHERE t.motivoSumilla = :motivoSumilla"),
    @NamedQuery(name = "TbHistoricoCortesReaperturas.findByIdAccion", query = "SELECT t FROM TbHistoricoCortesReaperturas t WHERE t.idAccion = :idAccion")})
public class TbHistoricoCortesReaperturas implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_historico_cortes_reaperturas")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbHistoricoCortesReaperturas")
    @SequenceGenerator(name="myGeneradorTbHistoricoCortesReaperturas", sequenceName="tb_historico_cortes_reapertur_id_corr_historico_cortes_reap_seq",allocationSize=1)
    private Long idCorrHistoricoCortesReaperturas;
    @Basic(optional = false)
    @Column(name = "cod_tipo_accion")
    private int codTipoAccion;
    @Column(name = "numero_programa_corte")
    private Long numeroProgramaCorte;
    @Basic(optional = false)
    @Column(name = "fecha_corte_reapertura")
    @Temporal(TemporalType.DATE)
    private Date fechaCorteReapertura;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "motivo_sumilla")
    private String motivoSumilla;
    @Basic(optional = false)
    @Column(name = "id_accion")
    private long idAccion;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbHistoricoCortesReaperturas() {
    }

    public TbHistoricoCortesReaperturas(Long idCorrHistoricoCortesReaperturas) {
        this.idCorrHistoricoCortesReaperturas = idCorrHistoricoCortesReaperturas;
    }

    public TbHistoricoCortesReaperturas(Long idCorrHistoricoCortesReaperturas, int codTipoAccion, Date fechaCorteReapertura, Date fechaRegistro, String motivoSumilla, long idAccion) {
        this.idCorrHistoricoCortesReaperturas = idCorrHistoricoCortesReaperturas;
        this.codTipoAccion = codTipoAccion;
        this.fechaCorteReapertura = fechaCorteReapertura;
        this.fechaRegistro = fechaRegistro;
        this.motivoSumilla = motivoSumilla;
        this.idAccion = idAccion;
    }

    public Long getIdCorrHistoricoCortesReaperturas() {
        return idCorrHistoricoCortesReaperturas;
    }

    public void setIdCorrHistoricoCortesReaperturas(Long idCorrHistoricoCortesReaperturas) {
        this.idCorrHistoricoCortesReaperturas = idCorrHistoricoCortesReaperturas;
    }

    public int getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(int codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }

    public Long getNumeroProgramaCorte() {
        return numeroProgramaCorte;
    }

    public void setNumeroProgramaCorte(Long numeroProgramaCorte) {
        this.numeroProgramaCorte = numeroProgramaCorte;
    }

    public Date getFechaCorteReapertura() {
        return fechaCorteReapertura;
    }

    public void setFechaCorteReapertura(Date fechaCorteReapertura) {
        this.fechaCorteReapertura = fechaCorteReapertura;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getMotivoSumilla() {
        return motivoSumilla;
    }

    public void setMotivoSumilla(String motivoSumilla) {
        this.motivoSumilla = motivoSumilla;
    }

    public long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(long idAccion) {
        this.idAccion = idAccion;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrHistoricoCortesReaperturas != null ? idCorrHistoricoCortesReaperturas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoCortesReaperturas)) {
            return false;
        }
        TbHistoricoCortesReaperturas other = (TbHistoricoCortesReaperturas) object;
        if ((this.idCorrHistoricoCortesReaperturas == null && other.idCorrHistoricoCortesReaperturas != null) || (this.idCorrHistoricoCortesReaperturas != null && !this.idCorrHistoricoCortesReaperturas.equals(other.idCorrHistoricoCortesReaperturas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbHistoricoCortesReaperturas[ idCorrHistoricoCortesReaperturas=" + idCorrHistoricoCortesReaperturas + " ]";
    }
    
}
