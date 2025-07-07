
package comercial.entity;


import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author test
 */
@Entity
@Table(name = "tb_zonal")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbZonal.findAll", query = "SELECT t FROM TbZonal t"),
    @NamedQuery(name = "TbZonal.findByIdCorrZonal", query = "SELECT t FROM TbZonal t WHERE t.idCorrZonal = :idCorrZonal"),
    @NamedQuery(name = "TbZonal.findByDescripcionZonal", query = "SELECT t FROM TbZonal t WHERE t.descripcionZonal = :descripcionZonal"),
    @NamedQuery(name = "TbZonal.findByAbreviatura", query = "SELECT t FROM TbZonal t WHERE t.abreviatura = :abreviatura"),
    @NamedQuery(name = "TbZonal.findByEmail", query = "SELECT t FROM TbZonal t WHERE t.email = :email")
})
public class TbZonal implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_zonal", nullable = false)
    private Long idCorrZonal;
    @Basic(optional = false)
    @Column(name = "descripcion_zonal", nullable = false, length = 300)
    private String descripcionZonal;
    @Column(name= "abreviatura")
    private String abreviatura; 
    @Basic(optional = false)
    @Column(name= "corr_num_oficio")
    private Long corrNumOficio; 
    @Basic(optional = false)
    @Column(name= "corr_anio_oficio")
    private Integer corrAnioOficio; 
    @Basic(optional = false)
    @Column(name= "corr_num_carta")
    private Long corrNumCarta; 
    @Basic(optional = false)
    @Column(name = "email")
    private String email;
    @Column(name = "contrasena")
    private String contrasena;
    @Column(name = "email_cobranza")
    private String emailCobranza;
    @Column(name = "contrasena_email_cobranza")
    private String contrasenaEmailCobranza;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbZonal")
    private Collection<TbZonalJefe> tbZonalJefeCollection;
    @OneToMany(cascade=CascadeType.ALL, mappedBy = "tbZonal")
    private Collection<TbZonalCoordinadorComercial> tbZonalCoordinadorComercialCollection;
    @OneToMany(cascade=CascadeType.ALL, mappedBy = "tbZonal")
    private Collection<TbMetasZonales> tbMetasZonalesCollection;

    public TbZonal() {
    }

    public TbZonal(Long idCorrZonal) {
        this.idCorrZonal = idCorrZonal;
    }

    public TbZonal(Long idCorrZonal, String descripcionZonal, String abreviatura) {
        this.idCorrZonal = idCorrZonal;
        this.descripcionZonal = descripcionZonal;
        this.abreviatura = abreviatura;
    }

    public Long getIdCorrZonal() {
        return idCorrZonal;
    }

    public void setIdCorrZonal(Long idCorrZonal) {
        this.idCorrZonal = idCorrZonal;
    }

    public String getDescripcionZonal() {
        return descripcionZonal;
    }

    public void setDescripcionZonal(String descripcionZonal) {
        this.descripcionZonal = descripcionZonal;
    }

    public Long getCorrNumCarta() {
        return corrNumCarta;
    }

    public void setCorrNumCarta(Long corrNumCarta) {
        this.corrNumCarta = corrNumCarta;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getEmailCobranza() {
        return emailCobranza;
    }

    public void setEmailCobranza(String emailCobranza) {
        this.emailCobranza = emailCobranza;
    }

    public String getContrasenaEmailCobranza() {
        return contrasenaEmailCobranza;
    }

    public void setContrasenaEmailCobranza(String contrasenaEmailCobranza) {
        this.contrasenaEmailCobranza = contrasenaEmailCobranza;
    }
    
    @XmlTransient
    public Collection<TbZonalJefe> getTbZonalJefeCollection() {
        return tbZonalJefeCollection;
    }

    public void setTbZonalJefeCollection(Collection<TbZonalJefe> tbZonalJefeCollection) {
        this.tbZonalJefeCollection = tbZonalJefeCollection;
    }
    
    @XmlTransient
    public Collection<TbZonalCoordinadorComercial> getTbZonalCoordinadorComercialCollection() {
        return tbZonalCoordinadorComercialCollection;
    }

    public void setTbZonalCoordinadorComercialCollection(Collection<TbZonalCoordinadorComercial> tbZonalCoordinadorComercialCollection) {
        this.tbZonalCoordinadorComercialCollection = tbZonalCoordinadorComercialCollection;
    }
    
    @XmlTransient
    public Collection<TbMetasZonales> getTbMetasZonalesCollection() {
        return tbMetasZonalesCollection;
    }

    public void setTbMetasZonalesCollection(Collection<TbMetasZonales> tbMetasZonalesCollection) {
        this.tbMetasZonalesCollection = tbMetasZonalesCollection;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Integer getCorrAnioOficio() {
        return corrAnioOficio;
    }

    public void setCorrAnioOficio(Integer corrAnioOficio) {
        this.corrAnioOficio = corrAnioOficio;
    }

    public Long getCorrNumOficio() {
        return corrNumOficio;
    }

    public void setCorrNumOficio(Long corrNumOficio) {
        this.corrNumOficio = corrNumOficio;
    }
    
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrZonal != null ? idCorrZonal.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbZonal)) {
            return false;
        }
        TbZonal other = (TbZonal) object;
        if ((this.idCorrZonal == null && other.idCorrZonal != null) || (this.idCorrZonal != null && !this.idCorrZonal.equals(other.idCorrZonal))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbZonal{" + "idCorrZonal=" + idCorrZonal + ", descripcionZonal=" + descripcionZonal+ "}";
    }
}
