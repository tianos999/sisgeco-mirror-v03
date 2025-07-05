/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
 * @author pjatoche
 */
@Entity
@Table(name = "tb_reclamo_meses_reclamados")
@NamedQueries({
    @NamedQuery(name = "TbReclamoMesesReclamados.findAll", query = "SELECT t FROM TbReclamoMesesReclamados t"),
    @NamedQuery(name = "TbReclamoMesesReclamados.findByIdCorrReclamoMesesReclamados", query = "SELECT t FROM TbReclamoMesesReclamados t WHERE t.idCorrReclamoMesesReclamados = :idCorrReclamoMesesReclamados"),
    @NamedQuery(name = "TbReclamoMesesReclamados.findByAnioReclamo", query = "SELECT t FROM TbReclamoMesesReclamados t WHERE t.anioReclamo = :anioReclamo"),
    @NamedQuery(name = "TbReclamoMesesReclamados.findByMesReclamo", query = "SELECT t FROM TbReclamoMesesReclamados t WHERE t.mesReclamo = :mesReclamo"),
    @NamedQuery(name = "TbReclamoMesesReclamados.findByMonto", query = "SELECT t FROM TbReclamoMesesReclamados t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbReclamoMesesReclamados.findByIdTipoDocumentoPago", query = "SELECT t FROM TbReclamoMesesReclamados t WHERE t.idTipoDocumentoPago = :idTipoDocumentoPago"),
    @NamedQuery(name = "TbReclamoMesesReclamados.findByNumeroDocumento", query = "SELECT t FROM TbReclamoMesesReclamados t WHERE t.numeroDocumento = :numeroDocumento")})
public class TbReclamoMesesReclamados implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_meses_reclamados")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReclamoMesesReclamados")
    @SequenceGenerator(name="myGeneradorTbReclamoMesesReclamados", sequenceName="tb_reclamo_meses_reclamados_id_corr_reclamo_meses_reclamado_seq",allocationSize=1)
    private Long idCorrReclamoMesesReclamados;
    @Basic(optional = false)
    @Column(name = "anio_reclamo")
    private int anioReclamo;
    @Basic(optional = false)
    @Column(name = "mes_reclamo")
    private int mesReclamo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto")
    private BigDecimal monto;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_pago")
    private int idTipoDocumentoPago;
    @Basic(optional = false)
    @Column(name = "numero_documento")
    private long numeroDocumento;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbReclamo tbReclamo;

    public TbReclamoMesesReclamados() {
    }

    public TbReclamoMesesReclamados(Long idCorrReclamoMesesReclamados) {
        this.idCorrReclamoMesesReclamados = idCorrReclamoMesesReclamados;
    }

    public TbReclamoMesesReclamados(Long idCorrReclamoMesesReclamados, int anioReclamo, int mesReclamo, BigDecimal monto, int idTipoDocumentoPago, long numeroDocumento) {
        this.idCorrReclamoMesesReclamados = idCorrReclamoMesesReclamados;
        this.anioReclamo = anioReclamo;
        this.mesReclamo = mesReclamo;
        this.monto = monto;
        this.idTipoDocumentoPago = idTipoDocumentoPago;
        this.numeroDocumento = numeroDocumento;        
    }

    public Long getIdCorrReclamoMesesReclamados() {
        return idCorrReclamoMesesReclamados;
    }

    public void setIdCorrReclamoMesesReclamados(Long idCorrReclamoMesesReclamados) {
        this.idCorrReclamoMesesReclamados = idCorrReclamoMesesReclamados;
    }

    public int getAnioReclamo() {
        return anioReclamo;
    }

    public void setAnioReclamo(int anioReclamo) {
        this.anioReclamo = anioReclamo;
    }

    public int getMesReclamo() {
        return mesReclamo;
    }

    public void setMesReclamo(int mesReclamo) {
        this.mesReclamo = mesReclamo;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public int getIdTipoDocumentoPago() {
        return idTipoDocumentoPago;
    }

    public void setIdTipoDocumentoPago(int idTipoDocumentoPago) {
        this.idTipoDocumentoPago = idTipoDocumentoPago;
    }

    public long getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(long numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoMesesReclamados != null ? idCorrReclamoMesesReclamados.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoMesesReclamados)) {
            return false;
        }
        TbReclamoMesesReclamados other = (TbReclamoMesesReclamados) object;
        if ((this.idCorrReclamoMesesReclamados == null && other.idCorrReclamoMesesReclamados != null) || (this.idCorrReclamoMesesReclamados != null && !this.idCorrReclamoMesesReclamados.equals(other.idCorrReclamoMesesReclamados))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReclamoMesesReclamados[ idCorrReclamoMesesReclamados=" + idCorrReclamoMesesReclamados + " ]";
    }
    
}
