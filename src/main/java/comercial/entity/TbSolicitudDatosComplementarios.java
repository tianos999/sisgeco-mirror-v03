/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
@Table(name = "tb_solicitud_datos_complementarios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findAll", query = "SELECT t FROM TbSolicitudDatosComplementarios t"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByNumSolicitud", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.tbSolicitudDatosComplementariosPK.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByIdTipoComplementoSolicitudT", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.tbSolicitudDatosComplementariosPK.idTipoComplementoSolicitudT = :idTipoComplementoSolicitudT"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByNumSolicitudIdTipoComplementoSolicitudT", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.tbSolicitudDatosComplementariosPK.numSolicitud = :numSolicitud   and  t.tbSolicitudDatosComplementariosPK.idTipoComplementoSolicitudT = :idTipoComplementoSolicitudT"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByIdProvincia", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByIdDistrito", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByIdTipoDocumentoT", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByCodigoCliente", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.codigoCliente = :codigoCliente"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByNombre", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByNumZona", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.numZona = :numZona"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByNumVia", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.numVia = :numVia"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByNroMunicipal", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.nroMunicipal = :nroMunicipal"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByManzana", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.manzana = :manzana"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByLote", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByDireccion", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.direccion = :direccion"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByReferencia", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.referencia = :referencia"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByApellidoPaterno", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByApellidoMaterno", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.apellidoMaterno = :apellidoMaterno"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByNombreCompletoCliente", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.nombreCompletoCliente = :nombreCompletoCliente"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByTelefono", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.telefono = :telefono"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByCelular", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.celular = :celular"),
    @NamedQuery(name = "TbSolicitudDatosComplementarios.findByEmail", query = "SELECT t FROM TbSolicitudDatosComplementarios t WHERE t.email = :email")})
