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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "tb_recaudador")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecaudador.findAll", query = "SELECT t FROM TbRecaudador t"),
    @NamedQuery(name = "TbRecaudador.findByIdCorrOficinaRecaudacion", query = "SELECT t FROM TbRecaudador t WHERE t.tbRecaudadorPK.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion"),
    @NamedQuery(name = "TbRecaudador.findByDniRecaudador", query = "SELECT t FROM TbRecaudador t WHERE t.tbRecaudadorPK.dniRecaudador = :dniRecaudador"),
    @NamedQuery(name = "TbRecaudador.findByNombres", query = "SELECT t FROM TbRecaudador t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbRecaudador.findByTipoRecaudadorElectronico", query = "SELECT t FROM TbRecaudador t WHERE t.idTipoRecaudadorElectronico = :idTipoRecaudadorElectronico")})
public class TbRecaudador implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbRecaudadorPK tbRecaudadorPK;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 110)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @Basic(optional = false)
    @Column(name = "flag_cars")
    private boolean flagCars;
    @Column(name = "flag_administrador_cars")
    private Boolean flagAdministradorCars;
    @Basic(optional = false)
    @Column(name = "flag_recaudador_electronico")
    private boolean flagRecaudadorElectronico;
    @Column(name = "id_tipo_recaudador_electronico")
    private String idTipoRecaudadorElectronico;
    @JoinColumn(name = "id_corr_oficina_recaudacion", referencedColumnName = "id_corr_oficina_recaudacion", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbOficinaRecaudacion tbOficinaRecaudacion;
    @JoinColumn(name = "id_corr_cars", referencedColumnName = "id_corr_cars")
    @ManyToOne
    private TbCars tbCars;
    @Column(name = "id_grupo_recaudador_t")
    private Integer idGrupoRecaudadorT;

    public TbRecaudador() {
    }

    public TbRecaudador(TbRecaudadorPK tbRecaudadorPK) {
        this.tbRecaudadorPK = tbRecaudadorPK;
    }

    public TbRecaudador(TbRecaudadorPK tbRecaudadorPK, String nombres) {
        this.tbRecaudadorPK = tbRecaudadorPK;
        this.nombres = nombres;
    }

    public TbRecaudador(long idCorrOficinaRecaudacion, String dniRecaudador) {
        this.tbRecaudadorPK = new TbRecaudadorPK(idCorrOficinaRecaudacion, dniRecaudador);
    }

    public TbRecaudadorPK getTbRecaudadorPK() {
        return tbRecaudadorPK;
    }

    public void setTbRecaudadorPK(TbRecaudadorPK tbRecaudadorPK) {
        this.tbRecaudadorPK = tbRecaudadorPK;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public TbOficinaRecaudacion getTbOficinaRecaudacion() {
        return tbOficinaRecaudacion;
    }

    public void setTbOficinaRecaudacion(TbOficinaRecaudacion tbOficinaRecaudacion) {
        this.tbOficinaRecaudacion = tbOficinaRecaudacion;
    }

    public TbCars getTbCars() {
        return tbCars;
    }

    public void setTbCars(TbCars tbCars) {
        this.tbCars = tbCars;
    }    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbRecaudadorPK != null ? tbRecaudadorPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecaudador)) {
            return false;
        }
        TbRecaudador other = (TbRecaudador) object;
        if ((this.tbRecaudadorPK == null && other.tbRecaudadorPK != null) || (this.tbRecaudadorPK != null && !this.tbRecaudadorPK.equals(other.tbRecaudadorPK))) {
            return false;
        }
        return true;
    }
    
    public boolean isFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public boolean getFlagCars() {
        return flagCars;
    }

    public void setFlagCars(boolean flagCars) {
        this.flagCars = flagCars;
    }

    public Boolean getFlagAdministradorCars() {
        return flagAdministradorCars;
    }

    public void setFlagAdministradorCars(Boolean flagAdministradorCars) {
        this.flagAdministradorCars = flagAdministradorCars;
    }

    public Integer getIdGrupoRecaudadorT() {
        return idGrupoRecaudadorT;
    }

    public void setIdGrupoRecaudadorT(Integer idGrupoRecaudadorT) {
        this.idGrupoRecaudadorT = idGrupoRecaudadorT;
    }
    
    public boolean getFlagRecaudadorElectronico() {
        return flagRecaudadorElectronico;
    }

    public void setFlagRecaudadorElectronico(boolean flagRecaudadorElectronico) {
        this.flagRecaudadorElectronico = flagRecaudadorElectronico;
    }

    public String getIdTipoRecaudadorElectronico() {
        return idTipoRecaudadorElectronico;
    }

    public void setIdTipoRecaudadorElectronico(String idTipoRecaudadorElectronico) {
        this.idTipoRecaudadorElectronico = idTipoRecaudadorElectronico;
    }

    @Override
    public String toString() {
        return "TbRecaudador{" + "tbRecaudadorPK=" + tbRecaudadorPK.toString() + ", nombres=" + nombres + ", flagHabilitado=" + flagHabilitado + ", flagCars=" + flagCars + ", flagAdministradorCars=" + flagAdministradorCars + ", flagRecaudadorElectronico=" + flagRecaudadorElectronico + ", idTipoRecaudadorElectronico=" + idTipoRecaudadorElectronico + ", tbOficinaRecaudacion=" + tbOficinaRecaudacion + ", tbCars=" + tbCars + ", idGrupoRecaudadorT=" + idGrupoRecaudadorT + '}';
    }        
}
