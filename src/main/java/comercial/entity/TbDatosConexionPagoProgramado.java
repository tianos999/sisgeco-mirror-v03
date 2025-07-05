/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_datos_conexion_pago_programado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findAll", query = "SELECT t FROM TbDatosConexionPagoProgramado t"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByIdCorrDatosConexionPagoProgramado", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.idCorrDatosConexionPagoProgramado = :idCorrDatosConexionPagoProgramado"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByMerchant", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.merchant = :merchant"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByOrigin", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.origin = :origin"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByAccessKey", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.accessKey = :accessKey"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findBySecretKey", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.secretKey = :secretKey"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByFlagHabilitado", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlRegistroAfiliacion", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlRegistroAfiliacion = :urlRegistroAfiliacion"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlCambioProducto", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlCambioProducto = :urlCambioProducto"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlDesafiliacion", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlDesafiliacion = :urlDesafiliacion"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlSolicitudAfiliacion", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlSolicitudAfiliacion = :urlSolicitudAfiliacion"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlListarProductos", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlListarProductos = :urlListarProductos"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlMantenimientoAfiliacion", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlMantenimientoAfiliacion = :urlMantenimientoAfiliacion"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlMantenimientoLotesCargos", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlMantenimientoLotesCargos = :urlMantenimientoLotesCargos"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlSuspenderReactivarCargos", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlSuspenderReactivarCargos = :urlSuspenderReactivarCargos"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlConsultaAfiliacion", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlConsultaAfiliacion = :urlConsultaAfiliacion"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlConsultaSolicitudAfiliacion", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlConsultaSolicitudAfiliacion = :urlConsultaSolicitudAfiliacion"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlConsultaCargo", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlConsultaCargo = :urlConsultaCargo"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlConultaLotes", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlConultaLotes = :urlConultaLotes"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlListadoAfiliaciones", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlListadoAfiliaciones = :urlListadoAfiliaciones"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlListadoCargos", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlListadoCargos = :urlListadoCargos"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlListadoSolicitudAfiliacion", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlListadoSolicitudAfiliacion = :urlListadoSolicitudAfiliacion"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlListadoLotes", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlListadoLotes = :urlListadoLotes"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlListadoActualizacionTarjetas", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlListadoActualizacionTarjetas = :urlListadoActualizacionTarjetas"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlAprobarRechazarSolicitudes", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlAprobarRechazarSolicitudes = :urlAprobarRechazarSolicitudes"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlCreacionCargos", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlCreacionCargos = :urlCreacionCargos"),
    @NamedQuery(name = "TbDatosConexionPagoProgramado.findByUrlListadoSolicitudesAfiliacionEmisores", query = "SELECT t FROM TbDatosConexionPagoProgramado t WHERE t.urlListadoSolicitudesAfiliacionEmisores = :urlListadoSolicitudesAfiliacionEmisores")})