public class TbSolicitudDatosComplementarios implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Column(name = "codigo_cliente")
    private String codigoCliente;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "num_zona")
    private Integer numZona;
    @Column(name = "num_via")
    private Integer numVia;
    @Column(name = "nro_municipal")
    private String nroMunicipal;
    @Column(name = "manzana")
    private String manzana;
    @Column(name = "lote")
    private String lote;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "referencia")
    private String referencia;
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Column(name = "nombre_completo_cliente")
    private String nombreCompletoCliente;    
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "celular")
    private String celular;
    @Column(name = "id_tipo_edificacion_t")
    private String idTipoEdificacionT;
    @Column(name = "email")
    private String email;
    @Column(name = "id_tipo_uso_t")
    private String idTipoUsoT;
    @Column(name = "predio_formal")
    private Boolean predioFormal;
    @Column(name = "predio_inscrito_sunarp")
    private Boolean predioInscritoSunarp;
    @Column(name = "unidad_gran_consumo")
    private Boolean unidadGranConsumo;
    @Column(name = "propiedad_horizontal")
    private Boolean propiedadHorizontal;
    @Column(name = "unidad_inmobiliaria")
    private Boolean unidadInmobiliaria;
    @Column(name = "junta_propietarios")
    private Boolean juntaPropietarios;
    @Column(name = "id_tipo_conexion_especial_t")
    private Integer idConexionEspecial;
    @Column(name = "id_tipo_servicio_predio_t")
    private Integer idTipoServicioPredio;
    @Column(name = "id_tipo_estado_predio_solicitud_t")
    private Integer idSituacionPredio;
    @Column(name = "desc_otro_estado_predio")
    private String descOtroSituacionPredio;
    @Column(name = "flag_vigencia_conexion_permanente")
    private Boolean flagVigenciaConexion;
    @Column(name="meses_vigencia_conexion_temporal")
    private Integer mesesVigenciaConexion;
    @Column(name="num_medidor_instalado")
    private String numMedidorInstalado;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud", insertable = false, updatable = false)
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbSolicitudServicio tbSolicitudServicio;

    public TbSolicitudDatosComplementarios() {
    }

    public TbSolicitudDatosComplementarios(TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK) {
        this.tbSolicitudDatosComplementariosPK = tbSolicitudDatosComplementariosPK;
    }

    public TbSolicitudDatosComplementarios(long numSolicitud, String idTipoComplementoSolicitudT) {
        this.tbSolicitudDatosComplementariosPK = new TbSolicitudDatosComplementariosPK(numSolicitud, idTipoComplementoSolicitudT);
    }

    public TbSolicitudDatosComplementariosPK getTbSolicitudDatosComplementariosPK() {
        return tbSolicitudDatosComplementariosPK;
    }

    public void setTbSolicitudDatosComplementariosPK(TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK) {
        this.tbSolicitudDatosComplementariosPK = tbSolicitudDatosComplementariosPK;
    }

    public String getIdTipoEdificacionT() {
        return idTipoEdificacionT;
    }

    public void setIdTipoEdificacionT(String idTipoEdificacionT) {
        this.idTipoEdificacionT = idTipoEdificacionT;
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

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(String codigoCliente) {
        this.codigoCliente = codigoCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public String getNroMunicipal() {
        return nroMunicipal;
    }

    public void setNroMunicipal(String nroMunicipal) {
        this.nroMunicipal = nroMunicipal;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }
    
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIdTipoUsoT() {
        return idTipoUsoT;
    }

    public void setIdTipoUsoT(String idTipoUsoT) {
        this.idTipoUsoT = idTipoUsoT;
    }

    public Boolean getJuntaPropietarios() {
        return juntaPropietarios;
    }

    public void setJuntaPropietarios(Boolean juntaPropietarios) {
        this.juntaPropietarios = juntaPropietarios;
    }

    public Boolean getPredioInscritoSunarp() {
        return predioInscritoSunarp;
    }

    public void setPredioInscritoSunarp(Boolean predioInscritoSunarp) {
        this.predioInscritoSunarp = predioInscritoSunarp;
    }
    
    public Boolean getPredioFormal() {
        return predioFormal;
    }

    public void setPredioFormal(Boolean predioFormal) {
        this.predioFormal = predioFormal;
    }

    public Boolean getPropiedadHorizontal() {
        return propiedadHorizontal;
    }

    public void setPropiedadHorizontal(Boolean propiedadHorizontal) {
        this.propiedadHorizontal = propiedadHorizontal;
    }

    public Boolean getUnidadGranConsumo() {
        return unidadGranConsumo;
    }

    public void setUnidadGranConsumo(Boolean unidadGranConsumo) {
        this.unidadGranConsumo = unidadGranConsumo;
    }

    public Boolean getUnidadInmobiliaria() {
        return unidadInmobiliaria;
    }

    public void setUnidadInmobiliaria(Boolean unidadInmobiliaria) {
        this.unidadInmobiliaria = unidadInmobiliaria;
    }
    
    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public Integer getIdConexionEspecial() {
        return idConexionEspecial;
    }

    public void setIdConexionEspecial(Integer idConexionEspecial) {
        this.idConexionEspecial = idConexionEspecial;
    }

    public Integer getIdTipoServicioPredio() {
        return idTipoServicioPredio;
    }

    public void setIdTipoServicioPredio(Integer idTipoServicioPredio) {
        this.idTipoServicioPredio = idTipoServicioPredio;
    }

    public Integer getIdSituacionPredio() {
        return idSituacionPredio;
    }

    public void setIdSituacionPredio(Integer idSituacionPredio) {
        this.idSituacionPredio = idSituacionPredio;
    }

    public String getDescOtroSituacionPredio() {
        return descOtroSituacionPredio;
    }

    public void setDescOtroSituacionPredio(String descOtroSituacionPredio) {
        this.descOtroSituacionPredio = descOtroSituacionPredio;
    }

    public Boolean getFlagVigenciaConexion() {
        return flagVigenciaConexion;
    }

    public void setFlagVigenciaConexion(Boolean flagVigenciaConexion) {
        this.flagVigenciaConexion = flagVigenciaConexion;
    }

    public Integer getMesesVigenciaConexion() {
        return mesesVigenciaConexion;
    }

    public void setMesesVigenciaConexion(Integer mesesVigenciaConexion) {
        this.mesesVigenciaConexion = mesesVigenciaConexion;
    }

    public String getNumMedidorInstalado() {
        return numMedidorInstalado;
    }

    public void setNumMedidorInstalado(String numMedidorInstalado) {
        this.numMedidorInstalado = numMedidorInstalado;
    }
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbSolicitudDatosComplementariosPK != null ? tbSolicitudDatosComplementariosPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudDatosComplementarios)) {
            return false;
        }
        TbSolicitudDatosComplementarios other = (TbSolicitudDatosComplementarios) object;
        if ((this.tbSolicitudDatosComplementariosPK == null && other.tbSolicitudDatosComplementariosPK != null) || (this.tbSolicitudDatosComplementariosPK != null && !this.tbSolicitudDatosComplementariosPK.equals(other.tbSolicitudDatosComplementariosPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSolicitudDatosComplementarios[ tbSolicitudDatosComplementariosPK=" + tbSolicitudDatosComplementariosPK + " ]";
    }
}
