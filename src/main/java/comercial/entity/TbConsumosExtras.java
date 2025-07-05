/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_consumos_extras")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConsumosExtras.findAll", query = "SELECT t FROM TbConsumosExtras t"),
    @NamedQuery(name = "TbConsumosExtras.findByIdConsumosExtras", query = "SELECT t FROM TbConsumosExtras t WHERE t.idConsumosExtras = :idConsumosExtras"),
    @NamedQuery(name = "TbConsumosExtras.findByIdProvincia", query = "SELECT t FROM TbConsumosExtras t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbConsumosExtras.findByIdDistrito", query = "SELECT t FROM TbConsumosExtras t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbConsumosExtras.findByIdMotivoConsumoT", query = "SELECT t FROM TbConsumosExtras t WHERE t.idMotivoConsumoT = :idMotivoConsumoT"),
    @NamedQuery(name = "TbConsumosExtras.findByConsumoExtra", query = "SELECT t FROM TbConsumosExtras t WHERE t.consumoExtra = :consumoExtra"),
    @NamedQuery(name = "TbConsumosExtras.findByAnio", query = "SELECT t FROM TbConsumosExtras t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbConsumosExtras.findByMes", query = "SELECT t FROM TbConsumosExtras t WHERE t.mes = :mes"),
    @NamedQuery(name = "TbConsumosExtras.findByIdUsuarioRegistro", query = "SELECT t FROM TbConsumosExtras t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbConsumosExtras.findByFechaRegistro", query = "SELECT t FROM TbConsumosExtras t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbConsumosExtras implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_consumos_extras")
    private Long idConsumosExtras;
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
    @Size(min = 1, max = 5)
    @Column(name = "id_motivo_consumo_t")
    private String idMotivoConsumoT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consumo_extra")
    private BigInteger consumoExtra;
    @Basic(optional = false)
    @NotNull
    @Column(name = "anio")
    private int anio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mes")
    private int mes;
    @Size(max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;

    public TbConsumosExtras() {
    }

    public TbConsumosExtras(Long idConsumosExtras) {
        this.idConsumosExtras = idConsumosExtras;
    }

    public TbConsumosExtras(Long idConsumosExtras, int idProvincia, int idDistrito, String idMotivoConsumoT, BigInteger consumoExtra, int anio, int mes) {
        this.idConsumosExtras = idConsumosExtras;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idMotivoConsumoT = idMotivoConsumoT;
        this.consumoExtra = consumoExtra;
        this.anio = anio;
        this.mes = mes;
    }

    public Long getIdConsumosExtras() {
        return idConsumosExtras;
    }

    public void setIdConsumosExtras(Long idConsumosExtras) {
        this.idConsumosExtras = idConsumosExtras;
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

    public String getIdMotivoConsumoT() {
        return idMotivoConsumoT;
    }

    public void setIdMotivoConsumoT(String idMotivoConsumoT) {
        this.idMotivoConsumoT = idMotivoConsumoT;
    }

    public BigInteger getConsumoExtra() {
        return consumoExtra;
    }

    public void setConsumoExtra(BigInteger consumoExtra) {
        this.consumoExtra = consumoExtra;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idConsumosExtras != null ? idConsumosExtras.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConsumosExtras)) {
            return false;
        }
        TbConsumosExtras other = (TbConsumosExtras) object;
        if ((this.idConsumosExtras == null && other.idConsumosExtras != null) || (this.idConsumosExtras != null && !this.idConsumosExtras.equals(other.idConsumosExtras))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbConsumosExtras[ idConsumosExtras=" + idConsumosExtras + " ]";
    }
    
}
