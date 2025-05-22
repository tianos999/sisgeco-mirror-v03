/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_cambio_contrasena")
@NamedQueries({
    @NamedQuery(name = "TbCambioContrasena.findAll", query = "SELECT t FROM TbCambioContrasena t"),
    @NamedQuery(name = "TbCambioContrasena.findByNumCambiocontrasena", query = "SELECT t FROM TbCambioContrasena t WHERE t.numCambiocontrasena = :numCambiocontrasena"),
    @NamedQuery(name = "TbCambioContrasena.findByIdUsuario", query = "SELECT t FROM TbCambioContrasena t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbCambioContrasena.findByMomentoCambiocontrasena", query = "SELECT t FROM TbCambioContrasena t WHERE t.momentoCambiocontrasena = :momentoCambiocontrasena"),
    @NamedQuery(name = "TbCambioContrasena.findByContrasenaAnterior", query = "SELECT t FROM TbCambioContrasena t WHERE t.contrasenaAnterior = :contrasenaAnterior"),
    @NamedQuery(name = "TbCambioContrasena.findByContrasenaActual", query = "SELECT t FROM TbCambioContrasena t WHERE t.contrasenaActual = :contrasenaActual")})
public class TbCambioContrasena implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_cambiocontrasena")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbCambioContrasena")
    @SequenceGenerator(name="myGeneradorTbCambioContrasena", sequenceName="tb_cambio_contrasena_num_cambiocontrasena_seq",allocationSize=1)
    private Long numCambiocontrasena;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "momento_cambiocontrasena")
    @Temporal(TemporalType.TIMESTAMP)
    private Date momentoCambiocontrasena;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 40)
    @Column(name = "contrasena_anterior")
    private String contrasenaAnterior;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 40)
    @Column(name = "contrasena_actual")
    private String contrasenaActual;

    public TbCambioContrasena() {
    }

    public TbCambioContrasena(Long numCambiocontrasena) {
        this.numCambiocontrasena = numCambiocontrasena;
    }

    public TbCambioContrasena(Long numCambiocontrasena, String idUsuario, Date momentoCambiocontrasena, String contrasenaAnterior, String contrasenaActual) {
        this.numCambiocontrasena = numCambiocontrasena;
        this.idUsuario = idUsuario;
        this.momentoCambiocontrasena = momentoCambiocontrasena;
        this.contrasenaAnterior = contrasenaAnterior;
        this.contrasenaActual = contrasenaActual;
    }

    public Long getNumCambiocontrasena() {
        return numCambiocontrasena;
    }

    public void setNumCambiocontrasena(Long numCambiocontrasena) {
        this.numCambiocontrasena = numCambiocontrasena;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getMomentoCambiocontrasena() {
        return momentoCambiocontrasena;
    }

    public void setMomentoCambiocontrasena(Date momentoCambiocontrasena) {
        this.momentoCambiocontrasena = momentoCambiocontrasena;
    }

    public String getContrasenaAnterior() {
        return contrasenaAnterior;
    }

    public void setContrasenaAnterior(String contrasenaAnterior) {
        this.contrasenaAnterior = contrasenaAnterior;
    }

    public String getContrasenaActual() {
        return contrasenaActual;
    }

    public void setContrasenaActual(String contrasenaActual) {
        this.contrasenaActual = contrasenaActual;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numCambiocontrasena != null ? numCambiocontrasena.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCambioContrasena)) {
            return false;
        }
        TbCambioContrasena other = (TbCambioContrasena) object;
        if ((this.numCambiocontrasena == null && other.numCambiocontrasena != null) || (this.numCambiocontrasena != null && !this.numCambiocontrasena.equals(other.numCambiocontrasena))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbCambioContrasena[ numCambiocontrasena=" + numCambiocontrasena + " ]";
    }
    
}
