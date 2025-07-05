/*
 * To change this template, choose Tools | Templates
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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author christian
 */
@Entity
@Table(name = "tb_convenio_deuda_parametros_autorizados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConvenioDeudaParametrosAutorizados.findAll", query = "SELECT t FROM TbConvenioDeudaParametrosAutorizados t"),
    @NamedQuery(name = "TbConvenioDeudaParametrosAutorizados.findByIdCorrTbConvenioDeudaParametrosAutorizados", query = "SELECT t FROM TbConvenioDeudaParametrosAutorizados t WHERE t.idCorrTbConvenioDeudaParametrosAutorizados = :idCorrTbConvenioDeudaParametrosAutorizados"),
    @NamedQuery(name = "TbConvenioDeudaParametrosAutorizados.findByNumInscripcion", query = "SELECT t FROM TbConvenioDeudaParametrosAutorizados t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbConvenioDeudaParametrosAutorizados.findByDniUsuarioAutoriza", query = "SELECT t FROM TbConvenioDeudaParametrosAutorizados t WHERE t.dniUsuarioAutoriza = :dniUsuarioAutoriza"),
    @NamedQuery(name = "TbConvenioDeudaParametrosAutorizados.findByFechaRegistro", query = "SELECT t FROM TbConvenioDeudaParametrosAutorizados t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbConvenioDeudaParametrosAutorizados.findByFlagAutorizaCuotaInicial", query = "SELECT t FROM TbConvenioDeudaParametrosAutorizados t WHERE t.flagAutorizaCuotaInicial = :flagAutorizaCuotaInicial"),
    @NamedQuery(name = "TbConvenioDeudaParametrosAutorizados.findByFlagAutorizaNumeroCuotas", query = "SELECT t FROM TbConvenioDeudaParametrosAutorizados t WHERE t.flagAutorizaNumeroCuotas = :flagAutorizaNumeroCuotas"),
    @NamedQuery(name = "TbConvenioDeudaParametrosAutorizados.findByFlagConvenioGenerado", query = "SELECT t FROM TbConvenioDeudaParametrosAutorizados t WHERE t.flagConvenioGenerado = :flagConvenioGenerado")})
public class TbConvenioDeudaParametrosAutorizados implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_tb_convenio_deuda_parametros_autorizados")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConvenioDeudaParametrosAutorizados")
    @SequenceGenerator(name = "myGeneradorTbConvenioDeudaParametrosAutorizados", sequenceName = "tb_convenio_deuda_parametros__id_corr_tb_convenio_deuda_par_seq", allocationSize = 1)
    private Long idCorrTbConvenioDeudaParametrosAutorizados;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "dni_usuario_autoriza")
    private String dniUsuarioAutoriza;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_autoriza_cuota_inicial")
    private boolean flagAutorizaCuotaInicial;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_autoriza_numero_cuotas")
    private boolean flagAutorizaNumeroCuotas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_convenio_generado")
    private boolean flagConvenioGenerado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_permite_un_recibo")
    private boolean flagPermiteUnRecibo;

    public TbConvenioDeudaParametrosAutorizados() {
    }

    public TbConvenioDeudaParametrosAutorizados(Long idCorrTbConvenioDeudaParametrosAutorizados) {
        this.idCorrTbConvenioDeudaParametrosAutorizados = idCorrTbConvenioDeudaParametrosAutorizados;
    }

    public TbConvenioDeudaParametrosAutorizados(Long idCorrTbConvenioDeudaParametrosAutorizados, long numInscripcion, String dniUsuarioAutoriza, Date fechaRegistro, boolean flagAutorizaCuotaInicial, boolean flagAutorizaNumeroCuotas, boolean flagConvenioGenerado,boolean flagPermiteUnRecibo) {
        this.idCorrTbConvenioDeudaParametrosAutorizados = idCorrTbConvenioDeudaParametrosAutorizados;
        this.numInscripcion = numInscripcion;
        this.dniUsuarioAutoriza = dniUsuarioAutoriza;
        this.fechaRegistro = fechaRegistro;
        this.flagAutorizaCuotaInicial = flagAutorizaCuotaInicial;
        this.flagAutorizaNumeroCuotas = flagAutorizaNumeroCuotas;
        this.flagConvenioGenerado = flagConvenioGenerado;
        this.flagPermiteUnRecibo=flagPermiteUnRecibo;
    }

    public Long getIdCorrTbConvenioDeudaParametrosAutorizados() {
        return idCorrTbConvenioDeudaParametrosAutorizados;
    }

    public void setIdCorrTbConvenioDeudaParametrosAutorizados(Long idCorrTbConvenioDeudaParametrosAutorizados) {
        this.idCorrTbConvenioDeudaParametrosAutorizados = idCorrTbConvenioDeudaParametrosAutorizados;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDniUsuarioAutoriza() {
        return dniUsuarioAutoriza;
    }

    public void setDniUsuarioAutoriza(String dniUsuarioAutoriza) {
        this.dniUsuarioAutoriza = dniUsuarioAutoriza;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean getFlagAutorizaCuotaInicial() {
        return flagAutorizaCuotaInicial;
    }

    public void setFlagAutorizaCuotaInicial(boolean flagAutorizaCuotaInicial) {
        this.flagAutorizaCuotaInicial = flagAutorizaCuotaInicial;
    }

    public boolean getFlagAutorizaNumeroCuotas() {
        return flagAutorizaNumeroCuotas;
    }

    public void setFlagAutorizaNumeroCuotas(boolean flagAutorizaNumeroCuotas) {
        this.flagAutorizaNumeroCuotas = flagAutorizaNumeroCuotas;
    }

    public boolean getFlagConvenioGenerado() {
        return flagConvenioGenerado;
    }

    public void setFlagConvenioGenerado(boolean flagConvenioGenerado) {
        this.flagConvenioGenerado = flagConvenioGenerado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbConvenioDeudaParametrosAutorizados != null ? idCorrTbConvenioDeudaParametrosAutorizados.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenioDeudaParametrosAutorizados)) {
            return false;
        }
        TbConvenioDeudaParametrosAutorizados other = (TbConvenioDeudaParametrosAutorizados) object;
        if ((this.idCorrTbConvenioDeudaParametrosAutorizados == null && other.idCorrTbConvenioDeudaParametrosAutorizados != null) || (this.idCorrTbConvenioDeudaParametrosAutorizados != null && !this.idCorrTbConvenioDeudaParametrosAutorizados.equals(other.idCorrTbConvenioDeudaParametrosAutorizados))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "test.dao.TbConvenioDeudaParametrosAutorizados[ idCorrTbConvenioDeudaParametrosAutorizados=" + idCorrTbConvenioDeudaParametrosAutorizados + " ]";
    }

    public boolean isFlagPermiteUnRecibo() {
        return flagPermiteUnRecibo;
    }

    public void setFlagPermiteUnRecibo(boolean flagPermiteUnRecibo) {
        this.flagPermiteUnRecibo = flagPermiteUnRecibo;
    }
    
}
