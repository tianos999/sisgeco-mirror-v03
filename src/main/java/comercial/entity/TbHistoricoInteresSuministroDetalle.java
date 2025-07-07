/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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
 * @author jacostap
 */
@Entity
@Table(name = "tb_historico_interes_suministro_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoInteresSuministroDetalle.findAll", query = "SELECT t FROM TbHistoricoInteresSuministroDetalle t"),
    @NamedQuery(name = "TbHistoricoInteresSuministroDetalle.findByNumHistoricoDetalleInteres", query = "SELECT t FROM TbHistoricoInteresSuministroDetalle t WHERE t.numHistoricoDetalleInteres = :numHistoricoDetalleInteres"),
    @NamedQuery(name = "TbHistoricoInteresSuministroDetalle.findByIdCorrDocumento", query = "SELECT t FROM TbHistoricoInteresSuministroDetalle t WHERE t.idCorrDocumento = :idCorrDocumento"),
    @NamedQuery(name = "TbHistoricoInteresSuministroDetalle.findByIdTipoDocumento", query = "SELECT t FROM TbHistoricoInteresSuministroDetalle t WHERE t.idTipoDocumento = :idTipoDocumento"),
    @NamedQuery(name = "TbHistoricoInteresSuministroDetalle.findByDescripcionTipoDocumento", query = "SELECT t FROM TbHistoricoInteresSuministroDetalle t WHERE t.descripcionTipoDocumento = :descripcionTipoDocumento"),
    @NamedQuery(name = "TbHistoricoInteresSuministroDetalle.findByIdConcepto", query = "SELECT t FROM TbHistoricoInteresSuministroDetalle t WHERE t.idConcepto = :idConcepto"),
    @NamedQuery(name = "TbHistoricoInteresSuministroDetalle.findByMontoCargado", query = "SELECT t FROM TbHistoricoInteresSuministroDetalle t WHERE t.montoCargado = :montoCargado"),
    @NamedQuery(name = "TbHistoricoInteresSuministroDetalle.findByIdCorrConvenio", query = "SELECT t FROM TbHistoricoInteresSuministroDetalle t WHERE t.idCorrConvenio = :idCorrConvenio"),
    @NamedQuery(name = "TbHistoricoInteresSuministroDetalle.findByNumCuota", query = "SELECT t FROM TbHistoricoInteresSuministroDetalle t WHERE t.numCuota = :numCuota")})
public class TbHistoricoInteresSuministroDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_historico_detalle_interes")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbHistoricoInteresSuministroDetalle")
    @SequenceGenerator(name="myGeneradorTbHistoricoInteresSuministroDetalle", sequenceName="tb_historico_interes_suminist_num_historico_detalle_interes_seq",allocationSize=1)
    private Long numHistoricoDetalleInteres;
    @Basic(optional = false)
    @Column(name = "id_corr_documento")
    private long idCorrDocumento;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento")
    private int idTipoDocumento;
    @Basic(optional = false)
    @Column(name = "descripcion_tipo_documento")
    private String descripcionTipoDocumento;
    @Basic(optional = false)
    @Column(name = "id_concepto")
    private long idConcepto;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_cargado")
    private BigDecimal montoCargado;
    @Column(name = "id_corr_convenio")
    private BigInteger idCorrConvenio;
    @Column(name = "num_cuota")
    private Integer numCuota;
    @JoinColumn(name = "num_historico_interes_suministro", referencedColumnName = "num_historico_interes_suministro")
    @ManyToOne(optional = false)
    private TbHistoricoInteresSuministro tbHistoricoInteresSuministro;

    public TbHistoricoInteresSuministroDetalle() {
    }

    public TbHistoricoInteresSuministroDetalle(Long numHistoricoDetalleInteres) {
        this.numHistoricoDetalleInteres = numHistoricoDetalleInteres;
    }

    public TbHistoricoInteresSuministroDetalle(Long numHistoricoDetalleInteres, long idCorrDocumento, int idTipoDocumento, String descripcionTipoDocumento, long idConcepto, BigDecimal montoCargado) {
        this.numHistoricoDetalleInteres = numHistoricoDetalleInteres;
        this.idCorrDocumento = idCorrDocumento;
        this.idTipoDocumento = idTipoDocumento;
        this.descripcionTipoDocumento = descripcionTipoDocumento;
        this.idConcepto = idConcepto;
        this.montoCargado = montoCargado;
    }

    public Long getNumHistoricoDetalleInteres() {
        return numHistoricoDetalleInteres;
    }

    public void setNumHistoricoDetalleInteres(Long numHistoricoDetalleInteres) {
        this.numHistoricoDetalleInteres = numHistoricoDetalleInteres;
    }

    public long getIdCorrDocumento() {
        return idCorrDocumento;
    }

    public void setIdCorrDocumento(long idCorrDocumento) {
        this.idCorrDocumento = idCorrDocumento;
    }

    public int getIdTipoDocumento() {
        return idTipoDocumento;
    }

    public void setIdTipoDocumento(int idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public String getDescripcionTipoDocumento() {
        return descripcionTipoDocumento;
    }

    public void setDescripcionTipoDocumento(String descripcionTipoDocumento) {
        this.descripcionTipoDocumento = descripcionTipoDocumento;
    }

    public long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public BigDecimal getMontoCargado() {
        return montoCargado;
    }

    public void setMontoCargado(BigDecimal montoCargado) {
        this.montoCargado = montoCargado;
    }

    public BigInteger getIdCorrConvenio() {
        return idCorrConvenio;
    }

    public void setIdCorrConvenio(BigInteger idCorrConvenio) {
        this.idCorrConvenio = idCorrConvenio;
    }

    public Integer getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(Integer numCuota) {
        this.numCuota = numCuota;
    }

    public TbHistoricoInteresSuministro getTbHistoricoInteresSuministro() {
        return tbHistoricoInteresSuministro;
    }

    public void setTbHistoricoInteresSuministro(TbHistoricoInteresSuministro tbHistoricoInteresSuministro) {
        this.tbHistoricoInteresSuministro = tbHistoricoInteresSuministro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numHistoricoDetalleInteres != null ? numHistoricoDetalleInteres.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoInteresSuministroDetalle)) {
            return false;
        }
        TbHistoricoInteresSuministroDetalle other = (TbHistoricoInteresSuministroDetalle) object;
        if ((this.numHistoricoDetalleInteres == null && other.numHistoricoDetalleInteres != null) || (this.numHistoricoDetalleInteres != null && !this.numHistoricoDetalleInteres.equals(other.numHistoricoDetalleInteres))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbHistoricoInteresSuministroDetalle[ numHistoricoDetalleInteres=" + numHistoricoDetalleInteres + " ]";
    }
    
}
