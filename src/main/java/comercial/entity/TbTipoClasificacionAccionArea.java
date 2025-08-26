package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.CascadeType;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_tipo_clasificacion_accion_area")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTipoClasificacionAccionArea.findAll",
        query = "SELECT t FROM TbTipoClasificacionAccionArea t"),
    @NamedQuery(name = "TbTipoClasificacionAccionArea.findByCodTipoAccion",
        query = "SELECT t FROM TbTipoClasificacionAccionArea t WHERE t.tbTipoClasificacionAccionAreaPK.codTipoAccion = :codTipoAccion"),
    @NamedQuery(name = "TbTipoClasificacionAccionArea.findByIdClasificacionAccionT",
        query = "SELECT t FROM TbTipoClasificacionAccionArea t WHERE t.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT = :idClasificacionAccionT"),
    @NamedQuery(name = "TbTipoClasificacionAccionArea.findByIdAreaT",
        query = "SELECT t FROM TbTipoClasificacionAccionArea t WHERE t.tbTipoClasificacionAccionAreaPK.idAreaT = :idAreaT")})
public class TbTipoClasificacionAccionArea implements Serializable {
  private static final long serialVersionUID = 1L;
  @EmbeddedId
  protected TbTipoClasificacionAccionAreaPK tbTipoClasificacionAccionAreaPK;
  @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbTipoClasificacionAccionArea")
  private Collection<TbAccion> tbAccionCollection;
  @JoinColumn(name = "cod_tipo_accion", referencedColumnName = "cod_tipo_accion",
      insertable = false, updatable = false)
  @ManyToOne(optional = false)
  private TbTipoAccion tbTipoAccion;

  public TbTipoClasificacionAccionArea() {}

  public TbTipoClasificacionAccionArea(
      TbTipoClasificacionAccionAreaPK tbTipoClasificacionAccionAreaPK) {
    this.tbTipoClasificacionAccionAreaPK = tbTipoClasificacionAccionAreaPK;
  }

  public TbTipoClasificacionAccionArea(int codTipoAccion, String idClasificacionAccionT,
      int idAreaT
       // agregado por ADRIAN DELGADO -- SE COMENTO PARA VALIDAD FUNCIONALIDAD
      //    , int codSistema
  ) {
    this.tbTipoClasificacionAccionAreaPK = new TbTipoClasificacionAccionAreaPK(codTipoAccion,
        idClasificacionAccionT, idAreaT
        // agregado por ADRIAN DELGADO -- SE COMENTO PARA VALIDAD FUNCIONALIDAD
        //    , codSistema
    );
  }

  public TbTipoClasificacionAccionAreaPK getTbTipoClasificacionAccionAreaPK() {
    return tbTipoClasificacionAccionAreaPK;
  }

  public void setTbTipoClasificacionAccionAreaPK(
      TbTipoClasificacionAccionAreaPK tbTipoClasificacionAccionAreaPK) {
    this.tbTipoClasificacionAccionAreaPK = tbTipoClasificacionAccionAreaPK;
  }

  @XmlTransient
  public Collection<TbAccion> getTbAccionCollection() {
    return tbAccionCollection;
  }

  public void setTbAccionCollection(Collection<TbAccion> tbAccionCollection) {
    this.tbAccionCollection = tbAccionCollection;
  }

  public TbTipoAccion getTbTipoAccion() {
    return tbTipoAccion;
  }

  public void setTbTipoAccion(TbTipoAccion tbTipoAccion) {
    this.tbTipoAccion = tbTipoAccion;
  }

  @Override
  public int hashCode() {
    int hash = 0;
    hash +=
        (tbTipoClasificacionAccionAreaPK != null ? tbTipoClasificacionAccionAreaPK.hashCode() : 0);
    return hash;
  }

  @Override
  public boolean equals(Object object) {
    // TODO: Warning - this method won't work in the case the id fields are not set
    if (!(object instanceof TbTipoClasificacionAccionArea)) {
      return false;
    }
    TbTipoClasificacionAccionArea other = (TbTipoClasificacionAccionArea) object;
    if ((this.tbTipoClasificacionAccionAreaPK == null
        && other.tbTipoClasificacionAccionAreaPK != null)
        || (this.tbTipoClasificacionAccionAreaPK != null && !this.tbTipoClasificacionAccionAreaPK
            .equals(other.tbTipoClasificacionAccionAreaPK))) {
      return false;
    }
    return true;
  }

  @Override
  public String toString() {
    return "entidades.TbTipoClasificacionAccionArea[ tbTipoClasificacionAccionAreaPK="
        + tbTipoClasificacionAccionAreaPK + " ]";
  }

}
