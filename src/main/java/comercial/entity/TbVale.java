/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_vale")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbVale.findAll", query = "SELECT t FROM TbVale t"),
    @NamedQuery(name = "TbVale.findByIdCorrVale", query = "SELECT t FROM TbVale t WHERE t.idCorrVale = :idCorrVale"),
    @NamedQuery(name = "TbVale.findByIdProvincia", query = "SELECT t FROM TbVale t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbVale.findByIdDistrito", query = "SELECT t FROM TbVale t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbVale.findByNumVale", query = "SELECT t FROM TbVale t WHERE t.numVale = :numVale"),
    @NamedQuery(name = "TbVale.findByTotalVales", query = "SELECT t FROM TbVale t WHERE t.totalVales = :totalVales"),
    @NamedQuery(name = "TbVale.findByCantidadMetrosCubicos", query = "SELECT t FROM TbVale t WHERE t.cantidadMetrosCubicos = :cantidadMetrosCubicos"),
    @NamedQuery(name = "TbVale.findByImporteXMetroCubico", query = "SELECT t FROM TbVale t WHERE t.importeXMetroCubico = :importeXMetroCubico"),
    @NamedQuery(name = "TbVale.findByImporteTotalVale", query = "SELECT t FROM TbVale t WHERE t.importeTotalVale = :importeTotalVale"),
    @NamedQuery(name = "TbVale.findByFechaGeneracion", query = "SELECT t FROM TbVale t WHERE t.fechaGeneracion = :fechaGeneracion"),
    @NamedQuery(name = "TbVale.findByDniUsuario", query = "SELECT t FROM TbVale t WHERE t.dniUsuario = :dniUsuario"),
    @NamedQuery(name = "TbVale.findByNombreUsuario", query = "SELECT t FROM TbVale t WHERE t.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "TbVale.findByPlacaCisterna", query = "SELECT t FROM TbVale t WHERE t.placaCisterna = :placaCisterna"),
    @NamedQuery(name = "TbVale.findByNumInscripcion", query = "SELECT t FROM TbVale t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbVale.findByIdTipoDocumentoT", query = "SELECT t FROM TbVale t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbVale.findByIdCliente", query = "SELECT t FROM TbVale t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbVale.findByNombreCliente", query = "SELECT t FROM TbVale t WHERE t.nombreCliente = :nombreCliente"),
    @NamedQuery(name = "TbVale.findByPozoDescripcion", query = "SELECT t FROM TbVale t WHERE t.pozoDescripcion = :pozoDescripcion"),
    @NamedQuery(name = "TbVale.findByIdTipoMedioDespachoT", query = "SELECT t FROM TbVale t WHERE t.idTipoMedioDespachoT = :idTipoMedioDespachoT"),
    @NamedQuery(name = "TbVale.findByIdTipoDespachoAguaT", query = "SELECT t FROM TbVale t WHERE t.idTipoDespachoAguaT = :idTipoDespachoAguaT"),
    @NamedQuery(name = "TbVale.findByFechaVencimiento", query = "SELECT t FROM TbVale t WHERE t.fechaVencimiento = :fechaVencimiento"),
    @NamedQuery(name = "TbVale.findByIdEstadoValeT", query = "SELECT t FROM TbVale t WHERE t.idEstadoValeT = :idEstadoValeT"),
    @NamedQuery(name = "TbVale.findByDespachadorDni", query = "SELECT t FROM TbVale t WHERE t.despachadorDni = :despachadorDni"),
    @NamedQuery(name = "TbVale.findByDespachadorApPaterno", query = "SELECT t FROM TbVale t WHERE t.despachadorApPaterno = :despachadorApPaterno"),
    @NamedQuery(name = "TbVale.findByDespachadorApMaterno", query = "SELECT t FROM TbVale t WHERE t.despachadorApMaterno = :despachadorApMaterno"),
    @NamedQuery(name = "TbVale.findByDespachadorNombres", query = "SELECT t FROM TbVale t WHERE t.despachadorNombres = :despachadorNombres"),
    @NamedQuery(name = "TbVale.findByDespachoFecha", query = "SELECT t FROM TbVale t WHERE t.despachoFecha = :despachoFecha"),
    //@NamedQuery(name = "TbVale.findByDespachoHora", query = "SELECT t FROM TbVale t WHERE t.despachoHora = :despachoHora"),
    @NamedQuery(name = "TbVale.findByLecturaInicial", query = "SELECT t FROM TbVale t WHERE t.lecturaInicial = :lecturaInicial"),
    @NamedQuery(name = "TbVale.findByLecturaFinal", query = "SELECT t FROM TbVale t WHERE t.lecturaFinal = :lecturaFinal"),
    @NamedQuery(name = "TbVale.findByCodigoMedidor", query = "SELECT t FROM TbVale t WHERE t.codigoMedidor = :codigoMedidor"),
    @NamedQuery(name = "TbVale.findByNombreApellidoConductor", query = "SELECT t FROM TbVale t WHERE t.nombreApellidoConductor = :nombreApellidoConductor"),
    @NamedQuery(name = "TbVale.findByDniConductor", query = "SELECT t FROM TbVale t WHERE t.dniConductor = :dniConductor"),
    @NamedQuery(name = "TbVale.findByObservaciones", query = "SELECT t FROM TbVale t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbVale.findByDespachoHoraInicio", query = "SELECT t FROM TbVale t WHERE t.despachoHoraInicio = :despachoHoraInicio"),
    @NamedQuery(name = "TbVale.findByDespachoHoraFinal", query = "SELECT t FROM TbVale t WHERE t.despachoHoraFinal = :despachoHoraFinal")})
