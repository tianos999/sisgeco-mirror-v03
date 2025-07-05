
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author test
 */
@Entity
@Table(name = "tb_factibilidad_datos_tecnicos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findAll", query = "SELECT t FROM TbFactibilidadDatosTecnicos t"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByNumFactibilidad", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.numFactibilidad = :numFactibilidad"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoPavimentoAsfaltico", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoPavimentoAsfaltico = :aguaTipoPavimentoAsfaltico"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoPavimentoConcreto", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoPavimentoConcreto = :aguaTipoPavimentoConcreto"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoPavimentoMixto", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoPavimentoMixto = :aguaTipoPavimentoMixto"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoPavimentoVeredaConcreto", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoPavimentoVeredaConcreto = :aguaTipoPavimentoVeredaConcreto"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoPavimentoSardinel", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoPavimentoSardinel = :aguaTipoPavimentoSardinel"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoTerrenoNormalLongitud", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoTerrenoNormalLongitud = :aguaTipoTerrenoNormalLongitud"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoTerrenoNormalAncho", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoTerrenoNormalAncho = :aguaTipoTerrenoNormalAncho"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoTerrenoNormalAltura", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoTerrenoNormalAltura = :aguaTipoTerrenoNormalAltura"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoTerrenoRocosoLongitud", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoTerrenoRocosoLongitud = :aguaTipoTerrenoRocosoLongitud"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoTerrenoRocosoAncho", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoTerrenoRocosoAncho = :aguaTipoTerrenoRocosoAncho"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoTerrenoRocosoAltura", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoTerrenoRocosoAltura = :aguaTipoTerrenoRocosoAltura"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoTerrenoSemirocosoLongitud", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoTerrenoSemirocosoLongitud = :aguaTipoTerrenoSemirocosoLongitud"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoTerrenoSemirocosoAncho", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoTerrenoSemirocosoAncho = :aguaTipoTerrenoSemirocosoAncho"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaTipoTerrenoSemirocosoAltura", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaTipoTerrenoSemirocosoAltura = :aguaTipoTerrenoSemirocosoAltura"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaMovimientoTierraExcavacionRefine", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaMovimientoTierraExcavacionRefine = :aguaMovimientoTierraExcavacionRefine"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaMovimientoTierraCamaRellenoCompactacion", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaMovimientoTierraCamaRellenoCompactacion = :aguaMovimientoTierraCamaRellenoCompactacion"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByAguaMovimientoTierraEliminacionDesmonte", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.aguaMovimientoTierraEliminacionDesmonte = :aguaMovimientoTierraEliminacionDesmonte"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoPavimentoAsfaltico", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoPavimentoAsfaltico = :desagueTipoPavimentoAsfaltico"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoPavimentoConcreto", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoPavimentoConcreto = :desagueTipoPavimentoConcreto"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoPavimentoMixto", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoPavimentoMixto = :desagueTipoPavimentoMixto"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoPavimentoVeredaConcreto", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoPavimentoVeredaConcreto = :desagueTipoPavimentoVeredaConcreto"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoPavimentoSardinel", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoPavimentoSardinel = :desagueTipoPavimentoSardinel"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoTerrenoNormalLongitud", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoTerrenoNormalLongitud = :desagueTipoTerrenoNormalLongitud"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoTerrenoNormalAncho", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoTerrenoNormalAncho = :desagueTipoTerrenoNormalAncho"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoTerrenoNormalAltura", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoTerrenoNormalAltura = :desagueTipoTerrenoNormalAltura"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoTerrenoRocosoLongitud", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoTerrenoRocosoLongitud = :desagueTipoTerrenoRocosoLongitud"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoTerrenoRocosoAncho", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoTerrenoRocosoAncho = :desagueTipoTerrenoRocosoAncho"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoTerrenoRocosoAltura", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoTerrenoRocosoAltura = :desagueTipoTerrenoRocosoAltura"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoTerrenoSemirocosoLongitud", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoTerrenoSemirocosoLongitud = :desagueTipoTerrenoSemirocosoLongitud"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoTerrenoSemirocosoAncho", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoTerrenoSemirocosoAncho = :desagueTipoTerrenoSemirocosoAncho"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueTipoTerrenoSemirocosoAltura", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueTipoTerrenoSemirocosoAltura = :desagueTipoTerrenoSemirocosoAltura"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueMovimientoTierraExcavacionRefine", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueMovimientoTierraExcavacionRefine = :desagueMovimientoTierraExcavacionRefine"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueMovimientoTierraCamaRellenoCompactacion", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueMovimientoTierraCamaRellenoCompactacion = :desagueMovimientoTierraCamaRellenoCompactacion"),
    @NamedQuery(name = "TbFactibilidadDatosTecnicos.findByDesagueMovimientoTierraEliminacionDesmonte", query = "SELECT t FROM TbFactibilidadDatosTecnicos t WHERE t.desagueMovimientoTierraEliminacionDesmonte = :desagueMovimientoTierraEliminacionDesmonte")})
