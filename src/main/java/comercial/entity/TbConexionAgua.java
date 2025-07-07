/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_conexion_agua")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConexionAgua.findAll", query = "SELECT t FROM TbConexionAgua t"),
    @NamedQuery(name = "TbConexionAgua.findByNumInscripcion", query = "SELECT t FROM TbConexionAgua t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbConexionAgua.findByFechaConagua", query = "SELECT t FROM TbConexionAgua t WHERE t.fechaConagua = :fechaConagua"),
    @NamedQuery(name = "TbConexionAgua.findByIdSituacionConaguaT", query = "SELECT t FROM TbConexionAgua t WHERE t.idSituacionConaguaT = :idSituacionConaguaT"),
    @NamedQuery(name = "TbConexionAgua.findByIdCaracteristicaAguaT", query = "SELECT t FROM TbConexionAgua t WHERE t.idCaracteristicaAguaT = :idCaracteristicaAguaT"),
    @NamedQuery(name = "TbConexionAgua.findByIdMaterialConaguaT", query = "SELECT t FROM TbConexionAgua t WHERE t.idMaterialConaguaT = :idMaterialConaguaT"),
    @NamedQuery(name = "TbConexionAgua.findByIdDiametroRedAguaT", query = "SELECT t FROM TbConexionAgua t WHERE t.idDiametroRedAguaT = :idDiametroRedAguaT"),
    @NamedQuery(name = "TbConexionAgua.findByLongitudConagua", query = "SELECT t FROM TbConexionAgua t WHERE t.longitudConagua = :longitudConagua"),
    @NamedQuery(name = "TbConexionAgua.findByIdMaterialCajaAguaT", query = "SELECT t FROM TbConexionAgua t WHERE t.idMaterialCajaAguaT = :idMaterialCajaAguaT"),
    @NamedQuery(name = "TbConexionAgua.findByIdUbicacionCajaAguaT", query = "SELECT t FROM TbConexionAgua t WHERE t.idUbicacionCajaAguaT = :idUbicacionCajaAguaT"),
    @NamedQuery(name = "TbConexionAgua.findByIdDiametroConaguaT", query = "SELECT t FROM TbConexionAgua t WHERE t.idDiametroConaguaT = :idDiametroConaguaT"),
    @NamedQuery(name = "TbConexionAgua.findByIdTipoAbastecimientoAguaT", query = "SELECT t FROM TbConexionAgua t WHERE t.idTipoAbastecimientoAguaT = :idTipoAbastecimientoAguaT"),
    @NamedQuery(name = "TbConexionAgua.findByIdEntidadEjecutoraT", query = "SELECT t FROM TbConexionAgua t WHERE t.idEntidadEjecutoraT = :idEntidadEjecutoraT"),
    @NamedQuery(name = "TbConexionAgua.findByIdMaterialMarcoTapaT", query = "SELECT t FROM TbConexionAgua t WHERE t.idMaterialMarcoTapaT = :idMaterialMarcoTapaT"),
    @NamedQuery(name = "TbConexionAgua.findByIdOrigenConexionFisicaT", query = "SELECT t FROM TbConexionAgua t WHERE t.idOrigenConexionFisicaT = :idOrigenConexionFisicaT")})
