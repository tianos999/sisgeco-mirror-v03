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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_ciiu")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCiiu.findAll", query = "SELECT t FROM TbCiiu t"),
    @NamedQuery(name = "TbCiiu.findByIdSeccion", query = "SELECT t FROM TbCiiu t WHERE t.tbCiiuPK.idSeccion = :idSeccion"),
    @NamedQuery(name = "TbCiiu.findByIdDivision", query = "SELECT t FROM TbCiiu t WHERE t.tbCiiuPK.idDivision = :idDivision"),
    @NamedQuery(name = "TbCiiu.findByIdGrupo", query = "SELECT t FROM TbCiiu t WHERE t.tbCiiuPK.idGrupo = :idGrupo"),
    @NamedQuery(name = "TbCiiu.findByIdClase", query = "SELECT t FROM TbCiiu t WHERE t.tbCiiuPK.idClase = :idClase"),
    @NamedQuery(name = "TbCiiu.findByIdConjunta", query = "SELECT t FROM TbCiiu t WHERE t.idConjunta = :idConjunta"),
    @NamedQuery(name = "TbCiiu.findByDescripcion", query = "SELECT t FROM TbCiiu t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbCiiu.findByFlagDesagueIndustrial", query = "SELECT t FROM TbCiiu t WHERE t.flagDesagueIndustrial = :flagDesagueIndustrial"),
    @NamedQuery(name = "TbCiiu.findByFlagMostrarLista", query = "SELECT t FROM TbCiiu t WHERE t.flagMostrarLista = :flagMostrarLista")})
public class TbCiiu implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbCiiuPK tbCiiuPK;
    @Basic(optional = false)
    @Column(name = "id_conjunta")
    private String idConjunta;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "flag_desague_industrial")
    private boolean flagDesagueIndustrial;
    @Basic(optional = false)
    @Column(name = "flag_mostrar_lista")
    private boolean flagMostrarLista;

    public TbCiiu() {
    }

    public TbCiiu(TbCiiuPK tbCiiuPK) {
        this.tbCiiuPK = tbCiiuPK;
    }

    public TbCiiu(TbCiiuPK tbCiiuPK, String idConjunta, String descripcion, boolean flagDesagueIndustrial, boolean flagMostrarLista) {
        this.tbCiiuPK = tbCiiuPK;
        this.idConjunta = idConjunta;
        this.descripcion = descripcion;
        this.flagDesagueIndustrial = flagDesagueIndustrial;
        this.flagMostrarLista = flagMostrarLista;
    }

    public TbCiiu(char idSeccion, String idDivision, String idGrupo, String idClase) {
        this.tbCiiuPK = new TbCiiuPK(idSeccion, idDivision, idGrupo, idClase);
    }

    public TbCiiuPK getTbCiiuPK() {
        return tbCiiuPK;
    }

    public void setTbCiiuPK(TbCiiuPK tbCiiuPK) {
        this.tbCiiuPK = tbCiiuPK;
    }

    public String getIdConjunta() {
        return idConjunta;
    }

    public void setIdConjunta(String idConjunta) {
        this.idConjunta = idConjunta;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getFlagDesagueIndustrial() {
        return flagDesagueIndustrial;
    }

    public void setFlagDesagueIndustrial(boolean flagDesagueIndustrial) {
        this.flagDesagueIndustrial = flagDesagueIndustrial;
    }

    public boolean getFlagMostrarLista() {
        return flagMostrarLista;
    }

    public void setFlagMostrarLista(boolean flagMostrarLista) {
        this.flagMostrarLista = flagMostrarLista;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbCiiuPK != null ? tbCiiuPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCiiu)) {
            return false;
        }
        TbCiiu other = (TbCiiu) object;
        if ((this.tbCiiuPK == null && other.tbCiiuPK != null) || (this.tbCiiuPK != null && !this.tbCiiuPK.equals(other.tbCiiuPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidadescomercial.TbCiiu[ tbCiiuPK=" + tbCiiuPK + " ]";
    }
    
}
