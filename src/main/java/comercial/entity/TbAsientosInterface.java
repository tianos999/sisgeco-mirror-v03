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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_asientos_interface")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAsientosInterface.findAll", query = "SELECT t FROM TbAsientosInterface t"),
    @NamedQuery(name = "TbAsientosInterface.findByIdConcepto", query = "SELECT t FROM TbAsientosInterface t WHERE t.tbAsientosInterfacePK.idConcepto = :idConcepto"),
    @NamedQuery(name = "TbAsientosInterface.findByIdMomento", query = "SELECT t FROM TbAsientosInterface t WHERE t.tbAsientosInterfacePK.idMomento = :idMomento"),
    @NamedQuery(name = "TbAsientosInterface.findByNroCuentaDebe", query = "SELECT t FROM TbAsientosInterface t WHERE t.nroCuentaDebe = :nroCuentaDebe"),
    @NamedQuery(name = "TbAsientosInterface.findByNroCuentaHaber", query = "SELECT t FROM TbAsientosInterface t WHERE t.nroCuentaHaber = :nroCuentaHaber")})
public class TbAsientosInterface implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbAsientosInterfacePK tbAsientosInterfacePK;
    @Basic(optional = false)
    @Column(name = "nro_cuenta_debe")
    private String nroCuentaDebe;
    @Basic(optional = false)
    @Column(name = "nro_cuenta_haber")
    private String nroCuentaHaber;
    @Column(name = "reclasificacion_cuenta_debe")
    private String reclasificacionCuentaDebe;
    @Column(name = "reclasificacion_cuenta_haber")
    private String reclasificacionCuentaHaber;
    @Column(name = "id_grupo_flujo_caja_t")
    private String idGrupoFlujoCajaT;
    @Column(name = "reclasificacion_anio_anterior")
    private String reclasificacionAnioAnterior;
    @Column(name = "id_usuario")
    private String idUsuario;
    @JoinColumn(name="id_concepto", referencedColumnName="id_concepto", insertable = false, updatable = false)
    @ManyToOne(optional=false)
    private TbConceptos tbConceptos;

    public TbAsientosInterface() {
    }

    public TbAsientosInterface(TbAsientosInterfacePK tbAsientosInterfacePK) {
        this.tbAsientosInterfacePK = tbAsientosInterfacePK;
    }

    public TbAsientosInterface(TbAsientosInterfacePK tbAsientosInterfacePK, String nroCuentaDebe, String nroCuentaHaber) {
        this.tbAsientosInterfacePK = tbAsientosInterfacePK;
        this.nroCuentaDebe = nroCuentaDebe;
        this.nroCuentaHaber = nroCuentaHaber;
    }

    public TbAsientosInterface(long idConcepto, int idMomento) {
        this.tbAsientosInterfacePK = new TbAsientosInterfacePK(idConcepto, idMomento);
    }

    public TbAsientosInterfacePK getTbAsientosInterfacePK() {
        return tbAsientosInterfacePK;
    }

    public void setTbAsientosInterfacePK(TbAsientosInterfacePK tbAsientosInterfacePK) {
        this.tbAsientosInterfacePK = tbAsientosInterfacePK;
    }

    public String getNroCuentaDebe() {
        return nroCuentaDebe;
    }

    public void setNroCuentaDebe(String nroCuentaDebe) {
        this.nroCuentaDebe = nroCuentaDebe;
    }

    public String getNroCuentaHaber() {
        return nroCuentaHaber;
    }

    public void setNroCuentaHaber(String nroCuentaHaber) {
        this.nroCuentaHaber = nroCuentaHaber;
    }
    
    public String getReclasificacionCuentaDebe() {
        return reclasificacionCuentaDebe;
    }

    public void setReclasificacionCuentaDebe(String reclasificacionCuentaDebe) {
        this.reclasificacionCuentaDebe = reclasificacionCuentaDebe;
    }

    public String getReclasificacionCuentaHaber() {
        return reclasificacionCuentaHaber;
    }

    public void setReclasificacionCuentaHaber(String reclasificacionCuentaHaber) {
        this.reclasificacionCuentaHaber = reclasificacionCuentaHaber;
    }
    public String getIdGrupoFlujoCajaT() {
        return idGrupoFlujoCajaT;
    }

    public void setIdGrupoFlujoCajaT(String idGrupoFlujoCajaT) {
        this.idGrupoFlujoCajaT = idGrupoFlujoCajaT;
    }

    public String getReclasificacionAnioAnterior() {
        return reclasificacionAnioAnterior;
    }

    public void setReclasificacionAnioAnterior(String reclasificacionAnioAnterior) {
        this.reclasificacionAnioAnterior = reclasificacionAnioAnterior;
    }
    
    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public TbConceptos getTbConceptos() {
        return tbConceptos;
    }

    public void setTbConceptos(TbConceptos tbConceptos) {
        this.tbConceptos = tbConceptos;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbAsientosInterfacePK != null ? tbAsientosInterfacePK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAsientosInterface)) {
            return false;
        }
        TbAsientosInterface other = (TbAsientosInterface) object;
        if ((this.tbAsientosInterfacePK == null && other.tbAsientosInterfacePK != null) || (this.tbAsientosInterfacePK != null && !this.tbAsientosInterfacePK.equals(other.tbAsientosInterfacePK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAsientosInterface[ tbAsientosInterfacePK=" + tbAsientosInterfacePK + " ]";
    }
    
}
