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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_zonal_cartas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbZonalCartas.findAll", query = "SELECT t FROM TbZonalCartas t"),
    @NamedQuery(name = "TbZonalCartas.findByIdCorrZonalCartas", query = "SELECT t FROM TbZonalCartas t WHERE t.idCorrZonalCartas = :idCorrZonalCartas"),
    @NamedQuery(name = "TbZonalCartas.findByFechaRegistro", query = "SELECT t FROM TbZonalCartas t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbZonalCartas.findByIdCorrZonal", query = "SELECT t FROM TbZonalCartas t WHERE t.idCorrZonal = :idCorrZonal"),
    @NamedQuery(name = "TbZonalCartas.findByCartaNumero", query = "SELECT t FROM TbZonalCartas t WHERE t.cartaNumero = :cartaNumero"),
    @NamedQuery(name = "TbZonalCartas.findByCartaAnio", query = "SELECT t FROM TbZonalCartas t WHERE t.cartaAnio = :cartaAnio"),
    @NamedQuery(name = "TbZonalCartas.findByCuerpoCarta", query = "SELECT t FROM TbZonalCartas t WHERE t.cuerpoCarta = :cuerpoCarta"),
    @NamedQuery(name = "TbZonalCartas.findByIdUsuarioRegistro", query = "SELECT t FROM TbZonalCartas t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbZonalCartas.findByNombreUsuarioRegistro", query = "SELECT t FROM TbZonalCartas t WHERE t.nombreUsuarioRegistro = :nombreUsuarioRegistro"),
    @NamedQuery(name = "TbZonalCartas.findByIdProvincia", query = "SELECT t FROM TbZonalCartas t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbZonalCartas.findByIdDistrito", query = "SELECT t FROM TbZonalCartas t WHERE t.idDistrito = :idDistrito"),
})
public class TbZonalCartas implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_zonal_cartas")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbZonalCartas")
    @SequenceGenerator(name="myGeneradorTbZonalCartas", sequenceName="se_corr_tb_zonal_cartas",allocationSize=1)
    private Long idCorrZonalCartas;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_corr_zonal")
    private long idCorrZonal;
    @Basic(optional = false)
    @Column(name = "carta_numero")
    private long cartaNumero;
    @Basic(optional = false)
    @Column(name = "carta_anio")
    private int cartaAnio;
    @Basic(optional = false)
    @Column(name = "cuerpo_carta")
    private String cuerpoCarta;
//    @Basic(optional = false)
//    @Column(name = "id_usuario")
//    private String idUsuario;
    @Column(name = "nombre_usuario_destino")
    private String nombreUsuarioDestino;
    @Column(name = "direccion_destino_carta")
    private String direccionDestinoCarta;
    @Column(name = "asunto_carta")
    private String asuntoCarta;
    @Column(name = "referencia_carta")
    private String referenciaCarta;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "oficio_numero")
    private Long oficioNumero;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "id_modelo_carta_usuario")
    private Long idModeloCartaUsuario;
    @Column(name = "id_usuario_registro_respuesta")
    private String idUsuarioRegistroRespuesta;
    @Column(name = "nombre_usuario_registro_respuesta")
    private String nombreUsuarioRegistroRespuesta;
    
    public TbZonalCartas() {
    }

    public TbZonalCartas(Long idCorrZonalCartas) {
        this.idCorrZonalCartas = idCorrZonalCartas;
    }

    public TbZonalCartas(Long idCorrZonalCartas, Date fechaRegistro, long idCorrZonal, long cartaNumero, int cartaAnio, String cuerpoCarta, String idUsuarioRegistro) {
        this.idCorrZonalCartas = idCorrZonalCartas;
        this.fechaRegistro = fechaRegistro;
        this.idCorrZonal = idCorrZonal;
        this.cartaNumero = cartaNumero;
        this.cartaAnio = cartaAnio;
        this.cuerpoCarta = cuerpoCarta;
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Long getIdCorrZonalCartas() {
        return idCorrZonalCartas;
    }

    public void setIdCorrZonalCartas(Long idCorrZonalCartas) {
        this.idCorrZonalCartas = idCorrZonalCartas;
    }
    
    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public long getIdCorrZonal() {
        return idCorrZonal;
    }

    public void setIdCorrZonal(long idCorrZonal) {
        this.idCorrZonal = idCorrZonal;
    }

    public long getCartaNumero() {
        return cartaNumero;
    }

    public void setCartaNumero(long cartaNumero) {
        this.cartaNumero = cartaNumero;
    }

    public int getCartaAnio() {
        return cartaAnio;
    }

    public void setCartaAnio(int cartaAnio) {
        this.cartaAnio = cartaAnio;
    }

    public String getCuerpoCarta() {
        return cuerpoCarta;
    }

    public void setCuerpoCarta(String cuerpoCarta) {
        this.cuerpoCarta = cuerpoCarta;
    }

//    public String getIdUsuario() {
//        return idUsuario;
//    }
//
//    public void setIdUsuario(String idUsuario) {
//        this.idUsuario = idUsuario;
//    }
    
    public String getNombreUsuarioDestino() {
        return nombreUsuarioDestino;
    }

    public void setNombreUsuarioDestino(String nombreUsuarioDestino) {
        this.nombreUsuarioDestino = nombreUsuarioDestino;
    }

    public String getDireccionDestinoCarta() {
        return direccionDestinoCarta;
    }

    public void setDireccionDestinoCarta(String direccionDestinoCarta) {
        this.direccionDestinoCarta = direccionDestinoCarta;
    }

    public String getAsuntoCarta() {
        return asuntoCarta;
    }

    public void setAsuntoCarta(String asuntoCarta) {
        this.asuntoCarta = asuntoCarta;
    }

    public String getReferenciaCarta() {
        return referenciaCarta;
    }

    public void setReferenciaCarta(String referenciaCarta) {
        this.referenciaCarta = referenciaCarta;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    public Long getOficioNumero() {
        return oficioNumero;
    }

    public void setOficioNumero(Long oficioNumero) {
        this.oficioNumero = oficioNumero;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Long getIdModeloCartaUsuario() {
        return idModeloCartaUsuario;
    }

    public void setIdModeloCartaUsuario(Long idModeloCartaUsuario) {
        this.idModeloCartaUsuario = idModeloCartaUsuario;
    }

    public String getIdUsuarioRegistroRespuesta() {
        return idUsuarioRegistroRespuesta;
    }

    public void setIdUsuarioRegistroRespuesta(String idUsuarioRegistroRespuesta) {
        this.idUsuarioRegistroRespuesta = idUsuarioRegistroRespuesta;
    }

    public String getNombreUsuarioRegistroRespuesta() {
        return nombreUsuarioRegistroRespuesta;
    }

    public void setNombreUsuarioRegistroRespuesta(String nombreUsuarioRegistroRespuesta) {
        this.nombreUsuarioRegistroRespuesta = nombreUsuarioRegistroRespuesta;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrZonalCartas != null ? idCorrZonalCartas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbZonalCartas)) {
            return false;
        }
        TbZonalCartas other = (TbZonalCartas) object;
        if ((this.idCorrZonalCartas == null && other.idCorrZonalCartas != null) || (this.idCorrZonalCartas != null && !this.idCorrZonalCartas.equals(other.idCorrZonalCartas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbZonalCartas[ idCorrZonalCartas=" + idCorrZonalCartas + " ]";
    }
    
}
