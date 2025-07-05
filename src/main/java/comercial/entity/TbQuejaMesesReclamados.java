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
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_queja_meses_reclamados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbQuejaMesesReclamados.findAll", query = "SELECT t FROM TbQuejaMesesReclamados t"),
    @NamedQuery(name = "TbQuejaMesesReclamados.findByIdCorrQuejaMesesReclamados", query = "SELECT t FROM TbQuejaMesesReclamados t WHERE t.idCorrQuejaMesesReclamados = :idCorrQuejaMesesReclamados"),
    @NamedQuery(name = "TbQuejaMesesReclamados.findByAnio", query = "SELECT t FROM TbQuejaMesesReclamados t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbQuejaMesesReclamados.findByMes", query = "SELECT t FROM TbQuejaMesesReclamados t WHERE t.mes = :mes"),
    @NamedQuery(name = "TbQuejaMesesReclamados.findByMonto", query = "SELECT t FROM TbQuejaMesesReclamados t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbQuejaMesesReclamados.findByIdTipoDocumentoPago", query = "SELECT t FROM TbQuejaMesesReclamados t WHERE t.idTipoDocumentoPago = :idTipoDocumentoPago")
//    ,@NamedQuery(name = "TbQuejaMesesReclamados.findByNumeroDocumento", query = "SELECT t FROM TbQuejaMesesReclamados t WHERE t.numeroDocumento = :numeroDocumento")
})
public class TbQuejaMesesReclamados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_queja_meses_reclamados")
    private Long idCorrQuejaMesesReclamados;
    @Basic(optional = false)
    @Column(name = "anio")
    private int anio;
    @Basic(optional = false)
    @Column(name = "mes")
    private int mes;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto")
    private BigDecimal monto;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_pago")
    private int idTipoDocumentoPago;
//    @Basic(optional = false)
//    @Column(name = "numero_documento")
//    private long numeroDocumento;
    @JoinColumn(name = "id_corr_queja", referencedColumnName = "id_corr_queja")
    @ManyToOne(optional = false)
    private TbQueja tbQueja;
    @JoinColumn(name = "numero_documento", referencedColumnName = "id_corr_recfac")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)    
    private TbReciboFacturacion tbReciboFacturacion;

    public TbQuejaMesesReclamados() {
    }

    public TbQuejaMesesReclamados(Long idCorrQuejaMesesReclamados) {
        this.idCorrQuejaMesesReclamados = idCorrQuejaMesesReclamados;
    }

    public TbQuejaMesesReclamados(Long idCorrQuejaMesesReclamados, int anio, int mes, BigDecimal monto, int idTipoDocumentoPago) {
        this.idCorrQuejaMesesReclamados = idCorrQuejaMesesReclamados;
        this.anio = anio;
        this.mes = mes;
        this.monto = monto;
        this.idTipoDocumentoPago = idTipoDocumentoPago;        
    }

    public Long getIdCorrQuejaMesesReclamados() {
        return idCorrQuejaMesesReclamados;
    }

    public void setIdCorrQuejaMesesReclamados(Long idCorrQuejaMesesReclamados) {
        this.idCorrQuejaMesesReclamados = idCorrQuejaMesesReclamados;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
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
//
//    public long getNumeroDocumento() {
//        return numeroDocumento;
//    }
//
//    public void setNumeroDocumento(long numeroDocumento) {
//        this.numeroDocumento = numeroDocumento;
//    }

    public TbQueja getTbQueja() {
        return tbQueja;
    }

    public void setTbQueja(TbQueja tbQueja) {
        this.tbQueja = tbQueja;
    }

    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrQuejaMesesReclamados != null ? idCorrQuejaMesesReclamados.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbQuejaMesesReclamados)) {
            return false;
        }
        TbQuejaMesesReclamados other = (TbQuejaMesesReclamados) object;
        if ((this.idCorrQuejaMesesReclamados == null && other.idCorrQuejaMesesReclamados != null) || (this.idCorrQuejaMesesReclamados != null && !this.idCorrQuejaMesesReclamados.equals(other.idCorrQuejaMesesReclamados))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbQuejaMesesReclamados[ idCorrQuejaMesesReclamados=" + idCorrQuejaMesesReclamados + " ]";
    }
    
}
