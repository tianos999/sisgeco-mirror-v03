/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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

/**
 *
 * @author cmop
 */
@Entity
@Table(name = "control_calidad.tb_control_calidad_programa_puntos_prueba")
@NamedQueries({
    @NamedQuery(name = "TbControlCalidadProgramaPuntosPrueba.findAll", query = "SELECT t FROM TbControlCalidadProgramaPuntosPrueba t"),
    @NamedQuery(name = "TbControlCalidadProgramaPuntosPrueba.findByIdCorrControlCalidadProgramaPuntosPrueba", query = "SELECT t FROM TbControlCalidadProgramaPuntosPrueba t WHERE t.idCorrControlCalidadProgramaPuntosPrueba = :idCorrControlCalidadProgramaPuntosPrueba"),
    @NamedQuery(name = "TbControlCalidadProgramaPuntosPrueba.findByFecha", query = "SELECT t FROM TbControlCalidadProgramaPuntosPrueba t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbControlCalidadProgramaPuntosPrueba.findByHora", query = "SELECT t FROM TbControlCalidadProgramaPuntosPrueba t WHERE t.hora = :hora"),
    @NamedQuery(name = "TbControlCalidadProgramaPuntosPrueba.findByValor", query = "SELECT t FROM TbControlCalidadProgramaPuntosPrueba t WHERE t.valor = :valor")})
public class TbControlCalidadProgramaPuntosPrueba implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbControlCalidadProgramaPuntosPrueba", sequenceName = "control_calidad.tb_control_calidad_programa_p_id_corr_control_calidad_progr_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbControlCalidadProgramaPuntosPrueba", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "id_corr_control_calidad_programa_puntos_prueba")
    private Long idCorrControlCalidadProgramaPuntosPrueba;
    @Basic(optional = true)
    @Column(name = "fecha")
    private Date fecha;
    @Basic(optional = true)
    @Column(name = "hora")
    private String hora;
    @Basic(optional = true)
    @Column(name = "valor")
    private BigDecimal valor;
    @JoinColumn(name = "codigo_parametro", referencedColumnName = "codigo_parametro")
    @ManyToOne(optional = false)
    private TbControlCalidadParametros codigoParametro;
    @JoinColumn(name = "numero_programa_detalle", referencedColumnName = "numero_programa_detalle")
    @ManyToOne(optional = false)
    private TbControlCalidadProgramaPuntos numeroProgramaDetalle;
    @Basic(optional = false)
    @Column(name = "fecha_programada")
    private Date fechaProgramada;
    @Basic(optional = true)
    @Column(name = "fecha_registro")
    private Date fechaRegistro;
    @Basic(optional = true)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;

    public TbControlCalidadProgramaPuntosPrueba() {
    }

    public TbControlCalidadProgramaPuntosPrueba(Long idCorrControlCalidadProgramaPuntosPrueba) {
        this.idCorrControlCalidadProgramaPuntosPrueba = idCorrControlCalidadProgramaPuntosPrueba;
    }

    public TbControlCalidadProgramaPuntosPrueba(Long idCorrControlCalidadProgramaPuntosPrueba, Date fecha, String hora, BigDecimal valor, Date fechaProgramada, Date fechaRegistro, String usuarioRegistro) {
        this.idCorrControlCalidadProgramaPuntosPrueba = idCorrControlCalidadProgramaPuntosPrueba;
        this.fecha = fecha;
        this.hora = hora;
        this.valor = valor;
        this.fechaProgramada = fechaProgramada;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = usuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(Date fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    public Long getIdCorrControlCalidadProgramaPuntosPrueba() {
        return idCorrControlCalidadProgramaPuntosPrueba;
    }

    public void setIdCorrControlCalidadProgramaPuntosPrueba(Long idCorrControlCalidadProgramaPuntosPrueba) {
        this.idCorrControlCalidadProgramaPuntosPrueba = idCorrControlCalidadProgramaPuntosPrueba;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public TbControlCalidadParametros getCodigoParametro() {
        return codigoParametro;
    }

    public void setCodigoParametro(TbControlCalidadParametros codigoParametro) {
        this.codigoParametro = codigoParametro;
    }

    public TbControlCalidadProgramaPuntos getNumeroProgramaDetalle() {
        return numeroProgramaDetalle;
    }

    public void setNumeroProgramaDetalle(TbControlCalidadProgramaPuntos numeroProgramaDetalle) {
        this.numeroProgramaDetalle = numeroProgramaDetalle;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrControlCalidadProgramaPuntosPrueba != null ? idCorrControlCalidadProgramaPuntosPrueba.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbControlCalidadProgramaPuntosPrueba)) {
            return false;
        }
        TbControlCalidadProgramaPuntosPrueba other = (TbControlCalidadProgramaPuntosPrueba) object;
        if ((this.idCorrControlCalidadProgramaPuntosPrueba == null && other.idCorrControlCalidadProgramaPuntosPrueba != null) || (this.idCorrControlCalidadProgramaPuntosPrueba != null && !this.idCorrControlCalidadProgramaPuntosPrueba.equals(other.idCorrControlCalidadProgramaPuntosPrueba))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidadessisgeco.TbControlCalidadProgramaPuntosPrueba[ idCorrControlCalidadProgramaPuntosPrueba=" + idCorrControlCalidadProgramaPuntosPrueba + " ]";
    }

}
