/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_supervisor")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSupervisor.findAll", query = "SELECT t FROM TbSupervisor t"),
    @NamedQuery(name = "TbSupervisor.findByIdCorrTbSupervisor", query = "SELECT t FROM TbSupervisor t WHERE t.idCorrTbSupervisor = :idCorrTbSupervisor"),
    @NamedQuery(name = "TbSupervisor.findByDniSupervisor", query = "SELECT t FROM TbSupervisor t WHERE t.dniSupervisor = :dniSupervisor"),
    @NamedQuery(name = "TbSupervisor.findByNombres", query = "SELECT t FROM TbSupervisor t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbSupervisor.findByFlagHabilitado", query = "SELECT t FROM TbSupervisor t WHERE t.flagHabilitado = :flagHabilitado")})
public class TbSupervisor implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_tb_supervisor")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSupervisor")
    @SequenceGenerator(name = "myGeneradorTbSupervisor", sequenceName = "se_corr_tb_supervisor", allocationSize = 1)
    private Long idCorrTbSupervisor;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "dni_supervisor")
    private String dniSupervisor;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_admin")
    private boolean flagAdmin;
    @JoinColumn(name = "id_corr_oficina_recaudacion", referencedColumnName = "id_corr_oficina_recaudacion")
    @ManyToOne
    private TbOficinaRecaudacion tbOficinaRecaudacion;

    public TbSupervisor() {
    }

    public TbSupervisor(Long idCorrTbSupervisor) {
        this.idCorrTbSupervisor = idCorrTbSupervisor;
    }

    public TbSupervisor(Long idCorrTbSupervisor, String dniSupervisor, String nombres, boolean flagHabilitado) {
        this.idCorrTbSupervisor = idCorrTbSupervisor;
        this.dniSupervisor = dniSupervisor;
        this.nombres = nombres;
        this.flagHabilitado = flagHabilitado;
    }

    public Long getIdCorrTbSupervisor() {
        return idCorrTbSupervisor;
    }

    public void setIdCorrTbSupervisor(Long idCorrTbSupervisor) {
        this.idCorrTbSupervisor = idCorrTbSupervisor;
    }

    public String getDniSupervisor() {
        return dniSupervisor;
    }

    public void setDniSupervisor(String dniSupervisor) {
        this.dniSupervisor = dniSupervisor;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public boolean isFlagAdmin() {
        return flagAdmin;
    }

    public void setFlagAdmin(boolean flagAdmin) {
        this.flagAdmin = flagAdmin;
    }

    public TbOficinaRecaudacion getTbOficinaRecaudacion() {
        return tbOficinaRecaudacion;
    }

    public void setTbOficinaRecaudacion(TbOficinaRecaudacion tbOficinaRecaudacion) {
        this.tbOficinaRecaudacion = tbOficinaRecaudacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbSupervisor != null ? idCorrTbSupervisor.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSupervisor)) {
            return false;
        }
        TbSupervisor other = (TbSupervisor) object;
        if ((this.idCorrTbSupervisor == null && other.idCorrTbSupervisor != null) || (this.idCorrTbSupervisor != null && !this.idCorrTbSupervisor.equals(other.idCorrTbSupervisor))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "fi.TbSupervisor[ idCorrTbSupervisor=" + idCorrTbSupervisor + " ]";
    }
}
