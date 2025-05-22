/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;

/**
 *
 * @author USUARIO
 */
@Entity
@NamedNativeQuery(name = "fa_TableBeanBinding_Importes_PreFacturacion.getImportesPrefacturar",
query = "select * from sp_fac_buscar_importes_pre_Facturacion(?,?,?)",
resultSetMapping = "mappingfa_importes_prefacturacion")
@SqlResultSetMapping(name = "mappingfa_importes_prefacturacion", entities = {
    @EntityResult(entityClass = fa_TableBeanBinding_Importes_PreFacturacion.class, fields = {
        @FieldResult(name = "id", column = "id"),
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "nombre_titular", column = "nombre_titular"),
        @FieldResult(name = "id_servicio_consumo_generado", column = "id_servicio_consumo_generado"),
        @FieldResult(name = "lectura", column = "lectura"),
        @FieldResult(name = "lectura_ant", column = "lectura_ant"),
        @FieldResult(name = "id_tipo_lectura", column = "id_tipo_lectura"),
        @FieldResult(name = "tipo_lectura", column = "tipo_lectura"),
        @FieldResult(name = "id_tipo_impedimento", column = "id_tipo_impedimento"),
        @FieldResult(name = "tipo_impedimento", column = "tipo_impedimento"),
        @FieldResult(name = "fecha_lectura", column = "fecha_lectura"),
        @FieldResult(name = "origen_consumo", column = "origen_consumo"),
        @FieldResult(name = "consumo", column = "consumo"),
        @FieldResult(name = "consumo_area", column = "consumo_area"),
        @FieldResult(name = "consumo_desague", column = "consumo_desague"),
        @FieldResult(name = "cant_unidad_uso", column = "cant_unidad_uso"),
        @FieldResult(name = "cod_cargo", column = "cod_cargo"),
        @FieldResult(name = "concepto", column = "concepto"),
        @FieldResult(name = "no_imponible", column = "no_imponible"),
        @FieldResult(name = "monto_imponible", column = "monto_imponible"),
        @FieldResult(name = "flag_impo", column = "flag_impo"),
        @FieldResult(name = "num_cuot", column = "num_cuot"),
        @FieldResult(name = "totalcuotas", column = "totalcuotas"),
        @FieldResult(name = "convenio", column = "convenio"),
        @FieldResult(name = "fecha_lectura_ant", column = "fecha_lectura_ant")
    })})
public class fa_TableBeanBinding_Importes_PreFacturacion implements Serializable {

    @Id
    Long id;
    Long num_inscrip;
    String nombre_titular;
    Integer id_servicio_consumo_generado;
    Integer lectura;
    Integer lectura_ant;
    Integer id_tipo_lectura;
    String tipo_lectura;
    Integer id_tipo_impedimento;
    String tipo_impedimento;
    @Temporal(javax.persistence.TemporalType.DATE)
    Date fecha_lectura;
    String origen_consumo;
    Long consumo;
    BigDecimal consumo_area;
    Long consumo_desague;
    Integer cant_unidad_uso;
    Long cod_cargo;
    String concepto;
    BigDecimal no_imponible;
    BigDecimal monto_imponible;
    Boolean flag_impo;
    Integer num_cuot;
    Integer totalcuotas;
    Long convenio;
    @Temporal(javax.persistence.TemporalType.DATE)
    Date fecha_lectura_ant;
    
    public fa_TableBeanBinding_Importes_PreFacturacion(Long id, Long num_inscrip, String nombre_titular, Integer id_servicio_consumo_generado, Integer lectura, Integer lectura_ant, Integer id_tipo_lectura, String tipo_lectura, Integer id_tipo_impedimento, String tipo_impedimento, Date fecha_lectura, String origen_consumo, Long consumo, BigDecimal consumo_area, Long consumo_desague, Integer cant_unidad_uso, Long cod_cargo, String concepto, BigDecimal no_imponible, BigDecimal monto_imponible, Boolean flag_impo, Integer num_cuot, Integer totalcuotas, Long convenio) {
        this.id = id;
        this.num_inscrip = num_inscrip;
        this.nombre_titular = nombre_titular;
        this.id_servicio_consumo_generado = id_servicio_consumo_generado;
        this.lectura = lectura;
        this.lectura_ant = lectura_ant;
        this.id_tipo_lectura = id_tipo_lectura;
        this.tipo_lectura = tipo_lectura;
        this.id_tipo_impedimento = id_tipo_impedimento;
        this.tipo_impedimento = tipo_impedimento;
        this.fecha_lectura = fecha_lectura;
        this.origen_consumo = origen_consumo;
        this.consumo = consumo;
        this.consumo_area = consumo_area;
        this.consumo_desague = consumo_desague;
        this.cant_unidad_uso = cant_unidad_uso;
        this.cod_cargo = cod_cargo;
        this.concepto = concepto;
        this.no_imponible = no_imponible;
        this.monto_imponible = monto_imponible;
        this.flag_impo = flag_impo;
        this.num_cuot = num_cuot;
        this.totalcuotas = totalcuotas;
        this.convenio = convenio;
    }

  