public class TbConexionAgua implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "fecha_conagua")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaConagua;
    @Basic(optional = false)
    @Column(name = "id_situacion_conagua_t")
    private String idSituacionConaguaT;
    @Column(name = "id_caracteristica_agua_t")
    private String idCaracteristicaAguaT;    
    @Basic(optional = false)
    @Column(name = "id_material_conagua_t")
    private String idMaterialConaguaT;
    @Basic(optional = false)
    @Column(name = "id_diametro_red_agua_t")
    private String idDiametroRedAguaT;
    @Basic(optional = false)
    @Column(name = "longitud_conagua")
    private String longitudConagua;
    @Column(name = "id_material_caja_agua_t")
    private String idMaterialCajaAguaT;
    @Basic(optional = false)
    @Column(name = "id_ubicacion_caja_agua_t")
    private String idUbicacionCajaAguaT;
    @Basic(optional = false)
    @Column(name = "id_diametro_conagua_t")
    private String idDiametroConaguaT;
    @Basic(optional = false)
    @Column(name = "id_tipo_abastecimiento_agua_t")
    private String idTipoAbastecimientoAguaT;
    @Column(name = "id_entidad_ejecutora_t")
    private String idEntidadEjecutoraT;
    @Column(name = "id_material_marco_tapa_t")
    private String idMaterialMarcoTapaT;
    @Basic(optional = false)
    @Column(name = "id_origen_conexion_fisica_t")
    private String idOrigenConexionFisicaT;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "distancia_caja_izquierda_derecha")
    private BigDecimal distanciaCajaIzquierdaDerecha;
    @Column(name = "distancia_caja_dentro_fuera")
    private BigDecimal distanciaCajaDentroFuera;
    @Column(name = "distancia_caja_al_predio")
    private BigDecimal distanciaCajaAlPredio;
    @Column(name = "id_marco_tapa_t")
    private String idMarcoTapaT;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion", insertable = false, updatable = false)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    private TbSuministro tbSuministro;
    @JoinColumns({
        @JoinColumn(name = "num_sector_agua", referencedColumnName = "num_sector_agua"),
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia"),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito")})
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbSectorAgua tbSectorAgua;
    @Column(name = "id_estado_caja_agua_t")
    private String idEstadoCajaAguaT;
    @Column(name = "id_estado_marco_tapa_t")
    private String idEstadoMarcoTapaT;
    @Column(name = "flag_independizacion")
    private Boolean flagIndependizacion;
    @Column(name = "num_papeleta_inscripcion")
    private String numPapeletaInscripcion;
    @Column(name = "id_situacion_caja_agua_t")
    private String idSituacionCajaAguaT;
    public TbConexionAgua() {
    }

    public TbConexionAgua(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TbConexionAgua(Long numInscripcion, Date fechaConagua, String idSituacionConaguaT, String idMaterialConaguaT, String idDiametroRedAguaT, String longitudConagua, String idMaterialCajaAguaT, String idUbicacionCajaAguaT, String idDiametroConaguaT, String idTipoAbastecimientoAguaT, String idMaterialMarcoTapaT, String idOrigenConexionFisicaT) {
        this.numInscripcion = numInscripcion;
        this.fechaConagua = fechaConagua;
        this.idSituacionConaguaT = idSituacionConaguaT;
        this.idMaterialConaguaT = idMaterialConaguaT;
        this.idDiametroRedAguaT = idDiametroRedAguaT;
        this.longitudConagua = longitudConagua;
        this.idMaterialCajaAguaT = idMaterialCajaAguaT;
        this.idUbicacionCajaAguaT = idUbicacionCajaAguaT;
        this.idDiametroConaguaT = idDiametroConaguaT;
        this.idTipoAbastecimientoAguaT = idTipoAbastecimientoAguaT;
        this.idMaterialMarcoTapaT = idMaterialMarcoTapaT;
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Date getFechaConagua() {
        return fechaConagua;
    }

    public void setFechaConagua(Date fechaConagua) {
        this.fechaConagua = fechaConagua;
    }

    public String getIdSituacionConaguaT() {
        return idSituacionConaguaT;
    }

    public void setIdSituacionConaguaT(String idSituacionConaguaT) {
        this.idSituacionConaguaT = idSituacionConaguaT;
    }

    public String getIdCaracteristicaAguaT() {
        return idCaracteristicaAguaT;
    }

    public void setIdCaracteristicaAguaT(String idCaracteristicaAguaT) {
        this.idCaracteristicaAguaT = idCaracteristicaAguaT;
    }

    public String getIdMaterialConaguaT() {
        return idMaterialConaguaT;
    }

    public void setIdMaterialConaguaT(String idMaterialConaguaT) {
        this.idMaterialConaguaT = idMaterialConaguaT;
    }

    public String getIdDiametroRedAguaT() {
        return idDiametroRedAguaT;
    }

    public void setIdDiametroRedAguaT(String idDiametroRedAguaT) {
        this.idDiametroRedAguaT = idDiametroRedAguaT;
    }

    public String getLongitudConagua() {
        return longitudConagua;
    }

    public void setLongitudConagua(String longitudConagua) {
        this.longitudConagua = longitudConagua;
    }

    public String getIdMaterialCajaAguaT() {
        return idMaterialCajaAguaT;
    }

    public void setIdMaterialCajaAguaT(String idMaterialCajaAguaT) {
        this.idMaterialCajaAguaT = idMaterialCajaAguaT;
    }

    public String getIdUbicacionCajaAguaT() {
        return idUbicacionCajaAguaT;
    }

    public void setIdUbicacionCajaAguaT(String idUbicacionCajaAguaT) {
        this.idUbicacionCajaAguaT = idUbicacionCajaAguaT;
    }

    public String getIdDiametroConaguaT() {
        return idDiametroConaguaT;
    }

    public void setIdDiametroConaguaT(String idDiametroConaguaT) {
        this.idDiametroConaguaT = idDiametroConaguaT;
    }

    public String getIdTipoAbastecimientoAguaT() {
        return idTipoAbastecimientoAguaT;
    }

    public void setIdTipoAbastecimientoAguaT(String idTipoAbastecimientoAguaT) {
        this.idTipoAbastecimientoAguaT = idTipoAbastecimientoAguaT;
    }

    public String getIdEntidadEjecutoraT() {
        return idEntidadEjecutoraT;
    }

    public void setIdEntidadEjecutoraT(String idEntidadEjecutoraT) {
        this.idEntidadEjecutoraT = idEntidadEjecutoraT;
    }

    public String getIdMaterialMarcoTapaT() {
        return idMaterialMarcoTapaT;
    }

    public void setIdMaterialMarcoTapaT(String idMaterialMarcoTapaT) {
        this.idMaterialMarcoTapaT = idMaterialMarcoTapaT;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public BigDecimal getDistanciaCajaIzquierdaDerecha() {
        return distanciaCajaIzquierdaDerecha;
    }

    public void setDistanciaCajaIzquierdaDerecha(BigDecimal distanciaCajaIzquierdaDerecha) {
        this.distanciaCajaIzquierdaDerecha = distanciaCajaIzquierdaDerecha;
    }

    public BigDecimal getDistanciaCajaDentroFuera() {
        return distanciaCajaDentroFuera;
    }

    public void setDistanciaCajaDentroFuera(BigDecimal distanciaCajaDentroFuera) {
        this.distanciaCajaDentroFuera = distanciaCajaDentroFuera;
    }

    public BigDecimal getDistanciaCajaAlPredio() {
        return distanciaCajaAlPredio;
    }

    public void setDistanciaCajaAlPredio(BigDecimal distanciaCajaAlPredio) {
        this.distanciaCajaAlPredio = distanciaCajaAlPredio;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbSectorAgua getTbSectorAgua() {
        return tbSectorAgua;
    }

    public void setTbSectorAgua(TbSectorAgua tbSectorAgua) {
        this.tbSectorAgua = tbSectorAgua;
    }

    public String getIdOrigenConexionFisicaT() {
        return idOrigenConexionFisicaT;
    }

    public void setIdOrigenConexionFisicaT(String idOrigenConexionFisicaT) {
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
    }

    public String getIdMarcoTapaT() {
        return idMarcoTapaT;
    }

    public void setIdMarcoTapaT(String idMarcoTapaT) {
        this.idMarcoTapaT = idMarcoTapaT;
    }

    public String getIdEstadoCajaAguaT() {
        return idEstadoCajaAguaT;
    }

    public void setIdEstadoCajaAguaT(String idEstadoCajaAguaT) {
        this.idEstadoCajaAguaT = idEstadoCajaAguaT;
    }

    public String getIdEstadoMarcoTapaT() {
        return idEstadoMarcoTapaT;
    }

    public void setIdEstadoMarcoTapaT(String idEstadoMarcoTapaT) {
        this.idEstadoMarcoTapaT = idEstadoMarcoTapaT;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numInscripcion != null ? numInscripcion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConexionAgua)) {
            return false;
        }
        TbConexionAgua other = (TbConexionAgua) object;
        if ((this.numInscripcion == null && other.numInscripcion != null) || (this.numInscripcion != null && !this.numInscripcion.equals(other.numInscripcion))) {
            return false;
        }
        return true;
    }

    public Boolean getFlagIndependizacion() {
        return flagIndependizacion;
    }

    public void setFlagIndependizacion(Boolean flagIndependizacion) {
        this.flagIndependizacion = flagIndependizacion;
    }

    public String getNumPapeletaInscripcion() {
        return numPapeletaInscripcion;
    }

    public void setNumPapeletaInscripcion(String numPapeletaInscripcion) {
        this.numPapeletaInscripcion = numPapeletaInscripcion;
    }
    
    public String getIdSituacionCajaAguaT() {
        return idSituacionCajaAguaT;
    }

    public void setIdSituacionCajaAguaT(String idSituacionCajaAguaT) {
        this.idSituacionCajaAguaT = idSituacionCajaAguaT;
    }
    
    @Override
    public String toString() {
        return "comercial.entity.TbConexionAgua[ numInscripcion=" + numInscripcion + " ]";
    }
}
