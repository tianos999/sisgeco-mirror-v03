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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacos
 */
@Entity
@Table(name = "tb_usuario_potencial_registrado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUsuarioPotencialRegistrado.findAll", query = "SELECT t FROM TbUsuarioPotencialRegistrado t"),
    @NamedQuery(name = "TbUsuarioPotencialRegistrado.findByIdCorrUsuarioPotencialRegistrado", query = "SELECT t FROM TbUsuarioPotencialRegistrado t WHERE t.idCorrUsuarioPotencialRegistrado = :idCorrUsuarioPotencialRegistrado"),
    @NamedQuery(name = "TbUsuarioPotencialRegistrado.findByNombreTitularSuministro", query = "SELECT t FROM TbUsuarioPotencialRegistrado t WHERE t.nombreTitularSuministro = :nombreTitularSuministro"),
    @NamedQuery(name = "TbUsuarioPotencialRegistrado.findByDireccionPredio", query = "SELECT t FROM TbUsuarioPotencialRegistrado t WHERE t.direccionPredio = :direccionPredio"),
    @NamedQuery(name = "TbUsuarioPotencialRegistrado.findByCodCiiu", query = "SELECT t FROM TbUsuarioPotencialRegistrado t WHERE t.codCiiu = :codCiiu"),
    @NamedQuery(name = "TbUsuarioPotencialRegistrado.findByDescripcionCiiu", query = "SELECT t FROM TbUsuarioPotencialRegistrado t WHERE t.descripcionCiiu = :descripcionCiiu"),
    @NamedQuery(name = "TbUsuarioPotencialRegistrado.findByFechaRegistro", query = "SELECT t FROM TbUsuarioPotencialRegistrado t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbUsuarioPotencialRegistrado.findByIdUsuarioRegistro", query = "SELECT t FROM TbUsuarioPotencialRegistrado t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")})
public class TbUsuarioPotencialRegistrado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_usuario_potencial_registrado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbUsuarioPotencialRegistrado")
    @SequenceGenerator(name="myGeneradorTbUsuarioPotencialRegistrado", sequenceName="tb_usuario_potencial_registra_id_corr_usuario_potencial_reg_seq",allocationSize=1)
    private Long idCorrUsuarioPotencialRegistrado;
    @Basic(optional = false)
    @Column(name = "nombre_titular_suministro")
    private String nombreTitularSuministro;
    @Basic(optional = false)
    @Column(name = "direccion_predio")
    private String direccionPredio;
    @Basic(optional = false)
    @Column(name = "cod_ciiu")
    private String codCiiu;
    @Basic(optional = false)
    @Column(name = "descripcion_ciiu")
    private String descripcionCiiu;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumn(name = "id_corr_usuario_potencial_und", referencedColumnName = "id_corr_usuario_potencial_und")
    @ManyToOne(optional = false)
    private TbUsuarioPotencialUnd tbUsuarioPotencialUnd;
    @JoinColumn(name = "id_corr_usuario_potencial_inspeccionado", referencedColumnName = "id_corr_usuario_potencial_inspeccionado")
    @ManyToOne(optional = false)
    private TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbUsuarioPotencialRegistrado() {
    }

    public TbUsuarioPotencialRegistrado(Long idCorrUsuarioPotencialRegistrado) {
        this.idCorrUsuarioPotencialRegistrado = idCorrUsuarioPotencialRegistrado;
    }

    public TbUsuarioPotencialRegistrado(Long idCorrUsuarioPotencialRegistrado, String nombreTitularSuministro, String direccionPredio, String codCiiu, String descripcionCiiu, Date fechaRegistro, String idUsuarioRegistro) {
        this.idCorrUsuarioPotencialRegistrado = idCorrUsuarioPotencialRegistrado;
        this.nombreTitularSuministro = nombreTitularSuministro;
        this.direccionPredio = direccionPredio;
        this.codCiiu = codCiiu;
        this.descripcionCiiu = descripcionCiiu;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Long getIdCorrUsuarioPotencialRegistrado() {
        return idCorrUsuarioPotencialRegistrado;
    }

    public void setIdCorrUsuarioPotencialRegistrado(Long idCorrUsuarioPotencialRegistrado) {
        this.idCorrUsuarioPotencialRegistrado = idCorrUsuarioPotencialRegistrado;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getCodCiiu() {
        return codCiiu;
    }

    public void setCodCiiu(String codCiiu) {
        this.codCiiu = codCiiu;
    }

    public String getDescripcionCiiu() {
        return descripcionCiiu;
    }

    public void setDescripcionCiiu(String descripcionCiiu) {
        this.descripcionCiiu = descripcionCiiu;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public TbUsuarioPotencialUnd getTbUsuarioPotencialUnd() {
        return tbUsuarioPotencialUnd;
    }

    public void setTbUsuarioPotencialUnd(TbUsuarioPotencialUnd tbUsuarioPotencialUnd) {
        this.tbUsuarioPotencialUnd = tbUsuarioPotencialUnd;
    }

    public TbUsuarioPotencialInspeccionado getTbUsuarioPotencialInspeccionado() {
        return tbUsuarioPotencialInspeccionado;
    }

    public void setTbUsuarioPotencialInspeccionado(TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado) {
        this.tbUsuarioPotencialInspeccionado = tbUsuarioPotencialInspeccionado;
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
        hash += (idCorrUsuarioPotencialRegistrado != null ? idCorrUsuarioPotencialRegistrado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUsuarioPotencialRegistrado)) {
            return false;
        }
        TbUsuarioPotencialRegistrado other = (TbUsuarioPotencialRegistrado) object;
        if ((this.idCorrUsuarioPotencialRegistrado == null && other.idCorrUsuarioPotencialRegistrado != null) || (this.idCorrUsuarioPotencialRegistrado != null && !this.idCorrUsuarioPotencialRegistrado.equals(other.idCorrUsuarioPotencialRegistrado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbUsuarioPotencialRegistrado[ idCorrUsuarioPotencialRegistrado=" + idCorrUsuarioPotencialRegistrado + " ]";
    }
    
}