public class TbVale implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbVale")
    @SequenceGenerator(name = "myGeneradorTbVale", sequenceName = "tb_vale_id_corr_vale_seq", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_vale")
    private Long idCorrVale;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "num_vale")
    private int numVale;
    @Basic(optional = false)
    @Column(name = "total_vales")
    private int totalVales;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "cantidad_metros_cubicos")
    private BigDecimal cantidadMetrosCubicos;
    @Basic(optional = false)
    @Column(name = "importe_x_metro_cubico")
    private BigDecimal importeXMetroCubico;
    @Basic(optional = false)
    @Column(name = "importe_total_vale")
    private BigDecimal importeTotalVale;
    @Basic(optional = false)
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaGeneracion;
    @Basic(optional = false)
    @Column(name = "dni_usuario")
    private String dniUsuario;
    @Basic(optional = false)
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Column(name = "placa_cisterna")
    private String placaCisterna;
    @Column(name = "num_inscripcion")
    private BigInteger numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Basic(optional = false)
    @Column(name = "nombre_cliente")
    private String nombreCliente;
    @Basic(optional = false)
    @Column(name = "pozo_descripcion")
    private String pozoDescripcion;
    @Basic(optional = false)
    @Column(name = "id_tipo_medio_despacho_t")
    private String idTipoMedioDespachoT;
    @Basic(optional = false)
    @Column(name = "id_tipo_despacho_agua_t")
    private String idTipoDespachoAguaT;
    @Basic(optional = false)
    @Column(name = "fecha_vencimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaVencimiento;
    @Basic(optional = false)
    @Column(name = "id_estado_vale_t")
    private String idEstadoValeT;
    @Column(name = "despachador_dni")
    private String despachadorDni;
    @Column(name = "despachador_ap_paterno")
    private String despachadorApPaterno;
    @Column(name = "despachador_ap_materno")
    private String despachadorApMaterno;
    @Column(name = "despachador_nombres")
    private String despachadorNombres;
    @Column(name = "despacho_fecha")
    @Temporal(TemporalType.DATE)
    private Date despachoFecha;
    /*@Column(name = "despacho_hora")
    @Temporal(TemporalType.TIME)
    private Date despachoHora;*/
    @Column(name = "lectura_inicial")
    private Integer lecturaInicial;
    @Column(name = "lectura_final")
    private Integer lecturaFinal;
    @Column(name = "codigo_medidor")
    private String codigoMedidor;
    @Column(name = "nombre_apellido_conductor")
    private String nombreApellidoConductor;
    @Column(name = "dni_conductor")
    private String dniConductor;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "despacho_hora_inicio")
    @Temporal(TemporalType.TIME)
    private Date despachoHoraInicio;
    @Column(name = "despacho_hora_final")
    @Temporal(TemporalType.TIME)
    private Date despachoHoraFinal;
    @Column(name = "flag_Liquidado")
    private Boolean flagLiquidado;
    @Column(name = "fecha_registro_despacho_sistema")
    @Temporal(TemporalType.DATE)
    private Date fechaRegistroDespachoSistema;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbVale")
    private TbValeDestino tbValeDestino;
    @JoinColumn(name = "id_corr_pozo", referencedColumnName = "id_corr_pozo")
    @ManyToOne(optional = false)
    private TbPozo tbPozo;
    @JoinColumn(name = "id_corr_compra_vales", referencedColumnName = "id_corr_compra_vales")
    @ManyToOne(optional = false)
    private TbCompraVales tbCompraVales;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbVale")
    private Collection<TbValeGuiaRemision> tbValeGuiaRemisionCollection;
    public TbVale() {
    }

    public TbVale(Long idCorrVale) {
        this.idCorrVale = idCorrVale;
    }

    public TbVale(Long idCorrVale, int idProvincia, int idDistrito, int numVale, int totalVales, BigDecimal cantidadMetrosCubicos, BigDecimal importeXMetroCubico, BigDecimal importeTotalVale, Date fechaGeneracion, String dniUsuario, String nombreUsuario, String idTipoDocumentoT, String idCliente, String nombreCliente, String pozoDescripcion, String idTipoMedioDespachoT, String idTipoDespachoAguaT, Date fechaVencimiento, String idEstadoValeT) {
        this.idCorrVale = idCorrVale;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.numVale = numVale;
        this.totalVales = totalVales;
        this.cantidadMetrosCubicos = cantidadMetrosCubicos;
        this.importeXMetroCubico = importeXMetroCubico;
        this.importeTotalVale = importeTotalVale;
        this.fechaGeneracion = fechaGeneracion;
        this.dniUsuario = dniUsuario;
        this.nombreUsuario = nombreUsuario;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.pozoDescripcion = pozoDescripcion;
        this.idTipoMedioDespachoT = idTipoMedioDespachoT;
        this.idTipoDespachoAguaT = idTipoDespachoAguaT;
        this.fechaVencimiento = fechaVencimiento;
        this.idEstadoValeT = idEstadoValeT;
    }

    public Long getIdCorrVale() {
        return idCorrVale;
    }

    public void setIdCorrVale(Long idCorrVale) {
        this.idCorrVale = idCorrVale;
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

    public int getNumVale() {
        return numVale;
    }

    public void setNumVale(int numVale) {
        this.numVale = numVale;
    }

    public int getTotalVales() {
        return totalVales;
    }

    public void setTotalVales(int totalVales) {
        this.totalVales = totalVales;
    }

    public BigDecimal getCantidadMetrosCubicos() {
        return cantidadMetrosCubicos;
    }

    public void setCantidadMetrosCubicos(BigDecimal cantidadMetrosCubicos) {
        this.cantidadMetrosCubicos = cantidadMetrosCubicos;
    }

    public BigDecimal getImporteXMetroCubico() {
        return importeXMetroCubico;
    }

    public void setImporteXMetroCubico(BigDecimal importeXMetroCubico) {
        this.importeXMetroCubico = importeXMetroCubico;
    }

    public BigDecimal getImporteTotalVale() {
        return importeTotalVale;
    }

    public void setImporteTotalVale(BigDecimal importeTotalVale) {
        this.importeTotalVale = importeTotalVale;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getPlacaCisterna() {
        return placaCisterna;
    }

    public void setPlacaCisterna(String placaCisterna) {
        this.placaCisterna = placaCisterna;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getPozoDescripcion() {
        return pozoDescripcion;
    }

    public void setPozoDescripcion(String pozoDescripcion) {
        this.pozoDescripcion = pozoDescripcion;
    }

    public String getIdTipoMedioDespachoT() {
        return idTipoMedioDespachoT;
    }

    public void setIdTipoMedioDespachoT(String idTipoMedioDespachoT) {
        this.idTipoMedioDespachoT = idTipoMedioDespachoT;
    }

    public String getIdTipoDespachoAguaT() {
        return idTipoDespachoAguaT;
    }

    public void setIdTipoDespachoAguaT(String idTipoDespachoAguaT) {
        this.idTipoDespachoAguaT = idTipoDespachoAguaT;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getIdEstadoValeT() {
        return idEstadoValeT;
    }

    public void setIdEstadoValeT(String idEstadoValeT) {
        this.idEstadoValeT = idEstadoValeT;
    }

    public String getDespachadorDni() {
        return despachadorDni;
    }

    public void setDespachadorDni(String despachadorDni) {
        this.despachadorDni = despachadorDni;
    }

    public String getDespachadorApPaterno() {
        return despachadorApPaterno;
    }

    public void setDespachadorApPaterno(String despachadorApPaterno) {
        this.despachadorApPaterno = despachadorApPaterno;
    }

    public String getDespachadorApMaterno() {
        return despachadorApMaterno;
    }

    public void setDespachadorApMaterno(String despachadorApMaterno) {
        this.despachadorApMaterno = despachadorApMaterno;
    }

    public String getDespachadorNombres() {
        return despachadorNombres;
    }

    public void setDespachadorNombres(String despachadorNombres) {
        this.despachadorNombres = despachadorNombres;
    }

    public Date getDespachoFecha() {
        return despachoFecha;
    }

    public void setDespachoFecha(Date despachoFecha) {
        this.despachoFecha = despachoFecha;
    }

    /*public Date getDespachoHora() {
        return despachoHora;
    }

    public void setDespachoHora(Date despachoHora) {
        this.despachoHora = despachoHora;
    }*/

    public Integer getLecturaInicial() {
        return lecturaInicial;
    }

    public void setLecturaInicial(Integer lecturaInicial) {
        this.lecturaInicial = lecturaInicial;
    }

    public Integer getLecturaFinal() {
        return lecturaFinal;
    }

    public void setLecturaFinal(Integer lecturaFinal) {
        this.lecturaFinal = lecturaFinal;
    }

    public String getCodigoMedidor() {
        return codigoMedidor;
    }

    public void setCodigoMedidor(String codigoMedidor) {
        this.codigoMedidor = codigoMedidor;
    }

    public String getNombreApellidoConductor() {
        return nombreApellidoConductor;
    }

    public void setNombreApellidoConductor(String nombreApellidoConductor) {
        this.nombreApellidoConductor = nombreApellidoConductor;
    }

    public String getDniConductor() {
        return dniConductor;
    }

    public void setDniConductor(String dniConductor) {
        this.dniConductor = dniConductor;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Date getDespachoHoraInicio() {
        return despachoHoraInicio;
    }

    public void setDespachoHoraInicio(Date despachoHoraInicio) {
        this.despachoHoraInicio = despachoHoraInicio;
    }

    public Date getDespachoHoraFinal() {
        return despachoHoraFinal;
    }

    public void setDespachoHoraFinal(Date despachoHoraFinal) {
        this.despachoHoraFinal = despachoHoraFinal;
    }

    public Boolean getFlagLiquidado() {
        return flagLiquidado;
    }

    public void setFlagLiquidado(Boolean flagLiquidado) {
        this.flagLiquidado = flagLiquidado;
    }
    
    public Date getFechaRegistroDespachoSistema() {
        return fechaRegistroDespachoSistema;
    }

    public void setFechaRegistroDespachoSistema(Date fechaRegistroDespachoSistema) {
        this.fechaRegistroDespachoSistema = fechaRegistroDespachoSistema;
    }
    
    public TbValeDestino getTbValeDestino() {
        return tbValeDestino;
    }

    public void setTbValeDestino(TbValeDestino tbValeDestino) {
        this.tbValeDestino = tbValeDestino;
    }

    public TbPozo getTbPozo() {
        return tbPozo;
    }

    public void setTbPozo(TbPozo tbPozo) {
        this.tbPozo = tbPozo;
    }

    public TbCompraVales getTbCompraVales() {
        return tbCompraVales;
    }

    public void setTbCompraVales(TbCompraVales tbCompraVales) {
        this.tbCompraVales = tbCompraVales;
    }
    @XmlTransient
    public Collection<TbValeGuiaRemision> getTbValeGuiaRemisionCollection() {
        return tbValeGuiaRemisionCollection;
    }

    public void setTbValeGuiaRemisionCollection(Collection<TbValeGuiaRemision> tbValeGuiaRemisionCollection) {
        this.tbValeGuiaRemisionCollection = tbValeGuiaRemisionCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrVale != null ? idCorrVale.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbVale)) {
            return false;
        }
        TbVale other = (TbVale) object;
        if ((this.idCorrVale == null && other.idCorrVale != null) || (this.idCorrVale != null && !this.idCorrVale.equals(other.idCorrVale))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbVale[ idCorrVale=" + idCorrVale + " ]";
    }
    
}
