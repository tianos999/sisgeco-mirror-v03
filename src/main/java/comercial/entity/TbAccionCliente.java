/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_accion_cliente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAccionCliente.findAll", query = "SELECT t FROM TbAccionCliente t"),
    @NamedQuery(name = "TbAccionCliente.findByIdAccion", query = "SELECT t FROM TbAccionCliente t WHERE t.idAccion = :idAccion"),
    @NamedQuery(name = "TbAccionCliente.findByNumInscripcion", query = "SELECT t FROM TbAccionCliente t WHERE t.tbSuministro.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbAccionCliente.findByNombreCliente", query = "SELECT t FROM TbAccionCliente t WHERE t.nombreCliente = :nombreCliente"),
    @NamedQuery(name = "TbAccionCliente.findByDireccion", query = "SELECT t FROM TbAccionCliente t WHERE t.direccion = :direccion"),
    @NamedQuery(name = "TbAccionCliente.findByNumSolicitud", query = "SELECT t FROM TbAccionCliente t WHERE t.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbAccionCliente.findByIdMedidor", query = "SELECT t FROM TbAccionCliente t WHERE t.idMedidor = :idMedidor")})
public class TbAccionCliente implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_accion")
    private Long idAccion;    
    @Column(name = "nombre_cliente")
    private String nombreCliente;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "num_solicitud")
    private Long numSolicitud;
    @Column(name = "id_medidor")
    private String idMedidor;
    @JoinColumn(name = "id_accion", referencedColumnName = "id_accion", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbAccion tbAccion;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne
    private TbSuministro tbSuministro;

    public TbAccionCliente() {
    }

    public TbAccionCliente(Long idAccion) {
        this.idAccion = idAccion;
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }
    
    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public TbAccion getTbAccion() {
        return tbAccion;
    }

    public void setTbAccion(TbAccion tbAccion) {
        this.tbAccion = tbAccion;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAccion != null ? idAccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAccionCliente)) {
            return false;
        }
        TbAccionCliente other = (TbAccionCliente) object;
        if ((this.idAccion == null && other.idAccion != null) || (this.idAccion != null && !this.idAccion.equals(other.idAccion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAccionCliente[ idAccion=" + idAccion + " ]";
    }
    
}
