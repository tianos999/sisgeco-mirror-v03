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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_ficha_ecoeficiencia_periodo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaEcoeficienciaPeriodo.findAll", query = "SELECT t FROM TbFichaEcoeficienciaPeriodo t"),
    @NamedQuery(name = "TbFichaEcoeficienciaPeriodo.findByIdCorrPeriodoEcoeficiencia", query = "SELECT t FROM TbFichaEcoeficienciaPeriodo t WHERE t.idCorrPeriodoEcoeficiencia = :idCorrPeriodoEcoeficiencia"),
    @NamedQuery(name = "TbFichaEcoeficienciaPeriodo.findByIdPeriodoAnio", query = "SELECT t FROM TbFichaEcoeficienciaPeriodo t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbFichaEcoeficienciaPeriodo.findByIdPeriodoMes", query = "SELECT t FROM TbFichaEcoeficienciaPeriodo t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbFichaEcoeficienciaPeriodo.findByAnioMes", query = "SELECT t FROM TbFichaEcoeficienciaPeriodo t WHERE t.idPeriodoAnio = :idPeriodoAnio AND t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbFichaEcoeficienciaPeriodo.findByFlagCerrado", query = "SELECT t FROM TbFichaEcoeficienciaPeriodo t WHERE t.flagCerrado = :flagCerrado")})
public class TbFichaEcoeficienciaPeriodo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_periodo_ecoeficiencia")
    private Integer idCorrPeriodoEcoeficiencia;
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @Column(name = "flag_cerrado")
    private boolean flagCerrado;
     @Column(name = "usuario_registro_cierre")
    private String usuarioRegistroCierre;
    @Column(name = "fecha_registro_cierre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroCierre;

    public TbFichaEcoeficienciaPeriodo() {
    }

    public TbFichaEcoeficienciaPeriodo(Integer idCorrPeriodoEcoeficiencia) {
        this.idCorrPeriodoEcoeficiencia = idCorrPeriodoEcoeficiencia;
    }

    public TbFichaEcoeficienciaPeriodo(Integer idCorrPeriodoEcoeficiencia, int idPeriodoAnio, int idPeriodoMes, boolean flagCerrado) {
        this.idCorrPeriodoEcoeficiencia = idCorrPeriodoEcoeficiencia;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.flagCerrado = flagCerrado;
    }

    public Integer getIdCorrPeriodoEcoeficiencia() {
        return idCorrPeriodoEcoeficiencia;
    }

    public void setIdCorrPeriodoEcoeficiencia(Integer idCorrPeriodoEcoeficiencia) {
        this.idCorrPeriodoEcoeficiencia = idCorrPeriodoEcoeficiencia;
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

    public boolean getFlagCerrado() {
        return flagCerrado;
    }

    public void setFlagCerrado(boolean flagCerrado) {
        this.flagCerrado = flagCerrado;
    }

    public String getUsuarioRegistroCierre() {
        return usuarioRegistroCierre;
    }

    public void setUsuarioRegistroCierre(String usuarioRegistroCierre) {
        this.usuarioRegistroCierre = usuarioRegistroCierre;
    }

    public Date getFechaRegistroCierre() {
        return fechaRegistroCierre;
    }

    public void setFechaRegistroCierre(Date fechaRegistroCierre) {
        this.fechaRegistroCierre = fechaRegistroCierre;
    }
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrPeriodoEcoeficiencia != null ? idCorrPeriodoEcoeficiencia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaEcoeficienciaPeriodo)) {
            return false;
        }
        TbFichaEcoeficienciaPeriodo other = (TbFichaEcoeficienciaPeriodo) object;
        if ((this.idCorrPeriodoEcoeficiencia == null && other.idCorrPeriodoEcoeficiencia != null) || (this.idCorrPeriodoEcoeficiencia != null && !this.idCorrPeriodoEcoeficiencia.equals(other.idCorrPeriodoEcoeficiencia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbFichaEcoeficienciaPeriodo[ idCorrPeriodoEcoeficiencia=" + idCorrPeriodoEcoeficiencia + " ]";
    }
    
}
