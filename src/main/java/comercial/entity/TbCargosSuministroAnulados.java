/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_cargos_suministro_anulados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCargosSuministroAnulados.findAll", query = "SELECT t FROM TbCargosSuministroAnulados t"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByIdCorrCargosSuministroAnulados", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.idCorrCargosSuministroAnulados = :idCorrCargosSuministroAnulados"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByNumInscripcion", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByIdConcepto", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.idConcepto = :idConcepto"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByMonto", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByIdCorrHistoricoFacturacion", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.idCorrHistoricoFacturacion = :idCorrHistoricoFacturacion"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByIdPeriodoAnio", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByIdPeriodoMes", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByFechaRegistro", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByIdUsuarioRegistro", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByFechaAnulacion", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.fechaAnulacion = :fechaAnulacion"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByIdUsuarioAnulacion", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.idUsuarioAnulacion = :idUsuarioAnulacion"),
    @NamedQuery(name = "TbCargosSuministroAnulados.findByIdCorrCompraVales", query = "SELECT t FROM TbCargosSuministroAnulados t WHERE t.idCorrCompraVales = :idCorrCompraVales")})
public class TbCargosSuministroAnulados implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_cargos_suministro_anulados")
    private Long idCorrCargosSuministroAnulados;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_concepto")
    private long idConcepto;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto")
    private BigDecimal monto;
    @Column(name = "id_corr_historico_facturacion")
    private Long idCorrHistoricoFacturacion;
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Basic(optional = false)
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Basic(optional = false)
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    @Column(name = "id_corr_compra_vales")
    private Long idCorrCompraVales;
    @Basic(optional = false)
    @Column(name = "observacion")
    private String observacion;

    public TbCargosSuministroAnulados() {
    }

    public TbCargosSuministroAnulados(Long idCorrCargosSuministroAnulados) {
        this.idCorrCargosSuministroAnulados = idCorrCargosSuministroAnulados;
    }

    public TbCargosSuministroAnulados(Long idCorrCargosSuministroAnulados, long numInscripcion, long idConcepto, BigDecimal monto, int idPeriodoAnio, int idPeriodoMes, Date fechaRegistro, String idUsuarioRegistro, Date fechaAnulacion, String idUsuarioAnulacion) {
        this.idCorrCargosSuministroAnulados = idCorrCargosSuministroAnulados;
        this.numInscripcion = numInscripcion;
        this.idConcepto = idConcepto;
        this.monto = monto;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.fechaAnulacion = fechaAnulacion;
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public Long getIdCorrCargosSuministroAnulados() {
        return idCorrCargosSuministroAnulados;
    }

    public void setIdCorrCargosSuministroAnulados(Long idCorrCargosSuministroAnulados) {
        this.idCorrCargosSuministroAnulados = idCorrCargosSuministroAnulados;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public Long getIdCorrHistoricoFacturacion() {
        return idCorrHistoricoFacturacion;
    }

    public void setIdCorrHistoricoFacturacion(Long idCorrHistoricoFacturacion) {
        this.idCorrHistoricoFacturacion = idCorrHistoricoFacturacion;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public Long getIdCorrCompraVales() {
        return idCorrCompraVales;
    }

    public void setIdCorrCompraVales(Long idCorrCompraVales) {
        this.idCorrCompraVales = idCorrCompraVales;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCargosSuministroAnulados != null ? idCorrCargosSuministroAnulados.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCargosSuministroAnulados)) {
            return false;
        }
        TbCargosSuministroAnulados other = (TbCargosSuministroAnulados) object;
        if ((this.idCorrCargosSuministroAnulados == null && other.idCorrCargosSuministroAnulados != null) || (this.idCorrCargosSuministroAnulados != null && !this.idCorrCargosSuministroAnulados.equals(other.idCorrCargosSuministroAnulados))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbCargosSuministroAnulados[ idCorrCargosSuministroAnulados=" + idCorrCargosSuministroAnulados + " ]";
    }
    
}
