/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_analisis_estadistico_periodo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findAll", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByIdPeriodo", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.tbAnalisisEstadisticoPeriodoPK.idPeriodo = :idPeriodo"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByNumInscripcion", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.tbAnalisisEstadisticoPeriodoPK.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByIdProvincia", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByIdDistrito", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc1Pt", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec1Pt = :ec1Pt"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc1Pua", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec1Pua = :ec1Pua"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc1T2", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec1T2 = :ec1T2"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc1T6", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec1T6 = :ec1T6"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc1M1", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec1M1 = :ec1M1"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc1B1", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec1B1 = :ec1B1"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc2M2", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec2M2 = :ec2M2"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc2PromV", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec2PromV = :ec2PromV"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc2PromT", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec2PromT = :ec2PromT"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc2N", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec2N = :ec2N"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByEc2B2", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.ec2B2 = :ec2B2"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByPeriodoIniUsuario", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.periodoIniUsuario = :periodoIniUsuario"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByPeriodoFinUsuario", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.periodoFinUsuario = :periodoFinUsuario"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByIdTipoAnalisisT", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.idTipoAnalisisT = :idTipoAnalisisT"),
    @NamedQuery(name = "TbAnalisisEstadisticoPeriodo.findByIdCategoria", query = "SELECT t FROM TbAnalisisEstadisticoPeriodo t WHERE t.idCategoria = :idCategoria")})
public class TbAnalisisEstadisticoPeriodo implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbAnalisisEstadisticoPeriodoPK tbAnalisisEstadisticoPeriodoPK;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "ec1_pt")
    private Double ec1Pt;
    @Column(name = "ec1_pua")
    private Double ec1Pua;
    @Column(name = "ec1_t_2")
    private Double ec1T2;
    @Column(name = "ec1_t_6")
    private Double ec1T6;
    @Column(name = "ec1_m1")
    private Double ec1M1;
    @Column(name = "ec1_b1")
    private Double ec1B1;
    @Column(name = "ec2_m2")
    private Double ec2M2;
    @Column(name = "ec2_prom_v")
    private Double ec2PromV;
    @Column(name = "ec2_prom_t")
    private Double ec2PromT;
    @Column(name = "ec2_n")
    private Double ec2N;
    @Column(name = "ec2_b2")
    private Double ec2B2;
    @Size(max = 6)
    @Column(name = "periodo_ini_usuario")
    private String periodoIniUsuario;
    @Size(max = 6)
    @Column(name = "periodo_fin_usuario")
    private String periodoFinUsuario;
    @Size(max = 18)
    @Column(name = "id_tipo_analisis_t")
    private String idTipoAnalisisT;
    @Column(name = "id_categoria")
    private Integer idCategoria;

    public TbAnalisisEstadisticoPeriodo() {
    }

    public TbAnalisisEstadisticoPeriodo(TbAnalisisEstadisticoPeriodoPK tbAnalisisEstadisticoPeriodoPK) {
        this.tbAnalisisEstadisticoPeriodoPK = tbAnalisisEstadisticoPeriodoPK;
    }

    public TbAnalisisEstadisticoPeriodo(TbAnalisisEstadisticoPeriodoPK tbAnalisisEstadisticoPeriodoPK, int idProvincia, int idDistrito) {
        this.tbAnalisisEstadisticoPeriodoPK = tbAnalisisEstadisticoPeriodoPK;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
    }

    public TbAnalisisEstadisticoPeriodo(String idPeriodo, long numInscripcion) {
        this.tbAnalisisEstadisticoPeriodoPK = new TbAnalisisEstadisticoPeriodoPK(idPeriodo, numInscripcion);
    }

    public TbAnalisisEstadisticoPeriodoPK getTbAnalisisEstadisticoPeriodoPK() {
        return tbAnalisisEstadisticoPeriodoPK;
    }

    public void setTbAnalisisEstadisticoPeriodoPK(TbAnalisisEstadisticoPeriodoPK tbAnalisisEstadisticoPeriodoPK) {
        this.tbAnalisisEstadisticoPeriodoPK = tbAnalisisEstadisticoPeriodoPK;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Double getEc1Pt() {
        return ec1Pt;
    }

    public void setEc1Pt(Double ec1Pt) {
        this.ec1Pt = ec1Pt;
    }

    public Double getEc1Pua() {
        return ec1Pua;
    }

    public void setEc1Pua(Double ec1Pua) {
        this.ec1Pua = ec1Pua;
    }

    public Double getEc1T2() {
        return ec1T2;
    }

    public void setEc1T2(Double ec1T2) {
        this.ec1T2 = ec1T2;
    }

    public Double getEc1T6() {
        return ec1T6;
    }

    public void setEc1T6(Double ec1T6) {
        this.ec1T6 = ec1T6;
    }

    public Double getEc1M1() {
        return ec1M1;
    }

    public void setEc1M1(Double ec1M1) {
        this.ec1M1 = ec1M1;
    }

    public Double getEc1B1() {
        return ec1B1;
    }

    public void setEc1B1(Double ec1B1) {
        this.ec1B1 = ec1B1;
    }

    public Double getEc2M2() {
        return ec2M2;
    }

    public void setEc2M2(Double ec2M2) {
        this.ec2M2 = ec2M2;
    }

    public Double getEc2PromV() {
        return ec2PromV;
    }

    public void setEc2PromV(Double ec2PromV) {
        this.ec2PromV = ec2PromV;
    }

    public Double getEc2PromT() {
        return ec2PromT;
    }

    public void setEc2PromT(Double ec2PromT) {
        this.ec2PromT = ec2PromT;
    }

    public Double getEc2N() {
        return ec2N;
    }

    public void setEc2N(Double ec2N) {
        this.ec2N = ec2N;
    }

    public Double getEc2B2() {
        return ec2B2;
    }

    public void setEc2B2(Double ec2B2) {
        this.ec2B2 = ec2B2;
    }

    public String getPeriodoIniUsuario() {
        return periodoIniUsuario;
    }

    public void setPeriodoIniUsuario(String periodoIniUsuario) {
        this.periodoIniUsuario = periodoIniUsuario;
    }

    public String getPeriodoFinUsuario() {
        return periodoFinUsuario;
    }

    public void setPeriodoFinUsuario(String periodoFinUsuario) {
        this.periodoFinUsuario = periodoFinUsuario;
    }

    public String getIdTipoAnalisisT() {
        return idTipoAnalisisT;
    }

    public void setIdTipoAnalisisT(String idTipoAnalisisT) {
        this.idTipoAnalisisT = idTipoAnalisisT;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbAnalisisEstadisticoPeriodoPK != null ? tbAnalisisEstadisticoPeriodoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAnalisisEstadisticoPeriodo)) {
            return false;
        }
        TbAnalisisEstadisticoPeriodo other = (TbAnalisisEstadisticoPeriodo) object;
        if ((this.tbAnalisisEstadisticoPeriodoPK == null && other.tbAnalisisEstadisticoPeriodoPK != null) || (this.tbAnalisisEstadisticoPeriodoPK != null && !this.tbAnalisisEstadisticoPeriodoPK.equals(other.tbAnalisisEstadisticoPeriodoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAnalisisEstadisticoPeriodo[ tbAnalisisEstadisticoPeriodoPK=" + tbAnalisisEstadisticoPeriodoPK + " ]";
    }
    
}