public class TbFactibilidadDatosTecnicos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_factibilidad", nullable = false)
    private Long numFactibilidad;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "agua_tipo_pavimento_asfaltico")
    private Double aguaTipoPavimentoAsfaltico;
    @Column(name = "agua_tipo_pavimento_concreto")
    private Double aguaTipoPavimentoConcreto;
    @Column(name = "agua_tipo_pavimento_mixto")
    private Double aguaTipoPavimentoMixto;
    @Column(name = "agua_tipo_pavimento_vereda_concreto")
    private Double aguaTipoPavimentoVeredaConcreto;
    @Column(name = "agua_tipo_pavimento_sardinel")
    private Double aguaTipoPavimentoSardinel;
    @Column(name = "agua_tipo_terreno_normal_longitud")
    private Double aguaTipoTerrenoNormalLongitud;
    @Column(name = "agua_tipo_terreno_normal_ancho")
    private Double aguaTipoTerrenoNormalAncho;
    @Column(name = "agua_tipo_terreno_normal_altura")
    private Double aguaTipoTerrenoNormalAltura;
    @Column(name = "agua_tipo_terreno_rocoso_longitud")
    private Double aguaTipoTerrenoRocosoLongitud;
    @Column(name = "agua_tipo_terreno_rocoso_ancho")
    private Double aguaTipoTerrenoRocosoAncho;
    @Column(name = "agua_tipo_terreno_rocoso_altura")
    private Double aguaTipoTerrenoRocosoAltura;
    @Column(name = "agua_tipo_terreno_semirocoso_longitud")
    private Double aguaTipoTerrenoSemirocosoLongitud;
    @Column(name = "agua_tipo_terreno_semirocoso_ancho")
    private Double aguaTipoTerrenoSemirocosoAncho;
    @Column(name = "agua_tipo_terreno_semirocoso_altura")
    private Double aguaTipoTerrenoSemirocosoAltura;
    @Column(name = "agua_movimiento_tierra_excavacion_refine")
    private Double aguaMovimientoTierraExcavacionRefine;
    @Column(name = "agua_movimiento_tierra_cama_relleno_compactacion")
    private Double aguaMovimientoTierraCamaRellenoCompactacion;
    @Column(name = "agua_movimiento_tierra_eliminacion_desmonte")
    private Double aguaMovimientoTierraEliminacionDesmonte;
    @Column(name = "desague_tipo_pavimento_asfaltico")
    private Double desagueTipoPavimentoAsfaltico;
    @Column(name = "desague_tipo_pavimento_concreto")
    private Double desagueTipoPavimentoConcreto;
    @Column(name = "desague_tipo_pavimento_mixto")
    private Double desagueTipoPavimentoMixto;
    @Column(name = "desague_tipo_pavimento_vereda_concreto")
    private Double desagueTipoPavimentoVeredaConcreto;
    @Column(name = "desague_tipo_pavimento_sardinel")
    private Double desagueTipoPavimentoSardinel;
    @Column(name = "desague_tipo_terreno_normal_longitud")
    private Double desagueTipoTerrenoNormalLongitud;
    @Column(name = "desague_tipo_terreno_normal_ancho")
    private Double desagueTipoTerrenoNormalAncho;
    @Column(name = "desague_tipo_terreno_normal_altura")
    private Double desagueTipoTerrenoNormalAltura;
    @Column(name = "desague_tipo_terreno_rocoso_longitud")
    private Double desagueTipoTerrenoRocosoLongitud;
    @Column(name = "desague_tipo_terreno_rocoso_ancho")
    private Double desagueTipoTerrenoRocosoAncho;
    @Column(name = "desague_tipo_terreno_rocoso_altura")
    private Double desagueTipoTerrenoRocosoAltura;
    @Column(name = "desague_tipo_terreno_semirocoso_longitud")
    private Double desagueTipoTerrenoSemirocosoLongitud;
    @Column(name = "desague_tipo_terreno_semirocoso_ancho")
    private Double desagueTipoTerrenoSemirocosoAncho;
    @Column(name = "desague_tipo_terreno_semirocoso_altura")
    private Double desagueTipoTerrenoSemirocosoAltura;
    @Column(name = "desague_movimiento_tierra_excavacion_refine")
    private Double desagueMovimientoTierraExcavacionRefine;
    @Column(name = "desague_movimiento_tierra_cama_relleno_compactacion")
    private Double desagueMovimientoTierraCamaRellenoCompactacion;
    @Column(name = "desague_movimiento_tierra_eliminacion_desmonte")
    private Double desagueMovimientoTierraEliminacionDesmonte;
    @Column(name = "agua_tipo_pavimento_bloquetas")
    private Double aguaTipoPavimentoBloquetas;
    @Column(name = "desague_tipo_pavimento_bloquetas")
    private Double desagueTipoPavimentoBloquetas;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad", nullable = false)
    @OneToOne(optional = false)
    private TbFactibilidad tbFactibilidad;

    public TbFactibilidadDatosTecnicos() {
    }

    public TbFactibilidadDatosTecnicos(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public Long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public Double getAguaTipoPavimentoAsfaltico() {
        return aguaTipoPavimentoAsfaltico;
    }

    public void setAguaTipoPavimentoAsfaltico(Double aguaTipoPavimentoAsfaltico) {
        this.aguaTipoPavimentoAsfaltico = aguaTipoPavimentoAsfaltico;
    }

    public Double getAguaTipoPavimentoConcreto() {
        return aguaTipoPavimentoConcreto;
    }

    public void setAguaTipoPavimentoConcreto(Double aguaTipoPavimentoConcreto) {
        this.aguaTipoPavimentoConcreto = aguaTipoPavimentoConcreto;
    }

    public Double getAguaTipoPavimentoMixto() {
        return aguaTipoPavimentoMixto;
    }

    public void setAguaTipoPavimentoMixto(Double aguaTipoPavimentoMixto) {
        this.aguaTipoPavimentoMixto = aguaTipoPavimentoMixto;
    }

    public Double getAguaTipoPavimentoVeredaConcreto() {
        return aguaTipoPavimentoVeredaConcreto;
    }

    public void setAguaTipoPavimentoVeredaConcreto(Double aguaTipoPavimentoVeredaConcreto) {
        this.aguaTipoPavimentoVeredaConcreto = aguaTipoPavimentoVeredaConcreto;
    }

    public Double getAguaTipoPavimentoSardinel() {
        return aguaTipoPavimentoSardinel;
    }

    public void setAguaTipoPavimentoSardinel(Double aguaTipoPavimentoSardinel) {
        this.aguaTipoPavimentoSardinel = aguaTipoPavimentoSardinel;
    }

    public Double getAguaTipoTerrenoNormalLongitud() {
        return aguaTipoTerrenoNormalLongitud;
    }

    public void setAguaTipoTerrenoNormalLongitud(Double aguaTipoTerrenoNormalLongitud) {
        this.aguaTipoTerrenoNormalLongitud = aguaTipoTerrenoNormalLongitud;
    }

    public Double getAguaTipoTerrenoNormalAncho() {
        return aguaTipoTerrenoNormalAncho;
    }

    public void setAguaTipoTerrenoNormalAncho(Double aguaTipoTerrenoNormalAncho) {
        this.aguaTipoTerrenoNormalAncho = aguaTipoTerrenoNormalAncho;
    }

    public Double getAguaTipoTerrenoNormalAltura() {
        return aguaTipoTerrenoNormalAltura;
    }

    public void setAguaTipoTerrenoNormalAltura(Double aguaTipoTerrenoNormalAltura) {
        this.aguaTipoTerrenoNormalAltura = aguaTipoTerrenoNormalAltura;
    }

    public Double getAguaTipoTerrenoRocosoLongitud() {
        return aguaTipoTerrenoRocosoLongitud;
    }

    public void setAguaTipoTerrenoRocosoLongitud(Double aguaTipoTerrenoRocosoLongitud) {
        this.aguaTipoTerrenoRocosoLongitud = aguaTipoTerrenoRocosoLongitud;
    }

    public Double getAguaTipoTerrenoRocosoAncho() {
        return aguaTipoTerrenoRocosoAncho;
    }

    public void setAguaTipoTerrenoRocosoAncho(Double aguaTipoTerrenoRocosoAncho) {
        this.aguaTipoTerrenoRocosoAncho = aguaTipoTerrenoRocosoAncho;
    }

    public Double getAguaTipoTerrenoRocosoAltura() {
        return aguaTipoTerrenoRocosoAltura;
    }

    public void setAguaTipoTerrenoRocosoAltura(Double aguaTipoTerrenoRocosoAltura) {
        this.aguaTipoTerrenoRocosoAltura = aguaTipoTerrenoRocosoAltura;
    }

    public Double getAguaTipoTerrenoSemirocosoLongitud() {
        return aguaTipoTerrenoSemirocosoLongitud;
    }

    public void setAguaTipoTerrenoSemirocosoLongitud(Double aguaTipoTerrenoSemirocosoLongitud) {
        this.aguaTipoTerrenoSemirocosoLongitud = aguaTipoTerrenoSemirocosoLongitud;
    }

    public Double getAguaTipoTerrenoSemirocosoAncho() {
        return aguaTipoTerrenoSemirocosoAncho;
    }

    public void setAguaTipoTerrenoSemirocosoAncho(Double aguaTipoTerrenoSemirocosoAncho) {
        this.aguaTipoTerrenoSemirocosoAncho = aguaTipoTerrenoSemirocosoAncho;
    }

    public Double getAguaTipoTerrenoSemirocosoAltura() {
        return aguaTipoTerrenoSemirocosoAltura;
    }

    public void setAguaTipoTerrenoSemirocosoAltura(Double aguaTipoTerrenoSemirocosoAltura) {
        this.aguaTipoTerrenoSemirocosoAltura = aguaTipoTerrenoSemirocosoAltura;
    }

    public Double getAguaMovimientoTierraExcavacionRefine() {
        return aguaMovimientoTierraExcavacionRefine;
    }

    public void setAguaMovimientoTierraExcavacionRefine(Double aguaMovimientoTierraExcavacionRefine) {
        this.aguaMovimientoTierraExcavacionRefine = aguaMovimientoTierraExcavacionRefine;
    }

    public Double getAguaMovimientoTierraCamaRellenoCompactacion() {
        return aguaMovimientoTierraCamaRellenoCompactacion;
    }

    public void setAguaMovimientoTierraCamaRellenoCompactacion(Double aguaMovimientoTierraCamaRellenoCompactacion) {
        this.aguaMovimientoTierraCamaRellenoCompactacion = aguaMovimientoTierraCamaRellenoCompactacion;
    }

    public Double getAguaMovimientoTierraEliminacionDesmonte() {
        return aguaMovimientoTierraEliminacionDesmonte;
    }

    public void setAguaMovimientoTierraEliminacionDesmonte(Double aguaMovimientoTierraEliminacionDesmonte) {
        this.aguaMovimientoTierraEliminacionDesmonte = aguaMovimientoTierraEliminacionDesmonte;
    }

    public Double getDesagueTipoPavimentoAsfaltico() {
        return desagueTipoPavimentoAsfaltico;
    }

    public void setDesagueTipoPavimentoAsfaltico(Double desagueTipoPavimentoAsfaltico) {
        this.desagueTipoPavimentoAsfaltico = desagueTipoPavimentoAsfaltico;
    }

    public Double getDesagueTipoPavimentoConcreto() {
        return desagueTipoPavimentoConcreto;
    }

    public void setDesagueTipoPavimentoConcreto(Double desagueTipoPavimentoConcreto) {
        this.desagueTipoPavimentoConcreto = desagueTipoPavimentoConcreto;
    }

    public Double getDesagueTipoPavimentoMixto() {
        return desagueTipoPavimentoMixto;
    }

    public void setDesagueTipoPavimentoMixto(Double desagueTipoPavimentoMixto) {
        this.desagueTipoPavimentoMixto = desagueTipoPavimentoMixto;
    }

    public Double getDesagueTipoPavimentoVeredaConcreto() {
        return desagueTipoPavimentoVeredaConcreto;
    }

    public void setDesagueTipoPavimentoVeredaConcreto(Double desagueTipoPavimentoVeredaConcreto) {
        this.desagueTipoPavimentoVeredaConcreto = desagueTipoPavimentoVeredaConcreto;
    }

    public Double getDesagueTipoPavimentoSardinel() {
        return desagueTipoPavimentoSardinel;
    }

    public void setDesagueTipoPavimentoSardinel(Double desagueTipoPavimentoSardinel) {
        this.desagueTipoPavimentoSardinel = desagueTipoPavimentoSardinel;
    }

    public Double getDesagueTipoTerrenoNormalLongitud() {
        return desagueTipoTerrenoNormalLongitud;
    }

    public void setDesagueTipoTerrenoNormalLongitud(Double desagueTipoTerrenoNormalLongitud) {
        this.desagueTipoTerrenoNormalLongitud = desagueTipoTerrenoNormalLongitud;
    }

    public Double getDesagueTipoTerrenoNormalAncho() {
        return desagueTipoTerrenoNormalAncho;
    }

    public void setDesagueTipoTerrenoNormalAncho(Double desagueTipoTerrenoNormalAncho) {
        this.desagueTipoTerrenoNormalAncho = desagueTipoTerrenoNormalAncho;
    }

    public Double getDesagueTipoTerrenoNormalAltura() {
        return desagueTipoTerrenoNormalAltura;
    }

    public void setDesagueTipoTerrenoNormalAltura(Double desagueTipoTerrenoNormalAltura) {
        this.desagueTipoTerrenoNormalAltura = desagueTipoTerrenoNormalAltura;
    }

    public Double getDesagueTipoTerrenoRocosoLongitud() {
        return desagueTipoTerrenoRocosoLongitud;
    }

    public void setDesagueTipoTerrenoRocosoLongitud(Double desagueTipoTerrenoRocosoLongitud) {
        this.desagueTipoTerrenoRocosoLongitud = desagueTipoTerrenoRocosoLongitud;
    }

    public Double getDesagueTipoTerrenoRocosoAncho() {
        return desagueTipoTerrenoRocosoAncho;
    }

    public void setDesagueTipoTerrenoRocosoAncho(Double desagueTipoTerrenoRocosoAncho) {
        this.desagueTipoTerrenoRocosoAncho = desagueTipoTerrenoRocosoAncho;
    }

    public Double getDesagueTipoTerrenoRocosoAltura() {
        return desagueTipoTerrenoRocosoAltura;
    }

    public void setDesagueTipoTerrenoRocosoAltura(Double desagueTipoTerrenoRocosoAltura) {
        this.desagueTipoTerrenoRocosoAltura = desagueTipoTerrenoRocosoAltura;
    }

    public Double getDesagueTipoTerrenoSemirocosoLongitud() {
        return desagueTipoTerrenoSemirocosoLongitud;
    }

    public void setDesagueTipoTerrenoSemirocosoLongitud(Double desagueTipoTerrenoSemirocosoLongitud) {
        this.desagueTipoTerrenoSemirocosoLongitud = desagueTipoTerrenoSemirocosoLongitud;
    }

    public Double getDesagueTipoTerrenoSemirocosoAncho() {
        return desagueTipoTerrenoSemirocosoAncho;
    }

    public void setDesagueTipoTerrenoSemirocosoAncho(Double desagueTipoTerrenoSemirocosoAncho) {
        this.desagueTipoTerrenoSemirocosoAncho = desagueTipoTerrenoSemirocosoAncho;
    }

    public Double getDesagueTipoTerrenoSemirocosoAltura() {
        return desagueTipoTerrenoSemirocosoAltura;
    }

    public void setDesagueTipoTerrenoSemirocosoAltura(Double desagueTipoTerrenoSemirocosoAltura) {
        this.desagueTipoTerrenoSemirocosoAltura = desagueTipoTerrenoSemirocosoAltura;
    }

    public Double getDesagueMovimientoTierraExcavacionRefine() {
        return desagueMovimientoTierraExcavacionRefine;
    }

    public void setDesagueMovimientoTierraExcavacionRefine(Double desagueMovimientoTierraExcavacionRefine) {
        this.desagueMovimientoTierraExcavacionRefine = desagueMovimientoTierraExcavacionRefine;
    }

    public Double getDesagueMovimientoTierraCamaRellenoCompactacion() {
        return desagueMovimientoTierraCamaRellenoCompactacion;
    }

    public void setDesagueMovimientoTierraCamaRellenoCompactacion(Double desagueMovimientoTierraCamaRellenoCompactacion) {
        this.desagueMovimientoTierraCamaRellenoCompactacion = desagueMovimientoTierraCamaRellenoCompactacion;
    }

    public Double getDesagueMovimientoTierraEliminacionDesmonte() {
        return desagueMovimientoTierraEliminacionDesmonte;
    }

    public void setDesagueMovimientoTierraEliminacionDesmonte(Double desagueMovimientoTierraEliminacionDesmonte) {
        this.desagueMovimientoTierraEliminacionDesmonte = desagueMovimientoTierraEliminacionDesmonte;
    }

    public Double getAguaTipoPavimentoBloquetas() {
        return aguaTipoPavimentoBloquetas;
    }

    public void setAguaTipoPavimentoBloquetas(Double aguaTipoPavimentoBloquetas) {
        this.aguaTipoPavimentoBloquetas = aguaTipoPavimentoBloquetas;
    }

    public Double getDesagueTipoPavimentoBloquetas() {
        return desagueTipoPavimentoBloquetas;
    }

    public void setDesagueTipoPavimentoBloquetas(Double desagueTipoPavimentoBloquetas) {
        this.desagueTipoPavimentoBloquetas = desagueTipoPavimentoBloquetas;
    }
    
    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numFactibilidad != null ? numFactibilidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFactibilidadDatosTecnicos)) {
            return false;
        }
        TbFactibilidadDatosTecnicos other = (TbFactibilidadDatosTecnicos) object;
        if ((this.numFactibilidad == null && other.numFactibilidad != null) || (this.numFactibilidad != null && !this.numFactibilidad.equals(other.numFactibilidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "etidades.TbFactibilidadDatosTecnicos[ numFactibilidad=" + numFactibilidad + " ]";
    }
    
}