public class TbDatosConexionPagoProgramado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_datos_conexion_pago_programado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbDatosConexionPagoProgramado")
    @SequenceGenerator(name = "myGeneradorTbDatosConexionPagoProgramado", sequenceName = "tb_datos_conexion_pago_progra_id_corr_datos_conexion_pago_p_seq", allocationSize = 1)
    private Long idCorrDatosConexionPagoProgramado;
    @Column(name = "merchant")
    private String merchant;
    @Column(name = "origin")
    private Integer origin;
    @Column(name = "access_key")
    private String accessKey;
    @Column(name = "secret_key")
    private String secretKey;
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;
    @Column(name = "url_registro_afiliacion")
    private String urlRegistroAfiliacion;
    @Column(name = "url_cambio_producto")
    private String urlCambioProducto;
    @Column(name = "url_desafiliacion")
    private String urlDesafiliacion;
    @Column(name = "url_solicitud_afiliacion")
    private String urlSolicitudAfiliacion;
    @Column(name = "url_listar_productos")
    private String urlListarProductos;
    @Column(name = "url_mantenimiento_afiliacion")
    private String urlMantenimientoAfiliacion;
    @Column(name = "url_mantenimiento_lotes_cargos")
    private String urlMantenimientoLotesCargos;
    @Column(name = "url_suspender_reactivar_cargos")
    private String urlSuspenderReactivarCargos;
    @Column(name = "url_consulta_afiliacion")
    private String urlConsultaAfiliacion;
    @Column(name = "url_consulta_solicitud_afiliacion")
    private String urlConsultaSolicitudAfiliacion;
    @Column(name = "url_consulta_cargo")
    private String urlConsultaCargo;
    @Column(name = "url_conulta_lotes")
    private String urlConultaLotes;
    @Column(name = "url_listado_afiliaciones")
    private String urlListadoAfiliaciones;
    @Column(name = "url_listado_cargos")
    private String urlListadoCargos;
    @Column(name = "url_listado_solicitud_afiliacion")
    private String urlListadoSolicitudAfiliacion;
    @Column(name = "url_listado_lotes")
    private String urlListadoLotes;
    @Column(name = "url_listado_actualizacion_tarjetas")
    private String urlListadoActualizacionTarjetas;
    @Column(name = "url_aprobar_rechazar_solicitudes")
    private String urlAprobarRechazarSolicitudes;
    @Column(name = "url_creacion_cargos")
    private String urlCreacionCargos;
    @Column(name = "url_listado_solicitudes_afiliacion_emisores")
    private String urlListadoSolicitudesAfiliacionEmisores;
    @Column(name = "url_security")
    private String urlSecurity;
    @Column(name = "codigo_producto")
    private String codigoProducto;
    @Column(name = "url_sesion")
    private String urlSesion;
    @Column(name = "url_autorizacion")
    private String urlAutorizacion;
    @Column(name = "url_libreria_js")
    private String urlLibreriaJS;
    @Column(name = "url_verificar_token")
    private String urlVerificarToken;
    @Column(name = "url_consultar_pedido")
    private String urlConsultarPedido;

    public TbDatosConexionPagoProgramado() {
    }

    public TbDatosConexionPagoProgramado(Long idCorrDatosConexionPagoProgramado) {
        this.idCorrDatosConexionPagoProgramado = idCorrDatosConexionPagoProgramado;
    }

    public Long getIdCorrDatosConexionPagoProgramado() {
        return idCorrDatosConexionPagoProgramado;
    }

    public void setIdCorrDatosConexionPagoProgramado(Long idCorrDatosConexionPagoProgramado) {
        this.idCorrDatosConexionPagoProgramado = idCorrDatosConexionPagoProgramado;
    }

    public String getMerchant() {
        return merchant;
    }

    public void setMerchant(String merchant) {
        this.merchant = merchant;
    }

    public Integer getOrigin() {
        return origin;
    }

    public void setOrigin(Integer origin) {
        this.origin = origin;
    }

    public String getAccessKey() {
        return accessKey;
    }

    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }

    public String getSecretKey() {
        return secretKey;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public String getUrlRegistroAfiliacion() {
        return urlRegistroAfiliacion;
    }

    public void setUrlRegistroAfiliacion(String urlRegistroAfiliacion) {
        this.urlRegistroAfiliacion = urlRegistroAfiliacion;
    }

    public String getUrlCambioProducto() {
        return urlCambioProducto;
    }

    public void setUrlCambioProducto(String urlCambioProducto) {
        this.urlCambioProducto = urlCambioProducto;
    }

    public String getUrlDesafiliacion() {
        return urlDesafiliacion;
    }

    public void setUrlDesafiliacion(String urlDesafiliacion) {
        this.urlDesafiliacion = urlDesafiliacion;
    }

    public String getUrlSolicitudAfiliacion() {
        return urlSolicitudAfiliacion;
    }

    public void setUrlSolicitudAfiliacion(String urlSolicitudAfiliacion) {
        this.urlSolicitudAfiliacion = urlSolicitudAfiliacion;
    }

    public String getUrlListarProductos() {
        return urlListarProductos;
    }

    public void setUrlListarProductos(String urlListarProductos) {
        this.urlListarProductos = urlListarProductos;
    }

    public String getUrlMantenimientoAfiliacion() {
        return urlMantenimientoAfiliacion;
    }

    public void setUrlMantenimientoAfiliacion(String urlMantenimientoAfiliacion) {
        this.urlMantenimientoAfiliacion = urlMantenimientoAfiliacion;
    }

    public String getUrlMantenimientoLotesCargos() {
        return urlMantenimientoLotesCargos;
    }

    public void setUrlMantenimientoLotesCargos(String urlMantenimientoLotesCargos) {
        this.urlMantenimientoLotesCargos = urlMantenimientoLotesCargos;
    }

    public String getUrlSuspenderReactivarCargos() {
        return urlSuspenderReactivarCargos;
    }

    public void setUrlSuspenderReactivarCargos(String urlSuspenderReactivarCargos) {
        this.urlSuspenderReactivarCargos = urlSuspenderReactivarCargos;
    }

    public String getUrlConsultaAfiliacion() {
        return urlConsultaAfiliacion;
    }

    public void setUrlConsultaAfiliacion(String urlConsultaAfiliacion) {
        this.urlConsultaAfiliacion = urlConsultaAfiliacion;
    }

    public String getUrlConsultaSolicitudAfiliacion() {
        return urlConsultaSolicitudAfiliacion;
    }

    public void setUrlConsultaSolicitudAfiliacion(String urlConsultaSolicitudAfiliacion) {
        this.urlConsultaSolicitudAfiliacion = urlConsultaSolicitudAfiliacion;
    }

    public String getUrlConsultaCargo() {
        return urlConsultaCargo;
    }

    public void setUrlConsultaCargo(String urlConsultaCargo) {
        this.urlConsultaCargo = urlConsultaCargo;
    }

    public String getUrlConultaLotes() {
        return urlConultaLotes;
    }

    public void setUrlConultaLotes(String urlConultaLotes) {
        this.urlConultaLotes = urlConultaLotes;
    }

    public String getUrlListadoAfiliaciones() {
        return urlListadoAfiliaciones;
    }

    public void setUrlListadoAfiliaciones(String urlListadoAfiliaciones) {
        this.urlListadoAfiliaciones = urlListadoAfiliaciones;
    }

    public String getUrlListadoCargos() {
        return urlListadoCargos;
    }

    public void setUrlListadoCargos(String urlListadoCargos) {
        this.urlListadoCargos = urlListadoCargos;
    }

    public String getUrlListadoSolicitudAfiliacion() {
        return urlListadoSolicitudAfiliacion;
    }

    public void setUrlListadoSolicitudAfiliacion(String urlListadoSolicitudAfiliacion) {
        this.urlListadoSolicitudAfiliacion = urlListadoSolicitudAfiliacion;
    }

    public String getUrlListadoLotes() {
        return urlListadoLotes;
    }

    public void setUrlListadoLotes(String urlListadoLotes) {
        this.urlListadoLotes = urlListadoLotes;
    }

    public String getUrlListadoActualizacionTarjetas() {
        return urlListadoActualizacionTarjetas;
    }

    public void setUrlListadoActualizacionTarjetas(String urlListadoActualizacionTarjetas) {
        this.urlListadoActualizacionTarjetas = urlListadoActualizacionTarjetas;
    }

    public String getUrlAprobarRechazarSolicitudes() {
        return urlAprobarRechazarSolicitudes;
    }

    public void setUrlAprobarRechazarSolicitudes(String urlAprobarRechazarSolicitudes) {
        this.urlAprobarRechazarSolicitudes = urlAprobarRechazarSolicitudes;
    }

    public String getUrlCreacionCargos() {
        return urlCreacionCargos;
    }

    public void setUrlCreacionCargos(String urlCreacionCargos) {
        this.urlCreacionCargos = urlCreacionCargos;
    }

    public String getUrlListadoSolicitudesAfiliacionEmisores() {
        return urlListadoSolicitudesAfiliacionEmisores;
    }

    public void setUrlListadoSolicitudesAfiliacionEmisores(String urlListadoSolicitudesAfiliacionEmisores) {
        this.urlListadoSolicitudesAfiliacionEmisores = urlListadoSolicitudesAfiliacionEmisores;
    }

    public String getUrlSecurity() {
        return urlSecurity;
    }

    public void setUrlSecurity(String urlSecurity) {
        this.urlSecurity = urlSecurity;
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public void setCodigoProducto(String codigoProducto) {
        this.codigoProducto = codigoProducto;
    }

    public String getUrlSesion() {
        return urlSesion;
    }

    public void setUrlSesion(String urlSesion) {
        this.urlSesion = urlSesion;
    }

    public String getUrlAutorizacion() {
        return urlAutorizacion;
    }

    public void setUrlAutorizacion(String urlAutorizacion) {
        this.urlAutorizacion = urlAutorizacion;
    }

    public String getUrlLibreriaJS() {
        return urlLibreriaJS;
    }

    public void setUrlLibreriaJS(String urlLibreriaJS) {
        this.urlLibreriaJS = urlLibreriaJS;
    }

    public String getUrlVerificarToken() {
        return urlVerificarToken;
    }

    public void setUrlVerificarToken(String urlVerificarToken) {
        this.urlVerificarToken = urlVerificarToken;
    }

    public String getUrlConsultarPedido() {
        return urlConsultarPedido;
    }

    public void setUrlConsultarPedido(String urlConsultarPedido) {
        this.urlConsultarPedido = urlConsultarPedido;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDatosConexionPagoProgramado != null ? idCorrDatosConexionPagoProgramado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDatosConexionPagoProgramado)) {
            return false;
        }
        TbDatosConexionPagoProgramado other = (TbDatosConexionPagoProgramado) object;
        if ((this.idCorrDatosConexionPagoProgramado == null && other.idCorrDatosConexionPagoProgramado != null) || (this.idCorrDatosConexionPagoProgramado != null && !this.idCorrDatosConexionPagoProgramado.equals(other.idCorrDatosConexionPagoProgramado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbDatosConexionPagoProgramado{" + "idCorrDatosConexionPagoProgramado=" + idCorrDatosConexionPagoProgramado + ", merchant=" + merchant + ", accessKey=" + accessKey + ", secretKey=" + secretKey + ", flagHabilitado=" + flagHabilitado + ", urlListadoAfiliaciones=" + urlListadoAfiliaciones + ", urlCreacionCargos=" + urlCreacionCargos + '}';
    }
    
}
