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
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_consumo_atipico_inspeccion_interna")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findAll", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByIdCorrConsumoAtipicoInspeccionInterna", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.idCorrConsumoAtipicoInspeccionInterna = :idCorrConsumoAtipicoInspeccionInterna"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByIdTipoInspeccionConsumoAtipicoT", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.idTipoInspeccionConsumoAtipicoT = :idTipoInspeccionConsumoAtipicoT"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByFecha", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByHoraInicio", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.horaInicio = :horaInicio"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByHoraFin", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.horaFin = :horaFin"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByNumActa", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.numActa = :numActa"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByBuenoInodoro", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.buenoInodoro = :buenoInodoro"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByBuenoLavatorio", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.buenoLavatorio = :buenoLavatorio"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByBuenoDucha", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.buenoDucha = :buenoDucha"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByBuenoUrinario", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.buenoUrinario = :buenoUrinario"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByBuenoBidet", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.buenoBidet = :buenoBidet"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByBuenoGrifo", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.buenoGrifo = :buenoGrifo"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByBuenoCisterna", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.buenoCisterna = :buenoCisterna"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByBuenoTanque", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.buenoTanque = :buenoTanque"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByBuenoPiscina", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.buenoPiscina = :buenoPiscina"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByConFugaInodoro", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.conFugaInodoro = :conFugaInodoro"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByConFugaLavatorio", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.conFugaLavatorio = :conFugaLavatorio"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByConFugaDucha", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.conFugaDucha = :conFugaDucha"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByConFugaUrinario", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.conFugaUrinario = :conFugaUrinario"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByConFugaBidet", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.conFugaBidet = :conFugaBidet"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByConFugaGrifo", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.conFugaGrifo = :conFugaGrifo"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByConFugaCisterna", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.conFugaCisterna = :conFugaCisterna"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByConFugaTanque", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.conFugaTanque = :conFugaTanque"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByConFugaPiscina", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.conFugaPiscina = :conFugaPiscina"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByReparadoInodoro", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.reparadoInodoro = :reparadoInodoro"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByReparadoLavatorio", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.reparadoLavatorio = :reparadoLavatorio"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByReparadoDucha", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.reparadoDucha = :reparadoDucha"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByReparadoUrinario", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.reparadoUrinario = :reparadoUrinario"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByReparadoBidet", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.reparadoBidet = :reparadoBidet"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByReparadoGrifo", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.reparadoGrifo = :reparadoGrifo"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByReparadoCisterna", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.reparadoCisterna = :reparadoCisterna"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByReparadoTanque", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.reparadoTanque = :reparadoTanque"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByReparadoPiscina", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.reparadoPiscina = :reparadoPiscina"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByClausuradoInodoro", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.clausuradoInodoro = :clausuradoInodoro"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByClausuradoLavatorio", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.clausuradoLavatorio = :clausuradoLavatorio"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByClausuradoDucha", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.clausuradoDucha = :clausuradoDucha"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByClausuradoUrinario", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.clausuradoUrinario = :clausuradoUrinario"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByClausuradoBidet", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.clausuradoBidet = :clausuradoBidet"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByClausuradoGrifo", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.clausuradoGrifo = :clausuradoGrifo"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByClausuradoCisterna", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.clausuradoCisterna = :clausuradoCisterna"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByClausuradoTanque", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.clausuradoTanque = :clausuradoTanque"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByClausuradoPiscina", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.clausuradoPiscina = :clausuradoPiscina"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByFlagFugasVisibles", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.flagFugasVisibles = :flagFugasVisibles"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByFlagFugasNoVisibles", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.flagFugasNoVisibles = :flagFugasNoVisibles"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByFlagFugasReparadas", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.flagFugasReparadas = :flagFugasReparadas"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByFlagInspeccionRealizada", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.flagInspeccionRealizada = :flagInspeccionRealizada"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionInterna.findByObservaciones", query = "SELECT t FROM TbConsumoAtipicoInspeccionInterna t WHERE t.observaciones = :observaciones")})
public class TbConsumoAtipicoInspeccionInterna implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_consumo_atipico_inspeccion_interna")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConsumoAtipicoInspeccionInterna")
    @SequenceGenerator(name = "myGeneradorTbConsumoAtipicoInspeccionInterna", sequenceName = "tb_consumo_atipico_inspeccion_id_corr_consumo_atipico_inspe_seq", allocationSize = 1)
    private Long idCorrConsumoAtipicoInspeccionInterna;
    @Column(name = "id_tipo_inspeccion_consumo_atipico_t")
    private String idTipoInspeccionConsumoAtipicoT;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "hora_inicio")
    @Temporal(TemporalType.TIME)
    private Date horaInicio;
    @Column(name = "hora_fin")
    @Temporal(TemporalType.TIME)
    private Date horaFin;
    @Column(name = "num_acta")
    private Integer numActa;
    @Column(name = "bueno_inodoro")
    private Integer buenoInodoro;
    @Column(name = "bueno_lavatorio")
    private Integer buenoLavatorio;
    @Column(name = "bueno_ducha")
    private Integer buenoDucha;
    @Column(name = "bueno_urinario")
    private Integer buenoUrinario;
    @Column(name = "bueno_bidet")
    private Integer buenoBidet;
    @Column(name = "bueno_grifo")
    private Integer buenoGrifo;
    @Column(name = "bueno_cisterna")
    private Integer buenoCisterna;
    @Column(name = "bueno_tanque")
    private Integer buenoTanque;
    @Column(name = "bueno_piscina")
    private Integer buenoPiscina;
    @Column(name = "con_fuga_inodoro")
    private Integer conFugaInodoro;
    @Column(name = "con_fuga_lavatorio")
    private Integer conFugaLavatorio;
    @Column(name = "con_fuga_ducha")
    private Integer conFugaDucha;
    @Column(name = "con_fuga_urinario")
    private Integer conFugaUrinario;
    @Column(name = "con_fuga_bidet")
    private Integer conFugaBidet;
    @Column(name = "con_fuga_grifo")
    private Integer conFugaGrifo;
    @Column(name = "con_fuga_cisterna")
    private Integer conFugaCisterna;
    @Column(name = "con_fuga_tanque")
    private Integer conFugaTanque;
    @Column(name = "con_fuga_piscina")
    private Integer conFugaPiscina;
    @Column(name = "reparado_inodoro")
    private Integer reparadoInodoro;
    @Column(name = "reparado_lavatorio")
    private Integer reparadoLavatorio;
    @Column(name = "reparado_ducha")
    private Integer reparadoDucha;
    @Column(name = "reparado_urinario")
    private Integer reparadoUrinario;
    @Column(name = "reparado_bidet")
    private Integer reparadoBidet;
    @Column(name = "reparado_grifo")
    private Integer reparadoGrifo;
    @Column(name = "reparado_cisterna")
    private Integer reparadoCisterna;
    @Column(name = "reparado_tanque")
    private Integer reparadoTanque;
    @Column(name = "reparado_piscina")
    private Integer reparadoPiscina;
    @Column(name = "clausurado_inodoro")
    private Integer clausuradoInodoro;
    @Column(name = "clausurado_lavatorio")
    private Integer clausuradoLavatorio;
    @Column(name = "clausurado_ducha")
    private Integer clausuradoDucha;
    @Column(name = "clausurado_urinario")
    private Integer clausuradoUrinario;
    @Column(name = "clausurado_bidet")
    private Integer clausuradoBidet;
    @Column(name = "clausurado_grifo")
    private Integer clausuradoGrifo;
    @Column(name = "clausurado_cisterna")
    private Integer clausuradoCisterna;
    @Column(name = "clausurado_tanque")
    private Integer clausuradoTanque;
    @Column(name = "clausurado_piscina")
    private Integer clausuradoPiscina;
    @Column(name = "flag_fugas_visibles")
    private Boolean flagFugasVisibles;
    @Column(name = "flag_fugas_no_visibles")
    private Boolean flagFugasNoVisibles;
    @Column(name = "flag_fugas_reparadas")
    private Boolean flagFugasReparadas;
    @Column(name = "flag_inspeccion_realizada")
    private Boolean flagInspeccionRealizada;
    @Column(name = "flag_causa_titular")
    private Boolean flagCausaTitular;
    @Column(name = "flag_causa_eps")
    private Boolean flagCausaEps;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;

    public TbConsumoAtipicoInspeccionInterna() {
    }

    public TbConsumoAtipicoInspeccionInterna(Long idCorrConsumoAtipicoInspeccionInterna) {
        this.idCorrConsumoAtipicoInspeccionInterna = idCorrConsumoAtipicoInspeccionInterna;
    }

    public Long getIdCorrConsumoAtipicoInspeccionInterna() {
        return idCorrConsumoAtipicoInspeccionInterna;
    }

    public void setIdCorrConsumoAtipicoInspeccionInterna(Long idCorrConsumoAtipicoInspeccionInterna) {
        this.idCorrConsumoAtipicoInspeccionInterna = idCorrConsumoAtipicoInspeccionInterna;
    }

    public String getIdTipoInspeccionConsumoAtipicoT() {
        return idTipoInspeccionConsumoAtipicoT;
    }

    public void setIdTipoInspeccionConsumoAtipicoT(String idTipoInspeccionConsumoAtipicoT) {
        this.idTipoInspeccionConsumoAtipicoT = idTipoInspeccionConsumoAtipicoT;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Date horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Date getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Date horaFin) {
        this.horaFin = horaFin;
    }

    public Integer getNumActa() {
        return numActa;
    }

    public void setNumActa(Integer numActa) {
        this.numActa = numActa;
    }

    public Integer getBuenoInodoro() {
        return buenoInodoro;
    }

    public void setBuenoInodoro(Integer buenoInodoro) {
        this.buenoInodoro = buenoInodoro;
    }

    public Integer getBuenoLavatorio() {
        return buenoLavatorio;
    }

    public void setBuenoLavatorio(Integer buenoLavatorio) {
        this.buenoLavatorio = buenoLavatorio;
    }

    public Integer getBuenoDucha() {
        return buenoDucha;
    }

    public void setBuenoDucha(Integer buenoDucha) {
        this.buenoDucha = buenoDucha;
    }

    public Integer getBuenoUrinario() {
        return buenoUrinario;
    }

    public void setBuenoUrinario(Integer buenoUrinario) {
        this.buenoUrinario = buenoUrinario;
    }

    public Integer getBuenoBidet() {
        return buenoBidet;
    }

    public void setBuenoBidet(Integer buenoBidet) {
        this.buenoBidet = buenoBidet;
    }

    public Integer getBuenoGrifo() {
        return buenoGrifo;
    }

    public void setBuenoGrifo(Integer buenoGrifo) {
        this.buenoGrifo = buenoGrifo;
    }

    public Integer getBuenoCisterna() {
        return buenoCisterna;
    }

    public void setBuenoCisterna(Integer buenoCisterna) {
        this.buenoCisterna = buenoCisterna;
    }

    public Integer getBuenoTanque() {
        return buenoTanque;
    }

    public void setBuenoTanque(Integer buenoTanque) {
        this.buenoTanque = buenoTanque;
    }

    public Integer getBuenoPiscina() {
        return buenoPiscina;
    }

    public void setBuenoPiscina(Integer buenoPiscina) {
        this.buenoPiscina = buenoPiscina;
    }

    public Integer getConFugaInodoro() {
        return conFugaInodoro;
    }

    public void setConFugaInodoro(Integer conFugaInodoro) {
        this.conFugaInodoro = conFugaInodoro;
    }

    public Integer getConFugaLavatorio() {
        return conFugaLavatorio;
    }

    public void setConFugaLavatorio(Integer conFugaLavatorio) {
        this.conFugaLavatorio = conFugaLavatorio;
    }

    public Integer getConFugaDucha() {
        return conFugaDucha;
    }

    public void setConFugaDucha(Integer conFugaDucha) {
        this.conFugaDucha = conFugaDucha;
    }

    public Integer getConFugaUrinario() {
        return conFugaUrinario;
    }

    public void setConFugaUrinario(Integer conFugaUrinario) {
        this.conFugaUrinario = conFugaUrinario;
    }

    public Integer getConFugaBidet() {
        return conFugaBidet;
    }

    public void setConFugaBidet(Integer conFugaBidet) {
        this.conFugaBidet = conFugaBidet;
    }

    public Integer getConFugaGrifo() {
        return conFugaGrifo;
    }

    public void setConFugaGrifo(Integer conFugaGrifo) {
        this.conFugaGrifo = conFugaGrifo;
    }

    public Integer getConFugaCisterna() {
        return conFugaCisterna;
    }

    public void setConFugaCisterna(Integer conFugaCisterna) {
        this.conFugaCisterna = conFugaCisterna;
    }

    public Integer getConFugaTanque() {
        return conFugaTanque;
    }

    public void setConFugaTanque(Integer conFugaTanque) {
        this.conFugaTanque = conFugaTanque;
    }

    public Integer getConFugaPiscina() {
        return conFugaPiscina;
    }

    public void setConFugaPiscina(Integer conFugaPiscina) {
        this.conFugaPiscina = conFugaPiscina;
    }

    public Integer getReparadoInodoro() {
        return reparadoInodoro;
    }

    public void setReparadoInodoro(Integer reparadoInodoro) {
        this.reparadoInodoro = reparadoInodoro;
    }

    public Integer getReparadoLavatorio() {
        return reparadoLavatorio;
    }

    public void setReparadoLavatorio(Integer reparadoLavatorio) {
        this.reparadoLavatorio = reparadoLavatorio;
    }

    public Integer getReparadoDucha() {
        return reparadoDucha;
    }

    public void setReparadoDucha(Integer reparadoDucha) {
        this.reparadoDucha = reparadoDucha;
    }

    public Integer getReparadoUrinario() {
        return reparadoUrinario;
    }

    public void setReparadoUrinario(Integer reparadoUrinario) {
        this.reparadoUrinario = reparadoUrinario;
    }

    public Integer getReparadoBidet() {
        return reparadoBidet;
    }

    public void setReparadoBidet(Integer reparadoBidet) {
        this.reparadoBidet = reparadoBidet;
    }

    public Integer getReparadoGrifo() {
        return reparadoGrifo;
    }

    public void setReparadoGrifo(Integer reparadoGrifo) {
        this.reparadoGrifo = reparadoGrifo;
    }

    public Integer getReparadoCisterna() {
        return reparadoCisterna;
    }

    public void setReparadoCisterna(Integer reparadoCisterna) {
        this.reparadoCisterna = reparadoCisterna;
    }

    public Integer getReparadoTanque() {
        return reparadoTanque;
    }

    public void setReparadoTanque(Integer reparadoTanque) {
        this.reparadoTanque = reparadoTanque;
    }

    public Integer getReparadoPiscina() {
        return reparadoPiscina;
    }

    public void setReparadoPiscina(Integer reparadoPiscina) {
        this.reparadoPiscina = reparadoPiscina;
    }

    public Integer getClausuradoInodoro() {
        return clausuradoInodoro;
    }

    public void setClausuradoInodoro(Integer clausuradoInodoro) {
        this.clausuradoInodoro = clausuradoInodoro;
    }

    public Integer getClausuradoLavatorio() {
        return clausuradoLavatorio;
    }

    public void setClausuradoLavatorio(Integer clausuradoLavatorio) {
        this.clausuradoLavatorio = clausuradoLavatorio;
    }

    public Integer getClausuradoDucha() {
        return clausuradoDucha;
    }

    public void setClausuradoDucha(Integer clausuradoDucha) {
        this.clausuradoDucha = clausuradoDucha;
    }

    public Integer getClausuradoUrinario() {
        return clausuradoUrinario;
    }

    public void setClausuradoUrinario(Integer clausuradoUrinario) {
        this.clausuradoUrinario = clausuradoUrinario;
    }

    public Integer getClausuradoBidet() {
        return clausuradoBidet;
    }

    public void setClausuradoBidet(Integer clausuradoBidet) {
        this.clausuradoBidet = clausuradoBidet;
    }

    public Integer getClausuradoGrifo() {
        return clausuradoGrifo;
    }

    public void setClausuradoGrifo(Integer clausuradoGrifo) {
        this.clausuradoGrifo = clausuradoGrifo;
    }

    public Integer getClausuradoCisterna() {
        return clausuradoCisterna;
    }

    public void setClausuradoCisterna(Integer clausuradoCisterna) {
        this.clausuradoCisterna = clausuradoCisterna;
    }

    public Integer getClausuradoTanque() {
        return clausuradoTanque;
    }

    public void setClausuradoTanque(Integer clausuradoTanque) {
        this.clausuradoTanque = clausuradoTanque;
    }

    public Integer getClausuradoPiscina() {
        return clausuradoPiscina;
    }

    public void setClausuradoPiscina(Integer clausuradoPiscina) {
        this.clausuradoPiscina = clausuradoPiscina;
    }

    public Boolean getFlagFugasVisibles() {
        return flagFugasVisibles;
    }

    public void setFlagFugasVisibles(Boolean flagFugasVisibles) {
        this.flagFugasVisibles = flagFugasVisibles;
    }

    public Boolean getFlagFugasNoVisibles() {
        return flagFugasNoVisibles;
    }

    public void setFlagFugasNoVisibles(Boolean flagFugasNoVisibles) {
        this.flagFugasNoVisibles = flagFugasNoVisibles;
    }

    public Boolean getFlagFugasReparadas() {
        return flagFugasReparadas;
    }

    public void setFlagFugasReparadas(Boolean flagFugasReparadas) {
        this.flagFugasReparadas = flagFugasReparadas;
    }

    public Boolean getFlagInspeccionRealizada() {
        return flagInspeccionRealizada;
    }

    public void setFlagInspeccionRealizada(Boolean flagInspeccionRealizada) {
        this.flagInspeccionRealizada = flagInspeccionRealizada;
    }

    public Boolean getFlagCausaTitular() {
        return flagCausaTitular;
    }

    public void setFlagCausaTitular(Boolean flagCausaTitular) {
        this.flagCausaTitular = flagCausaTitular;
    }

    public Boolean getFlagCausaEps() {
        return flagCausaEps;
    }

    public void setFlagCausaEps(Boolean flagCausaEps) {
        this.flagCausaEps = flagCausaEps;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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
        hash += (idCorrConsumoAtipicoInspeccionInterna != null ? idCorrConsumoAtipicoInspeccionInterna.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConsumoAtipicoInspeccionInterna)) {
            return false;
        }
        TbConsumoAtipicoInspeccionInterna other = (TbConsumoAtipicoInspeccionInterna) object;
        if ((this.idCorrConsumoAtipicoInspeccionInterna == null && other.idCorrConsumoAtipicoInspeccionInterna != null) || (this.idCorrConsumoAtipicoInspeccionInterna != null && !this.idCorrConsumoAtipicoInspeccionInterna.equals(other.idCorrConsumoAtipicoInspeccionInterna))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbConsumoAtipicoInspeccionInterna[ idCorrConsumoAtipicoInspeccionInterna=" + idCorrConsumoAtipicoInspeccionInterna + " ]";
    }

}
