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
@Table(name = "tb_recurso_reconsideracion_meses_reclamados")
@NamedQueries({
    @NamedQuery(name = "TbRecursoReconsideracionMesesReclamados.findAll", query = "SELECT t FROM TbRecursoReconsideracionMesesReclamados t"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesReclamados.findByIdCorrRecursoRecosideracionMesesReclamados", query = "SELECT t FROM TbRecursoReconsideracionMesesReclamados t WHERE t.idCorrRecursoRecosideracionMesesReclamados = :idCorrRecursoRecosideracionMesesReclamados"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesReclamados.findByAnioReclamo", query = "SELECT t FROM TbRecursoReconsideracionMesesReclamados t WHERE t.anioReclamo = :anioReclamo"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesReclamados.findByMesReclamo", query = "SELECT t FROM TbRecursoReconsideracionMesesReclamados t WHERE t.mesReclamo = :mesReclamo"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesReclamados.findByMonto", query = "SELECT t FROM TbRecursoReconsideracionMesesReclamados t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesReclamados.findByIdTipoDocumentoPago", query = "SELECT t FROM TbRecursoReconsideracionMesesReclamados t WHERE t.idTipoDocumentoPago = :idTipoDocumentoPago"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesReclamados.findByNumeroDocumento", query = "SELECT t FROM TbRecursoReconsideracionMesesReclamados t WHERE t.numeroDocumento = :numeroDocumento")})
public class TbRecursoReconsideracionMesesReclamados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneratorTbRecursoReconsideracionMesesReclamados")
    @SequenceGenerator(name = "myGeneratorTbRecursoReconsideracionMesesReclamados", sequenceName = "tb_recurso_recosideracion_mes_id_corr_recurso_recosideracio_seq", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_recurso_recosideracion_meses_reclamados")
    private Long idCorrRecursoRecosideracionMesesReclamados;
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
    @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName = "id_corr_recurso_reconsideracion")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbRecursoReconsideracion tbRecursoReconsideracion;

    public TbRecursoReconsideracionMesesReclamados() {
    }

    public TbRecursoReconsideracionMesesReclamados(Long idCorrRecursoRecosideracionMesesReclamados) {
        this.idCorrRecursoRecosideracionMesesReclamados = idCorrRecursoRecosideracionMesesReclamados;
    }

    public TbRecursoReconsideracionMesesReclamados(Long idCorrRecursoRecosideracionMesesReclamados, int anioReclamo, int mesReclamo, BigDecimal monto, int idTipoDocumentoPago, long numeroDocumento) {
        this.idCorrRecursoRecosideracionMesesReclamados = idCorrRecursoRecosideracionMesesReclamados;
        this.anioReclamo = anioReclamo;
        this.mesReclamo = mesReclamo;
        this.monto = monto;
        this.idTipoDocumentoPago = idTipoDocumentoPago;
        this.numeroDocumento = numeroDocumento;
    }

    public Long getIdCorrRecursoRecosideracionMesesReclamados() {
        return idCorrRecursoRecosideracionMesesReclamados;
    }

    public void setIdCorrRecursoRecosideracionMesesReclamados(Long idCorrRecursoRecosideracionMesesReclamados) {
        this.idCorrRecursoRecosideracionMesesReclamados = idCorrRecursoRecosideracionMesesReclamados;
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

    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }

    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecursoRecosideracionMesesReclamados != null ? idCorrRecursoRecosideracionMesesReclamados.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoReconsideracionMesesReclamados)) {
            return false;
        }
        TbRecursoReconsideracionMesesReclamados other = (TbRecursoReconsideracionMesesReclamados) object;
        if ((this.idCorrRecursoRecosideracionMesesReclamados == null && other.idCorrRecursoRecosideracionMesesReclamados != null) || (this.idCorrRecursoRecosideracionMesesReclamados != null && !this.idCorrRecursoRecosideracionMesesReclamados.equals(other.idCorrRecursoRecosideracionMesesReclamados))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRecursoReconsideracionMesesReclamados[ idCorrRecursoRecosideracionMesesReclamados=" + idCorrRecursoRecosideracionMesesReclamados + " ]";
    }
}
