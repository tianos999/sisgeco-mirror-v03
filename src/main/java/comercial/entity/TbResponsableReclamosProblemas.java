/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_responsable_reclamos_problemas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbResponsableReclamosProblemas.findAll", query = "SELECT t FROM TbResponsableReclamosProblemas t"),
    @NamedQuery(name = "TbResponsableReclamosProblemas.findByIdResponsable", query = "SELECT t FROM TbResponsableReclamosProblemas t WHERE t.idResponsable = :idResponsable"),
    @NamedQuery(name = "TbResponsableReclamosProblemas.findByNombres", query = "SELECT t FROM TbResponsableReclamosProblemas t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbResponsableReclamosProblemas.findByIdProvincia", query = "SELECT t FROM TbResponsableReclamosProblemas t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbResponsableReclamosProblemas.findByIdDistrito", query = "SELECT t FROM TbResponsableReclamosProblemas t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbResponsableReclamosProblemas.findByFlagHabilitado", query = "SELECT t FROM TbResponsableReclamosProblemas t WHERE t.flagHabilitado = :flagHabilitado")})
public class TbResponsableReclamosProblemas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_responsable")
    private String idResponsable;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 110)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;

    public TbResponsableReclamosProblemas() {
    }

    public TbResponsableReclamosProblemas(String idResponsable) {
        this.idResponsable = idResponsable;
    }

    public TbResponsableReclamosProblemas(String idResponsable, String nombres, int idProvincia, int idDistrito, boolean flagHabilitado) {
        this.idResponsable = idResponsable;
        this.nombres = nombres;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.flagHabilitado = flagHabilitado;
    }

    public String getIdResponsable() {
        return idResponsable;
    }

    public void setIdResponsable(String idResponsable) {
        this.idResponsable = idResponsable;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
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

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idResponsable != null ? idResponsable.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbResponsableReclamosProblemas)) {
            return false;
        }
        TbResponsableReclamosProblemas other = (TbResponsableReclamosProblemas) object;
        if ((this.idResponsable == null && other.idResponsable != null) || (this.idResponsable != null && !this.idResponsable.equals(other.idResponsable))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbResponsableReclamosProblemas[ idResponsable=" + idResponsable + " ]";
    }
    
}
