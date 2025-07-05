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
@Table(name = "tb_suministro_subsidiado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministroSubsidiado.findAll", query = "SELECT t FROM TbSuministroSubsidiado t"),
    @NamedQuery(name = "TbSuministroSubsidiado.findByIdCorrSuministroSubsidiado", query = "SELECT t FROM TbSuministroSubsidiado t WHERE t.idCorrSuministroSubsidiado = :idCorrSuministroSubsidiado"),
    @NamedQuery(name = "TbSuministroSubsidiado.findByFechaRegistro", query = "SELECT t FROM TbSuministroSubsidiado t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbSuministroSubsidiado.findBySubsidioVigente", query = "SELECT t FROM TbSuministroSubsidiado t WHERE t.subsidioVigente = :subsidioVigente"),
    @NamedQuery(name = "TbSuministroSubsidiado.findByFechaVigencia", query = "SELECT t FROM TbSuministroSubsidiado t WHERE t.fechaVigencia = :fechaVigencia"),
    @NamedQuery(name = "TbSuministroSubsidiado.findByIdUsuarioRegistro", query = "SELECT t FROM TbSuministroSubsidiado t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbSuministroSubsidiado.findByFechaBajaSubsidio", query = "SELECT t FROM TbSuministroSubsidiado t WHERE t.fechaBajaSubsidio = :fechaBajaSubsidio"),
    @NamedQuery(name = "TbSuministroSubsidiado.findByIdUsuarioRegistroBaja", query = "SELECT t FROM TbSuministroSubsidiado t WHERE t.idUsuarioRegistroBaja = :idUsuarioRegistroBaja"),
    @NamedQuery(name = "TbSuministroSubsidiado.findByMotivoBajaSubsidio", query = "SELECT t FROM TbSuministroSubsidiado t WHERE t.motivoBajaSubsidio = :motivoBajaSubsidio")})
public class TbSuministroSubsidiado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_suministro_subsidiado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSuministroSubsidiado")
    @SequenceGenerator(name="myGeneradorTbSuministroSubsidiado", sequenceName="tb_suministro_subsidiado_id_corr_suministro_subsidiado_seq",allocationSize=1)
    private Long idCorrSuministroSubsidiado;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "subsidio_vigente")
    private boolean subsidioVigente;
    @Basic(optional = false)
    @Column(name = "fecha_vigencia")
    @Temporal(TemporalType.DATE)
    private Date fechaVigencia;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_baja_subsidio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBajaSubsidio;
    @Column(name = "id_usuario_registro_baja")
    private String idUsuarioRegistroBaja;
    @Column(name = "motivo_baja_subsidio")
    private String motivoBajaSubsidio;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbSuministroSubsidiado() {
    }

    public TbSuministroSubsidiado(Long idCorrSuministroSubsidiado) {
        this.idCorrSuministroSubsidiado = idCorrSuministroSubsidiado;
    }

    public TbSuministroSubsidiado(Long idCorrSuministroSubsidiado, Date fechaRegistro, boolean subsidioVigente, Date fechaVigencia, String idUsuarioRegistro) {
        this.idCorrSuministroSubsidiado = idCorrSuministroSubsidiado;
        this.fechaRegistro = fechaRegistro;
        this.subsidioVigente = subsidioVigente;
        this.fechaVigencia = fechaVigencia;
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Long getIdCorrSuministroSubsidiado() {
        return idCorrSuministroSubsidiado;
    }

    public void setIdCorrSuministroSubsidiado(Long idCorrSuministroSubsidiado) {
        this.idCorrSuministroSubsidiado = idCorrSuministroSubsidiado;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean getSubsidioVigente() {
        return subsidioVigente;
    }

    public void setSubsidioVigente(boolean subsidioVigente) {
        this.subsidioVigente = subsidioVigente;
    }

    public Date getFechaVigencia() {
        return fechaVigencia;
    }

    public void setFechaVigencia(Date fechaVigencia) {
        this.fechaVigencia = fechaVigencia;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaBajaSubsidio() {
        return fechaBajaSubsidio;
    }

    public void setFechaBajaSubsidio(Date fechaBajaSubsidio) {
        this.fechaBajaSubsidio = fechaBajaSubsidio;
    }

    public String getIdUsuarioRegistroBaja() {
        return idUsuarioRegistroBaja;
    }

    public void setIdUsuarioRegistroBaja(String idUsuarioRegistroBaja) {
        this.idUsuarioRegistroBaja = idUsuarioRegistroBaja;
    }

    public String getMotivoBajaSubsidio() {
        return motivoBajaSubsidio;
    }

    public void setMotivoBajaSubsidio(String motivoBajaSubsidio) {
        this.motivoBajaSubsidio = motivoBajaSubsidio;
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
        hash += (idCorrSuministroSubsidiado != null ? idCorrSuministroSubsidiado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministroSubsidiado)) {
            return false;
        }
        TbSuministroSubsidiado other = (TbSuministroSubsidiado) object;
        if ((this.idCorrSuministroSubsidiado == null && other.idCorrSuministroSubsidiado != null) || (this.idCorrSuministroSubsidiado != null && !this.idCorrSuministroSubsidiado.equals(other.idCorrSuministroSubsidiado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSuministroSubsidiado[ idCorrSuministroSubsidiado=" + idCorrSuministroSubsidiado + " ]";
    }
    
}