    public Integer getLectura_ant() {
        return lectura_ant;
    }

    public void setLectura_ant(Integer lectura_ant) {
        this.lectura_ant = lectura_ant;
    }
    
    

    public Integer getId_servicio_consumo_generado() {
        return id_servicio_consumo_generado;
    }

    public void setId_servicio_consumo_generado(Integer id_servicio_consumo_generado) {
        this.id_servicio_consumo_generado = id_servicio_consumo_generado;
    }

    public BigDecimal getConsumo_area() {
        return consumo_area;
    }

    public void setConsumo_area(BigDecimal consumo_area) {
        this.consumo_area = consumo_area;
    }

    public Long getConsumo_desague() {
        return consumo_desague;
    }

    public void setConsumo_desague(Long consumo_desague) {
        this.consumo_desague = consumo_desague;
    }

    public Integer getCant_unidad_uso() {
        return cant_unidad_uso;
    }

    public void setCant_unidad_uso(Integer cant_unidad_uso) {
        this.cant_unidad_uso = cant_unidad_uso;
    }

    public Long getConsumo() {
        return consumo;
    }

    public void setConsumo(Long consumo) {
        this.consumo = consumo;
    }

    public Date getFecha_lectura() {
        return fecha_lectura;
    }

    public void setFecha_lectura(Date fecha_lectura) {
        this.fecha_lectura = fecha_lectura;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getId_tipo_impedimento() {
        return id_tipo_impedimento;
    }

    public void setId_tipo_impedimento(Integer id_tipo_impedimento) {
        this.id_tipo_impedimento = id_tipo_impedimento;
    }

    public Integer getId_tipo_lectura() {
        return id_tipo_lectura;
    }

    public void setId_tipo_lectura(Integer id_tipo_lectura) {
        this.id_tipo_lectura = id_tipo_lectura;
    }

    public Integer getLectura() {
        return lectura;
    }

    public void setLectura(Integer lectura) {
        this.lectura = lectura;
    }

    public String getNombre_titular() {
        return nombre_titular;
    }

    public void setNombre_titular(String nombre_titular) {
        this.nombre_titular = nombre_titular;
    }

    public Long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(Long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public String getOrigen_consumo() {
        return origen_consumo;
    }

    public void setOrigen_consumo(String origen_consumo) {
        this.origen_consumo = origen_consumo;
    }

    public String getTipo_impedimento() {
        return tipo_impedimento;
    }

    public void setTipo_impedimento(String tipo_impedimento) {
        this.tipo_impedimento = tipo_impedimento;
    }

    public String getTipo_lectura() {
        return tipo_lectura;
    }

    public void setTipo_lectura(String tipo_lectura) {
        this.tipo_lectura = tipo_lectura;
    }

    public Boolean getFlag_impo() {
        return flag_impo;
    }

    public void setFlag_impo(Boolean flag_impo) {
        this.flag_impo = flag_impo;
    }

    public fa_TableBeanBinding_Importes_PreFacturacion() {
    }

    public Long getCod_cargo() {
        return cod_cargo;
    }

    public void setCod_cargo(Long cod_cargo) {
        this.cod_cargo = cod_cargo;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public Long getConvenio() {
        return convenio;
    }

    public void setConvenio(Long convenio) {
        this.convenio = convenio;
    }

    public BigDecimal getMonto_imponible() {
        return monto_imponible;
    }

    public void setMonto_imponible(BigDecimal monto_imponible) {
        this.monto_imponible = monto_imponible;
    }

    public BigDecimal getNo_imponible() {
        return no_imponible;
    }

    public void setNo_imponible(BigDecimal no_imponible) {
        this.no_imponible = no_imponible;
    }

    public Integer getNum_cuot() {
        return num_cuot;
    }

    public void setNum_cuot(Integer num_cuot) {
        this.num_cuot = num_cuot;
    }

    public Integer getTotalcuotas() {
        return totalcuotas;
    }

    public void setTotalcuotas(Integer totalcuotas) {
        this.totalcuotas = totalcuotas;
    }

    public Date getFecha_lectura_ant() {
        return fecha_lectura_ant;
    }

    public void setFecha_lectura_ant(Date fecha_lectura_ant) {
        this.fecha_lectura_ant = fecha_lectura_ant;
    }
    
    
}
